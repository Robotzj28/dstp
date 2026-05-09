package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IProjectCodeService;
import com.ruoyi.dev.domain.ProjectCode;
import com.ruoyi.dev.mapper.ProjectCodeMapper;
import com.ruoyi.dev.utils.BaseServiceUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.dev.mapper.ProjectMapper;
import com.ruoyi.dev.domain.Project;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.file.FileUtils;
import org.springframework.http.MediaType;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 项目代码Service业务层处理
 */
@Service
public class ProjectCodeServiceImpl implements IProjectCodeService {

    private static final Logger log = LoggerFactory.getLogger(ProjectCodeServiceImpl.class);

    @Autowired
    private ProjectCodeMapper projectCodeMapper;

    @Autowired
    private ProjectMapper projectMapper;

    @Override
    public List<ProjectCode> list(ProjectCode filter) {
        if (filter == null) {
            filter = new ProjectCode();
        }
        // 仅查询未删除记录
        filter.setDelFlag("0");
        return projectCodeMapper.selectProjectCodeList(filter);
    }

    @Override
    public List<ProjectCode> page(ProjectCode filter) {
        if (filter == null) {
            filter = new ProjectCode();
        }
        filter.setDelFlag("0");
        return projectCodeMapper.selectProjectCodeList(filter);
    }

    @Override
    public Long create(ProjectCode projectCode) {
        BaseServiceUtils.requireNonNull(projectCode, "参数不能为空");
        BaseServiceUtils.requireNonNull(projectCode.getProjectId(), "项目ID不能为空");
        BaseServiceUtils.requireNonEmpty(projectCode.getFileName(), "文件名称不能为空");
        BaseServiceUtils.requireNonEmpty(projectCode.getFileUrl(), "文件URL不能为空");

        projectCode.setCreateBy(SecurityUtils.getNickName());
        projectCode.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
        projectCode.setCreateTime(DateUtils.getNowDate());
        projectCode.setDelFlag("0");
        projectCodeMapper.insertProjectCode(projectCode);
        return projectCode.getId();
    }

    @Override
    public ProjectCode detail(Long id) {
        BaseServiceUtils.requireNonNull(id, "ID不能为空");
        ProjectCode code = projectCodeMapper.selectProjectCodeById(id);
        if (code == null) {
            throw new RuntimeException("项目代码不存在");
        }
        return code;
    }

    @Override
    public int update(ProjectCode projectCode) {
        BaseServiceUtils.requireNonNull(projectCode.getId(), "ID不能为空");
        ProjectCode existing = projectCodeMapper.selectProjectCodeById(projectCode.getId());
        if (existing == null) {
            throw new RuntimeException("项目代码不存在");
        }
        projectCode.setUpdateBy(SecurityUtils.getNickName());
        projectCode.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        projectCode.setUpdateTime(DateUtils.getNowDate());
        return projectCodeMapper.updateProjectCode(projectCode);
    }

    @Override
    public int remove(Long id) {
        BaseServiceUtils.requireNonNull(id, "ID不能为空");
        ProjectCode existing = projectCodeMapper.selectProjectCodeById(id);
        if (existing == null) {
            throw new RuntimeException("项目代码不存在");
        }
        // 删除本地文件
        String resource = existing.getFileUrl();
        try {
            String localPath = RuoYiConfig.getProfile();
            String absPath = resource != null && resource.startsWith(Constants.RESOURCE_PREFIX)
                    ? localPath + FileUtils.stripPrefix(resource)
                    : resource;
            if (StringUtils.isNotEmpty(absPath)) {
                File f = new File(absPath);
                if (f.exists() && f.isFile() && !f.delete()) {
                    log.warn("删除文件失败: {}", absPath);
                }
            }
        } catch (Exception ex) {
            log.error("删除本地文件出错, fileUrl={}, err={}", resource, ex.getMessage());
        }
        // 物理删除数据库记录
        return projectCodeMapper.deleteProjectCodeById(id);
    }

    /**
     * 根据项目ID批量删除项目代码，并删除本地文件
     */
    @Override
    public int removeByProjectId(Long projectId) {
        BaseServiceUtils.requireNonNull(projectId, "项目ID不能为空");
        // 查询该项目下未删除的代码记录
        ProjectCode filter = new ProjectCode();
        filter.setDelFlag("0");
        filter.setProjectId(projectId);
        List<ProjectCode> codes = projectCodeMapper.selectProjectCodeList(filter);
        if (codes == null || codes.isEmpty()) {
            return 0;
        }
        // 先删除本地文件
        for (ProjectCode code : codes) {
            String resource = code.getFileUrl();
            try {
                String localPath = RuoYiConfig.getProfile();
                String absPath = resource != null && resource.startsWith(Constants.RESOURCE_PREFIX)
                        ? localPath + FileUtils.stripPrefix(resource)
                        : resource;
                if (StringUtils.isNotEmpty(absPath)) {
                    File f = new File(absPath);
                    if (f.exists() && f.isFile()) {
                        if (!f.delete()) {
                            log.warn("删除文件失败: {}", absPath);
                        }
                    }
                }
            } catch (Exception ex) {
                log.error("删除本地文件出错, fileUrl={}, err={}", resource, ex.getMessage());
            }
        }
        // 物理删除数据库记录
        Long[] ids = codes.stream().map(ProjectCode::getId).toArray(Long[]::new);
        return projectCodeMapper.deleteProjectCodeByIds(ids);
    }

    /**
     * 上传并（如必要）解压文件，然后保存ProjectCode记录
     */
    @Override
    public Long upload(Long projectId, Long functionId, String category, MultipartFile file) {
        BaseServiceUtils.requireNonNull(projectId, "项目ID不能为空");
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("上传文件不能为空");
        }
        // 查询项目名称
        Project project = projectMapper.selectProjectById(projectId);
        if (project == null) {
            throw new RuntimeException("项目不存在: " + projectId);
        }
        String projectName = project.getName();
        String safeProjectName = safeName(projectName);
        // 目标基础目录：profile + /projectCode/yyyy/MM/dd/项目名
        String datePath = com.ruoyi.common.utils.DateUtils.datePath();
        String baseUploadDir = RuoYiConfig.getProfile() + "/projectCode/" + datePath + "/" + safeProjectName + "/" + category + "-" + functionId;
        ensureDir(baseUploadDir);

        String originalFilename = Objects.requireNonNull(file.getOriginalFilename());
        try {
            // 查找是否存在同项目同名的未删除记录
            ProjectCode existing = findExactByProjectIdAndFileName(projectId, functionId, category, originalFilename);
            String ext = FileUploadUtils.getExtension(file);
            if (existing != null) {
                // 覆盖旧文件：根据旧记录的fileUrl计算本地路径后覆盖写入
                String resource = existing.getFileUrl();
                String localPath = RuoYiConfig.getProfile();
                String overwriteAbsPath = resource.startsWith(Constants.RESOURCE_PREFIX)
                        ? localPath + FileUtils.stripPrefix(resource)
                        : resource;
                File dest = new File(overwriteAbsPath);
                File parent = dest.getParentFile();
                if (parent != null && !parent.exists()) parent.mkdirs();
                file.transferTo(dest);

                // 更新已有记录的尺寸、类型、功能ID（如提供）、更新人信息
                ProjectCode toUpdate = new ProjectCode();
                toUpdate.setId(existing.getId());
                if (functionId != null) {
                    toUpdate.setFunctionId(functionId);
                }
                toUpdate.setFileSize(file.getSize());
                toUpdate.setFileType(ext);
                toUpdate.setCreateTime(DateUtils.getNowDate());
                toUpdate.setCreateBy(SecurityUtils.getNickName());
                toUpdate.setUpdateBy(SecurityUtils.getNickName());
                toUpdate.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
                toUpdate.setUpdateTime(DateUtils.getNowDate());
                projectCodeMapper.updateProjectCode(toUpdate);
                return toUpdate.getId();
            } else {
                // 新文件：保存到当日项目目录并插入记录
                String savedAbsPath = baseUploadDir + File.separator + originalFilename;
                File dest = new File(savedAbsPath);
                File parent = dest.getParentFile();
                if (parent != null && !parent.exists()) parent.mkdirs();
                file.transferTo(dest);

                String fileUrl = FileUploadUtils.getPathFileName(baseUploadDir, originalFilename);

                ProjectCode record = new ProjectCode();
                record.setProjectId(projectId);
                record.setFunctionId(functionId);
                record.setCategory(category);
                record.setFileName(originalFilename);
                record.setFileUrl(fileUrl);
                record.setFileSize(file.getSize());
                record.setFileType(ext);
                record.setDelFlag("0");
                record.setCreateBy(SecurityUtils.getNickName());
                record.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
                record.setCreateTime(DateUtils.getNowDate());
                projectCodeMapper.insertProjectCode(record);
                return record.getId();
            }
        } catch (IOException e) {
            throw new RuntimeException("文件保存失败: " + originalFilename + ", " + e.getMessage(), e);
        }
    }

    /**
     * 批量上传目录下的文件，统一平铺保存（不保留相对路径）
     * 重复文件名（同一项目下）改为覆盖已有文件并更新记录
     */
    @Override
    public List<Long> uploadFiles(Long projectId, Long functionId, String category, MultipartFile[] files) {
        BaseServiceUtils.requireNonNull(projectId, "项目ID不能为空");
        if (files == null || files.length == 0) {
            throw new RuntimeException("上传文件不能为空");
        }
        Project project = projectMapper.selectProjectById(projectId);
        if (project == null) {
            throw new RuntimeException("项目不存在: " + projectId);
        }
        String safeProjectName = safeName(project.getName());
        String datePath = com.ruoyi.common.utils.DateUtils.datePath();
        String baseUploadDir = RuoYiConfig.getProfile() + "/projectCode/" + datePath + "/" + safeProjectName + "/" + category + "-" + functionId;
        ensureDir(baseUploadDir);

        List<Long> ids = new ArrayList<>();
        for (MultipartFile f : files) {
            String originalFilename = Objects.requireNonNull(f.getOriginalFilename());
            try {
                // 查找是否存在同项目同名的未删除记录
                ProjectCode existing = findExactByProjectIdAndFileName(projectId, functionId, originalFilename, originalFilename);
                String ext = FileUploadUtils.getExtension(f);
                if (existing != null) {
                    // 覆盖旧文件：根据旧记录的fileUrl计算本地路径后覆盖写入
                    String resource = existing.getFileUrl();
                    String localPath = RuoYiConfig.getProfile();
                    String overwriteAbsPath = resource.startsWith(Constants.RESOURCE_PREFIX)
                            ? localPath + FileUtils.stripPrefix(resource)
                            : resource;
                    File dest = new File(overwriteAbsPath);
                    File parent = dest.getParentFile();
                    if (parent != null && !parent.exists()) parent.mkdirs();
                    f.transferTo(dest);

                    // 更新已有记录的尺寸、类型、功能ID（如提供）、更新人信息
                    ProjectCode toUpdate = new ProjectCode();
                    toUpdate.setId(existing.getId());
                    if (functionId != null) {
                        toUpdate.setFunctionId(functionId);
                    }
                    toUpdate.setFileSize(f.getSize());
                    toUpdate.setFileType(ext);
                    toUpdate.setUpdateBy(SecurityUtils.getNickName());
                    toUpdate.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
                    toUpdate.setUpdateTime(DateUtils.getNowDate());
                    projectCodeMapper.updateProjectCode(toUpdate);
                    ids.add(existing.getId());
                } else {
                    // 新文件：保存到当日项目目录并插入记录
                    String savedAbsPath = baseUploadDir + File.separator + originalFilename;
                    File dest = new File(savedAbsPath);
                    File parent = dest.getParentFile();
                    if (parent != null && !parent.exists()) parent.mkdirs();
                    f.transferTo(dest);

                    String fileUrl = FileUploadUtils.getPathFileName(baseUploadDir, originalFilename);

                    ProjectCode record = new ProjectCode();
                    record.setProjectId(projectId);
                    record.setFunctionId(functionId);
                    record.setCategory(category);
                    record.setFileName(originalFilename);
                    record.setFileUrl(fileUrl);
                    record.setFileSize(f.getSize());
                    record.setFileType(ext);
                    record.setDelFlag("0");
                    record.setCreateBy(SecurityUtils.getNickName());
                    record.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
                    record.setCreateTime(DateUtils.getNowDate());

                    projectCodeMapper.insertProjectCode(record);
                    ids.add(record.getId());
                }
            } catch (IOException e) {
                throw new RuntimeException("文件保存失败: " + originalFilename + ", " + e.getMessage(), e);
            }
        }
        return ids;
    }

    /**
     * 查找同一项目下文件名精确匹配的未删除记录
     */
    private ProjectCode findExactByProjectIdAndFileName(Long projectId, Long functionId, String category, String fileName) {
        ProjectCode filter = new ProjectCode();
        filter.setDelFlag("0");
        filter.setProjectId(projectId);
        filter.setFunctionId(functionId);
        filter.setCategory(category);
        filter.setFileName(fileName); // mapper中是like，这里再做精确过滤
        List<ProjectCode> list = projectCodeMapper.selectProjectCodeList(filter);
        if (list == null || list.isEmpty()) return null;
        for (ProjectCode pc : list) {
            if (fileName.equals(pc.getFileName())) {
                return pc;
            }
        }
        return null;
    }

    private boolean isZip(String ext) {
        return ext != null && ext.equalsIgnoreCase("zip");
    }

    private String buildSavedFileName(String originalFilename) {
        String base = originalFilename;
        int dot = originalFilename.lastIndexOf('.');
        String name = dot > -1 ? originalFilename.substring(0, dot) : originalFilename;
        String ext = dot > -1 ? originalFilename.substring(dot + 1) : "";
        String unique = IdUtils.fastSimpleUUID();
        return StringUtils.isNotBlank(ext) ? (name + "_" + unique + "." + ext) : (name + "_" + unique);
    }

    private String safeName(String name) {
        if (StringUtils.isBlank(name)) return "unknown";
        // 仅保留中英文、数字、-、_，其余替换为下划线
        return name.replaceAll("[^a-zA-Z0-9\\u4e00-\\u9fa5-_]", "_");
    }

    /**
     * 规范化相对路径，移除不安全片段并清洗非法字符
     */
    private String normalizeRelativePath(String path) {
        if (StringUtils.isBlank(path)) return "";
        String p = path.replace("\\", "/");
        // 去除首部斜杠
        p = p.replaceAll("^/+", "");
        // 移除 ./ 和 ../ 片段
        p = p.replace("../", "");
        p = p.replace("./", "");
        // 清洗每个片段的非法字符
        String[] segs = p.split("/");
        List<String> cleaned = new ArrayList<>();
        for (String seg : segs) {
            if (StringUtils.isBlank(seg)) continue;
            String s = seg.replaceAll("[^a-zA-Z0-9\\u4e00-\\u9fa5-_.]", "_");
            cleaned.add(s);
        }
        return String.join("/", cleaned);
    }

    private void ensureDir(String dirPath) {
        File dir = new File(dirPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    private void decompressZip(File zipFile, String targetDir) throws IOException {
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFile))) {
            byte[] buffer = new byte[8192];
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                File outFile = new File(targetDir, entry.getName());
                if (entry.isDirectory()) {
                    outFile.mkdirs();
                } else {
                    File parent = outFile.getParentFile();
                    if (!parent.exists()) parent.mkdirs();
                    try (FileOutputStream fos = new FileOutputStream(outFile)) {
                        int len;
                        while ((len = zis.read(buffer)) > 0) {
                            fos.write(buffer, 0, len);
                        }
                    }
                }
                zis.closeEntry();
            }
        }
    }

    /**
     * 下载
     * @param codeId 项目代码ID
     * @param request HttpServletRequest
     * @param response HttpServletResponse
     */
    @Override
    public void download(Long codeId, HttpServletRequest request, HttpServletResponse response) {
        try {
            ProjectCode code = detail(codeId);
            if (code == null || StringUtils.isEmpty(code.getFileUrl())) {
                throw new Exception("文件不存在或记录有误");
            }
            String resource = code.getFileUrl();
          /*  if (!FileUtils.checkAllowDownload(resource)) {
                throw new Exception(StringUtils.format("资源文件({})非法，不允许下载。 ", resource));
            }*/
            String localPath = RuoYiConfig.getProfile();
            String downloadPath = resource.startsWith(Constants.RESOURCE_PREFIX)
                    ? localPath + FileUtils.stripPrefix(resource)
                    : resource;
            String downloadName = StringUtils.isNotEmpty(code.getFileName())
                    ? code.getFileName()
                    : StringUtils.substringAfterLast(downloadPath, "/");
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, downloadName);
            FileUtils.writeBytes(downloadPath, response.getOutputStream());
        } catch (Exception e) {
            log.error("下载项目代码失败", e);
        }
    }
}