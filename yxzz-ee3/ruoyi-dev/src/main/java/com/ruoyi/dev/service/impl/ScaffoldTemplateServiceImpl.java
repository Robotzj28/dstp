package com.ruoyi.dev.service.impl;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.dev.domain.Repository;
import com.ruoyi.dev.domain.ScaffoldTemplate;
import com.ruoyi.dev.mapper.ScaffoldTemplateMapper;
import com.ruoyi.dev.service.IGitLabService;
import com.ruoyi.dev.service.IRepositoryService;
import com.ruoyi.dev.service.IScaffoldTemplateService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/**
 * 脚手架模板Service业务层处理
 *
 * @author ruoyi
 * @date 2025-01-27
 */
@Service
public class ScaffoldTemplateServiceImpl implements IScaffoldTemplateService {
    private static final Logger logger = LoggerFactory.getLogger(ScaffoldTemplateServiceImpl.class);

    @Autowired
    private ScaffoldTemplateMapper scaffoldTemplateMapper;

    @Autowired
    private IRepositoryService repositoryService;

    @Autowired
    private IGitLabService gitLabService;

    /**
     * 查询脚手架模板
     *
     * @param id 脚手架模板主键
     * @return 脚手架模板
     */
    @Override
    public ScaffoldTemplate selectScaffoldTemplateById(Long id) {
        return scaffoldTemplateMapper.selectScaffoldTemplateById(id);
    }

    /**
     * 查询脚手架模板列表
     *
     * @param scaffoldTemplate 脚手架模板
     * @return 脚手架模板
     */
    @Override
    public List<ScaffoldTemplate> selectScaffoldTemplateList(ScaffoldTemplate scaffoldTemplate) {
        return scaffoldTemplateMapper.selectScaffoldTemplateList(scaffoldTemplate);
    }

    /**
     * 分页查询脚手架模板列表
     *
     * @param scaffoldTemplate 脚手架模板
     * @return 脚手架模板
     */
    @Override
    public List<ScaffoldTemplate> selectScaffoldTemplatePageList(ScaffoldTemplate scaffoldTemplate) {
        scaffoldTemplate.setCreatorId(SecurityUtils.getUserId());
        return scaffoldTemplateMapper.selectScaffoldTemplatePageList(scaffoldTemplate);
    }

    /**
     * 新增脚手架模板
     *
     * @param scaffoldTemplate 脚手架模板
     * @return 结果
     */
    @Override
    public int insertScaffoldTemplate(ScaffoldTemplate scaffoldTemplate) {
        // 设置创建信息
        scaffoldTemplate.setCreateTime(new Date());
        scaffoldTemplate.setCreateBy(SecurityUtils.getUsername());
        scaffoldTemplate.setDelFlag("0");
        scaffoldTemplate.setLastUpdateTime(new Date());
        scaffoldTemplate.setCreatorId(SecurityUtils.getUserId());
        scaffoldTemplate.setCreatorName(SecurityUtils.getNickName());
        return scaffoldTemplateMapper.insertScaffoldTemplate(scaffoldTemplate);
    }

    /**
     * 修改脚手架模板
     *
     * @param scaffoldTemplate 脚手架模板
     * @return 结果
     */
    @Override
    public int updateScaffoldTemplate(ScaffoldTemplate scaffoldTemplate) {
        // 设置更新信息
        scaffoldTemplate.setUpdateTime(new Date());
        scaffoldTemplate.setUpdateBy(SecurityUtils.getUsername());
        scaffoldTemplate.setLastUpdateTime(new Date());

        return scaffoldTemplateMapper.updateScaffoldTemplate(scaffoldTemplate);
    }

    /**
     * 批量删除脚手架模板
     *
     * @param ids 需要删除的脚手架模板主键
     * @return 结果
     */
    @Override
    public int deleteScaffoldTemplateByIds(Long[] ids) {
        int result = 0;
        for (Long id : ids) {
            result += scaffoldTemplateMapper.deleteScaffoldTemplateById(id);
        }
        return result;
    }

    /**
     * 删除脚手架模板信息
     *
     * @param id 脚手架模板主键
     * @return 结果
     */
    @Override
    public int deleteScaffoldTemplateById(Long id) {
        return scaffoldTemplateMapper.deleteScaffoldTemplateById(id);
    }

    /**
     * 上传脚手架模板文件
     *
     * @param scaffoldTemplate 脚手架模板信息
     * @param file             上传的文件
     * @return 结果
     */
    @Override
    public AjaxResult uploadTemplate(ScaffoldTemplate scaffoldTemplate, MultipartFile file) {
        try {
            // 检查模板名称是否重复
            if (!checkTemplateNameUnique(scaffoldTemplate.getName(), scaffoldTemplate.getId())) {
                return AjaxResult.error("模板名称已存在，请使用其他名称");
            }

            // 检查文件是否为空
            if (file.isEmpty()) {
                return AjaxResult.error("上传文件不能为空");
            }

            // 获取文件扩展名
            String originalFilename = file.getOriginalFilename();
            if (StringUtils.isEmpty(originalFilename)) {
                return AjaxResult.error("文件名不能为空");
            }

            int lastDotIndex = originalFilename.lastIndexOf(".");
            if (lastDotIndex == -1 || lastDotIndex == originalFilename.length() - 1) {
                return AjaxResult.error("文件名格式不正确，必须包含扩展名");
            }

            String fileExtension = originalFilename.substring(lastDotIndex + 1).toLowerCase();
            scaffoldTemplate.setFileExtension(fileExtension);

            // 检查文件扩展名是否允许
            String allowedExtensions = "zip,rar,7z,tar,gz";
            if (!allowedExtensions.contains(fileExtension)) {
                return AjaxResult.error("不支持的文件格式，仅支持：" + allowedExtensions);
            }

            // 上传压缩包文件
            String fileName = FileUploadUtils.upload(RuoYiConfig.getScaffoldTemplatePath(), file);
            if (StringUtils.isEmpty(fileName)) {
                return AjaxResult.error("文件上传失败");
            }
            // 分析压缩包内容，获取目录结构
            // fileName 格式: /profile/scaffold/templates/2025/09/08/文件名.zip
            // 需要去掉开头的 /profile，然后与 profile 路径拼接
            String relativePath = fileName.startsWith("/profile") ? fileName.substring(8) : fileName;
            String fullFilePath = RuoYiConfig.getProfile() + relativePath;
            //List<String> directoryStructure = analyzeZipStructure(fullFilePath);
            int fileCount = countFilesInZip(fullFilePath);

            // 解压文件到源码目录
            String sourceCodePath = extractTemplateToSourceCode(fullFilePath, scaffoldTemplate.getName());
            if (StringUtils.isEmpty(sourceCodePath)) {
                return AjaxResult.error("模板解压失败");
            }

            // 设置文件信息
            scaffoldTemplate.setTemplatePath(fileName);
            scaffoldTemplate.setSourceCodePath(sourceCodePath);
            scaffoldTemplate.setFileSize(file.getSize());
            scaffoldTemplate.setFileCount(fileCount);
            scaffoldTemplate.setCreatorId(SecurityUtils.getUserId());
            scaffoldTemplate.setCreatorName(SecurityUtils.getNickName());
            scaffoldTemplate.setStatus("1"); // 设置为启用状态

            // 保存到数据库
            int result = insertScaffoldTemplate(scaffoldTemplate);
            if (result > 0) {
                // 返回模板信息和目录结构
                AjaxResult ajaxResult = AjaxResult.success("模板上传成功", scaffoldTemplate);
                //ajaxResult.put("directoryStructure", directoryStructure);
                return ajaxResult;
            } else {
                return AjaxResult.error("模板保存失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("上传失败：" + e.getMessage());
        }
    }

    /**
     * 检查模板名称是否重复
     *
     * @param name 模板名称
     * @param id   模板ID（更新时使用）
     * @return 是否重复
     */
    @Override
    public boolean checkTemplateNameUnique(String name, Long id) {
        List<ScaffoldTemplate> list = scaffoldTemplateMapper.checkTemplateNameUnique(name);

        if (list.isEmpty()) {
            return true;
        }

        // 如果是更新操作，排除当前记录
        if (id != null) {
            return list.size() == 1 && list.get(0).getId().equals(id);
        }

        return false;
    }

    /**
     * 分析ZIP文件结构，获取目录结构
     *
     * @param zipFilePath ZIP文件路径
     * @return 目录结构列表
     */
    private List<String> analyzeZipStructure(String zipFilePath) {
        List<String> directoryStructure = new ArrayList<>();

        try (ZipFile zipFile = new ZipFile(zipFilePath)) {
            Enumeration<? extends ZipEntry> entries = zipFile.entries();

            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                String entryName = entry.getName();

                // 跳过隐藏文件和系统文件
                if (entryName.startsWith(".") || entryName.contains("__MACOSX")) {
                    continue;
                }

                // 如果是目录，添加到目录结构
                if (entry.isDirectory()) {
                    // 移除末尾的斜杠
                    String dirName = entryName.endsWith("/") ?
                            entryName.substring(0, entryName.length() - 1) : entryName;

                    if (!directoryStructure.contains(dirName)) {
                        directoryStructure.add(dirName);
                    }
                } else {
                    // 如果是文件，提取其父目录
                    int lastSlashIndex = entryName.lastIndexOf('/');
                    if (lastSlashIndex > 0) {
                        String parentDir = entryName.substring(0, lastSlashIndex);
                        if (!directoryStructure.contains(parentDir)) {
                            directoryStructure.add(parentDir);
                        }
                    }
                }
            }
        } catch (IOException e) {
            logger.error("分析ZIP文件结构失败", e);
        }

        // 按层级排序
        directoryStructure.sort((a, b) -> {
            int levelA = a.split("/").length;
            int levelB = b.split("/").length;
            if (levelA != levelB) {
                return Integer.compare(levelA, levelB);
            }
            return a.compareTo(b);
        });

        return directoryStructure;
    }

    /**
     * 统计ZIP文件中的文件数量
     *
     * @param zipFilePath ZIP文件路径
     * @return 文件数量
     */
    private int countFilesInZip(String zipFilePath) {
        int fileCount = 0;

        try (ZipFile zipFile = new ZipFile(zipFilePath)) {
            Enumeration<? extends ZipEntry> entries = zipFile.entries();

            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();

                // 跳过隐藏文件和系统文件
                if (entry.getName().startsWith(".") || entry.getName().contains("__MACOSX")) {
                    continue;
                }

                // 只统计文件，不统计目录
                if (!entry.isDirectory()) {
                    fileCount++;
                }
            }
        } catch (IOException e) {
            logger.error("统计ZIP文件数量失败", e);
        }

        return fileCount;
    }

    /**
     * 获取模板的目录结构
     *
     * @param templateId 模板ID
     * @return 目录结构
     */
    @Override
    public AjaxResult getTemplateDirectoryStructure(Long templateId) {
        try {
            ScaffoldTemplate template = scaffoldTemplateMapper.selectScaffoldTemplateById(templateId);
            if (template == null) {
                return AjaxResult.error("模板不存在");
            }

            String templatePath = template.getTemplatePath();
            if (StringUtils.isEmpty(templatePath)) {
                return AjaxResult.error("模板文件路径为空");
            }

            // 构建完整文件路径
            // templatePath 格式: /profile/scaffold/templates/2025/09/08/文件名.zip
            // 需要去掉开头的 /profile，然后与 profile 路径拼接
            String relativePath = templatePath.startsWith("/profile") ? templatePath.substring(8) : templatePath;
            String fullFilePath = RuoYiConfig.getProfile() + relativePath;
            File file = new File(fullFilePath);

            if (!file.exists()) {
                return AjaxResult.error("模板文件不存在");
            }

            // 分析目录结构
            List<String> directoryStructure = analyzeZipStructure(fullFilePath);

            return AjaxResult.success("获取目录结构成功", directoryStructure);
        } catch (Exception e) {
            logger.error("获取模板目录结构失败", e);
            return AjaxResult.error("获取目录结构失败：" + e.getMessage());
        }
    }

    /**
     * 解压模板文件到源码目录
     *
     * @param zipFilePath  ZIP文件路径
     * @param templateName 模板名称
     * @return 解压后的源码目录路径
     */
    private String extractTemplateToSourceCode(String zipFilePath, String templateName) {
        try {
            // 创建源码存储目录
            String sourceCodeBasePath = RuoYiConfig.getProfile() + "/scaffold/sourcecode";
            String templateDirName = templateName.replaceAll("[^a-zA-Z0-9_-]", "_");
            String sourceCodePath = sourceCodeBasePath + "/" + templateDirName;

            // 确保目录存在
            File sourceCodeDir = new File(sourceCodePath);
            if (!sourceCodeDir.exists()) {
                sourceCodeDir.mkdirs();
            }

            // 解压ZIP文件
            try (ZipFile zipFile = new ZipFile(zipFilePath)) {
                Enumeration<? extends ZipEntry> entries = zipFile.entries();

                while (entries.hasMoreElements()) {
                    ZipEntry entry = entries.nextElement();
                    String entryName = entry.getName();

                    // 跳过隐藏文件和系统文件
                    if (isHiddenOrSystemFile(entryName)) {
                        continue;
                    }

                    File entryFile = new File(sourceCodePath, entryName);

                    if (entry.isDirectory()) {
                        // 创建目录
                        entryFile.mkdirs();
                    } else {
                        // 创建父目录
                        File parentDir = entryFile.getParentFile();
                        if (parentDir != null && !parentDir.exists()) {
                            parentDir.mkdirs();
                        }

                        // 解压文件
                        try (InputStream inputStream = zipFile.getInputStream(entry);
                             FileOutputStream outputStream = new FileOutputStream(entryFile)) {
                            byte[] buffer = new byte[1024];
                            int length;
                            while ((length = inputStream.read(buffer)) > 0) {
                                outputStream.write(buffer, 0, length);
                            }
                        }
                    }
                }
            }

            logger.info("模板解压成功，源码路径: {}", sourceCodePath);
            return sourceCodePath;
        } catch (IOException e) {
            logger.error("解压模板文件失败", e);
            return null;
        }
    }

    /**
     * 判断是否为隐藏文件或系统文件
     *
     * @param fileName 文件名
     * @return 是否为隐藏文件或系统文件
     */
    private boolean isHiddenOrSystemFile(String fileName) {
        return fileName.startsWith(".") ||
                fileName.contains("__MACOSX") ||
                fileName.contains(".DS_Store") ||
                fileName.contains("Thumbs.db");
    }

    /**
     * 初始化Git仓库
     *
     * @param templateId 模板ID
     * @param gitRepoUrl Git仓库地址
     * @param gitBranch  Git分支名称
     * @return 操作结果
     */
    @Override
    public AjaxResult initializeGitRepository(Long templateId, String gitRepoUrl, String gitBranch) {
        try {
            // 获取模板信息
            ScaffoldTemplate template = scaffoldTemplateMapper.selectScaffoldTemplateById(templateId);
            if (template == null) {
                return AjaxResult.error("模板不存在");
            }

            if (StringUtils.isEmpty(template.getSourceCodePath())) {
                return AjaxResult.error("模板源码路径不存在，请重新上传模板");
            }

            // 检查源码目录是否存在
            File sourceCodeDir = new File(template.getSourceCodePath());
            if (!sourceCodeDir.exists()) {
                return AjaxResult.error("源码目录不存在");
            }

            // 初始化Git仓库
            boolean success = initializeGitRepo(sourceCodeDir, gitRepoUrl, gitBranch);
            if (success) {
                // 更新数据库记录
                template.setGitRepoUrl(gitRepoUrl);
                template.setGitBranch(StringUtils.isNotEmpty(gitBranch) ? gitBranch : "main");
                template.setGitInitialized(1);
                scaffoldTemplateMapper.updateScaffoldTemplate(template);

                return AjaxResult.success("Git仓库初始化成功");
            } else {
                return AjaxResult.error("Git仓库初始化失败");
            }
        } catch (Exception e) {
            logger.error("初始化Git仓库失败", e);
            return AjaxResult.error("初始化Git仓库失败：" + e.getMessage());
        }
    }

    /**
     * 初始化Git仓库
     *
     * @param sourceCodeDir 源码目录
     * @param gitRepoUrl    Git仓库地址
     * @param gitBranch     Git分支名称
     * @return 是否成功
     */
    private boolean initializeGitRepo(File sourceCodeDir, String gitRepoUrl, String gitBranch) {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder();
            processBuilder.directory(sourceCodeDir);

            // 初始化Git仓库
            processBuilder.command("git", "init");
            Process process = processBuilder.start();
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                logger.error("Git初始化失败");
                return false;
            }

            // 添加所有文件
            processBuilder.command("git", "add", ".");
            process = processBuilder.start();
            exitCode = process.waitFor();
            if (exitCode != 0) {
                logger.error("Git添加文件失败");
                return false;
            }

            // 提交初始版本
            processBuilder.command("git", "commit", "-m", "Initial commit from scaffold template");
            process = processBuilder.start();
            exitCode = process.waitFor();
            if (exitCode != 0) {
                logger.error("Git初始提交失败");
                return false;
            }

            // 如果提供了远程仓库地址，则添加远程仓库
            if (StringUtils.isNotEmpty(gitRepoUrl)) {
                processBuilder.command("git", "remote", "add", "origin", gitRepoUrl);
                process = processBuilder.start();
                exitCode = process.waitFor();
                if (exitCode != 0) {
                    logger.error("添加远程仓库失败");
                    return false;
                }

                // 设置分支名称
                String branch = StringUtils.isNotEmpty(gitBranch) ? gitBranch : "main";
                processBuilder.command("git", "branch", "-M", branch);
                process = processBuilder.start();
                exitCode = process.waitFor();
                if (exitCode != 0) {
                    logger.error("设置分支名称失败");
                    return false;
                }
            }

            logger.info("Git仓库初始化成功，目录: {}", sourceCodeDir.getAbsolutePath());
            return true;
        } catch (Exception e) {
            logger.error("初始化Git仓库异常", e);
            return false;
        }
    }

    /**
     * 通过模板ID和Git仓库ID提交代码到GitLab
     *
     * @param templateId    模板ID
     * @param repositoryId  Git仓库ID
     * @param commitMessage 提交信息
     * @param branch        分支名称
     * @return 操作结果
     */
    @Override
    public AjaxResult pushTemplateToGitLab(Long templateId, String repositoryId, String commitMessage, String branch) {
        try {
            // 1. 验证模板是否存在
            ScaffoldTemplate template = selectScaffoldTemplateById(templateId);
            if (template == null) {
                return AjaxResult.error("模板不存在");
            }

            // 2. 验证源码路径是否存在
            if (StringUtils.isEmpty(template.getSourceCodePath())) {
                return AjaxResult.error("模板源码路径不存在，请先上传模板");
            }

            File sourceCodeDir = new File(template.getSourceCodePath());
            if (!sourceCodeDir.exists() || !sourceCodeDir.isDirectory()) {
                return AjaxResult.error("模板源码目录不存在");
            }

            // 3. 获取Git仓库信息
            Repository repository = repositoryService.selectRepositoryById(repositoryId);
            if (repository == null) {
                return AjaxResult.error("Git仓库不存在");
            }

            // 7. 设置默认参数
            if (StringUtils.isEmpty(commitMessage)) {
                commitMessage = "初始化代码 - " + template.getName();
            }
            if (StringUtils.isEmpty(branch)) {
                branch = "master";
            }
            // 8. 推送代码到GitLab
            logger.info("开始推送模板代码到GitLab，模板ID: {}, 仓库ID: {}, 项目ID: {}",
                    templateId, repositoryId);
            try {
                //连接git
                gitLabService.initClient(repository.getGitServerUrl(), repository.getUserName(), repository.getPassword());
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("git连接失败: " + e.getMessage(), e);
            } finally {
                gitLabService.closeGitClient();
            }
            /*RyProject pj = new RyProject();
            
            // 清理项目名称，移除特殊字符，确保符合GitLab规范
            String sanitizedName = ChineseCharacterUtil.sanitizeProjectName(template.getName());
            pj.setName(sanitizedName);
            pj.setDescription(template.getDescription());
            
            // 清理项目路径，转换为小写，用连字符替换空格和特殊字符
            String sanitizedPath = ChineseCharacterUtil.sanitizeProjectPath(template.getName());
            pj.setPath(sanitizedPath);
            pj.setPublic(false);//私有项目
            RyProject ryProject = this.gitLabService.addGitProject(pj);*/
            // 推送代码到GitLab，使用改进的错误处理
            try {
                gitLabService.pushCodeToGit(repository.getGitProjectId().toString(), template.getSourceCodePath());
            } catch (Exception e) {
                // 如果推送失败，尝试删除已创建的项目
                try {
                    gitLabService.deleteGitProject(repository.getGitProjectId().toString());
                } catch (Exception deleteException) {
                    deleteException.printStackTrace();
                }
                throw new RuntimeException("代码推送失败: " + e.getMessage(), e);
            } finally {
                gitLabService.closeGitClient();
            }

            return AjaxResult.success("代码推送成功", Map.of(
                    "templateName", template.getName(),
                    "repositoryName", repository.getName(),
                    "gitProjectId", repository.getGitProjectId(),
                    "branch", branch,
                    "commitMessage", commitMessage
            ));
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("GitLab操作失败: " + e.getMessage());
        }
    }

    /**
     * 通过模板ID和Git仓库ID提交代码到GitLab（使用默认参数）
     *
     * @param templateId   模板ID
     * @param repositoryId Git仓库ID
     * @return 操作结果
     */
    @Override
    public AjaxResult pushTemplateToGitLab(Long templateId, String repositoryId) {
        return pushTemplateToGitLab(templateId, repositoryId, "初始化", "master");
    }

    /**
     * 上传压缩包并推送到Git仓库（不存储模板）
     *
     * @param repositoryId Git仓库ID
     * @param file         压缩包文件
     * @return 操作结果
     */
    @Override
    public AjaxResult uploadAndPushToGit(String repositoryId, MultipartFile file) {
        try {
            if (StringUtils.isEmpty(repositoryId)) {
                return AjaxResult.error("Git仓库ID不能为空");
            }
            if (file == null || file.isEmpty()) {
                return AjaxResult.error("上传文件不能为空");
            }

            // 2. 验证文件格式
            String originalFilename = file.getOriginalFilename();
            if (StringUtils.isEmpty(originalFilename)) {
                return AjaxResult.error("文件名不能为空");
            }

            String fileExtension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();
            String allowedExtensions = "zip,rar,7z,tar,gz";
            if (!allowedExtensions.contains(fileExtension)) {
                return AjaxResult.error("不支持的文件格式，仅支持：" + allowedExtensions);
            }

            // 3. 获取Git仓库信息
            Repository repository = repositoryService.selectRepositoryById(repositoryId);
            if (repository == null) {
                return AjaxResult.error("Git仓库不存在");
            }
            // 5. 创建临时目录解压文件
            String tempDir = System.getProperty("java.io.tmpdir") + File.separator + "scaffold_temp_" + System.currentTimeMillis();
            File tempDirFile = new File(tempDir);
            if (!tempDirFile.mkdirs()) {
                return AjaxResult.error("创建临时目录失败");
            }
            try {
                // 6. 解压文件到临时目录
                AjaxResult extractResult = extractFileToDirectory(file, tempDir);
                if (!extractResult.isSuccess()) {
                    return extractResult;
                }
                // 连接git
                try {
                    //连接git
                    gitLabService.initClient(repository.getGitServerUrl(), repository.getUserName(), repository.getPassword());
                } catch (Exception e) {
                    e.printStackTrace();
                    throw new RuntimeException("git连接失败: " + e.getMessage(), e);
                } finally {
                    gitLabService.closeGitClient();
                }

                try {
                    gitLabService.pushCodeToGit(repository.getGitProjectId().toString(), tempDir);
                } catch (Exception e) {
                    // 如果推送失败，尝试删除已创建的项目
                    try {
                        gitLabService.deleteGitProject(repository.getGitProjectId().toString());
                    } catch (Exception deleteException) {
                        deleteException.printStackTrace();
                    }
                    throw new RuntimeException("代码推送失败: " + e.getMessage(), e);
                } finally {
                    gitLabService.closeGitClient();
                }
                return AjaxResult.success("代码推送成功", Map.of(
                        "repositoryName", repository.getName(),
                        "gitProjectId", repository.getGitProjectId(),
                        "branch", "master"
                ));
            } finally {
                // 9. 清理临时目录
                deleteDirectory(tempDirFile);
            }
        } catch (Exception e) {
            logger.error("上传压缩包并推送到Git仓库失败", e);
            return AjaxResult.error("操作失败：" + e.getMessage());
        }
    }

    /**
     * 解压文件到指定目录
     *
     * @param file      压缩文件
     * @param targetDir 目标目录
     * @return 操作结果
     */
    private AjaxResult extractFileToDirectory(MultipartFile file, String targetDir) {
        File tempFile = null;
        try {
            String originalFilename = file.getOriginalFilename();
            String fileExtension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();

            // 保存临时文件
            tempFile = new File(targetDir + File.separator + originalFilename);
            file.transferTo(tempFile);

            AjaxResult result;
            switch (fileExtension) {
                case "zip":
                    result = extractZipFile(tempFile, targetDir);
                    break;
                case "rar":
                    result = extractRarFile(tempFile, targetDir);
                    break;
                case "7z":
                    result = extract7zFile(tempFile, targetDir);
                    break;
                case "tar":
                case "gz":
                    result = extractTarFile(tempFile, targetDir);
                    break;
                default:
                    result = AjaxResult.error("不支持的文件格式：" + fileExtension);
            }
            // 解压完成后删除压缩包，避免被提交到 Git 仓库
            try {
                if (tempFile != null && tempFile.exists()) {
                    boolean deleted = tempFile.delete();
                    if (!deleted) {
                        logger.warn("临时压缩包删除失败: {}", tempFile.getAbsolutePath());
                    }
                }
            } catch (Exception ignore) {
                logger.warn("删除临时压缩包异常: {}", tempFile != null ? tempFile.getAbsolutePath() : "null", ignore);
            }
            return result;
        } catch (Exception e) {
            logger.error("解压文件失败", e);
            // 发生异常也尝试删除临时压缩包
            if (tempFile != null && tempFile.exists()) {
                try {
                    tempFile.delete();
                } catch (Exception ignore) {
                }
            }
            return AjaxResult.error("解压文件失败：" + e.getMessage());
        }
    }

    /**
     * 解压ZIP文件
     */
    private AjaxResult extractZipFile(File zipFile, String targetDir) {
        try (ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(zipFile))) {
            ZipEntry entry;
            while ((entry = zipInputStream.getNextEntry()) != null) {
                File entryFile = new File(targetDir, entry.getName());
                if (entry.isDirectory()) {
                    entryFile.mkdirs();
                } else {
                    entryFile.getParentFile().mkdirs();
                    try (FileOutputStream fos = new FileOutputStream(entryFile)) {
                        byte[] buffer = new byte[1024];
                        int len;
                        while ((len = zipInputStream.read(buffer)) > 0) {
                            fos.write(buffer, 0, len);
                        }
                    }
                }
                zipInputStream.closeEntry();
            }
            return AjaxResult.success("ZIP文件解压成功");
        } catch (Exception e) {
            logger.error("解压ZIP文件失败", e);
            return AjaxResult.error("解压ZIP文件失败：" + e.getMessage());
        }
    }

    /**
     * 解压RAR文件（需要额外依赖）
     */
    private AjaxResult extractRarFile(File rarFile, String targetDir) {
        // 这里需要添加RAR解压的依赖，暂时返回错误
        return AjaxResult.error("RAR文件解压功能需要额外依赖，请使用ZIP格式");
    }

    /**
     * 解压7Z文件（需要额外依赖）
     */
    private AjaxResult extract7zFile(File sevenZFile, String targetDir) {
        // 这里需要添加7Z解压的依赖，暂时返回错误
        return AjaxResult.error("7Z文件解压功能需要额外依赖，请使用ZIP格式");
    }

    /**
     * 解压TAR文件
     */
    private AjaxResult extractTarFile(File tarFile, String targetDir) {
        // 这里需要添加TAR解压的实现，暂时返回错误
        return AjaxResult.error("TAR文件解压功能暂未实现，请使用ZIP格式");
    }

    /**
     * 递归删除目录
     *
     * @param directory 要删除的目录
     */
    private void deleteDirectory(File directory) {
        if (directory.exists()) {
            File[] files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isDirectory()) {
                        deleteDirectory(file);
                    } else {
                        file.delete();
                    }
                }
            }
            directory.delete();
        }
    }

    /**
     * 修改脚手架模板文件（覆盖原文件）
     *
     * @param file 新的模板文件
     * @return 结果
     */
    @Override
    public AjaxResult updateTemplateFile(ScaffoldTemplate template, MultipartFile file) {
        try {
            // 1. 验证模板是否存在
            if (template == null) {
                return AjaxResult.error("模板不存在");
            }

            if (template.getIsUpdateFile() == 1) {
                // 2. 检查文件是否为空
                if (file == null || file.isEmpty()) {
                    return AjaxResult.error("上传文件不能为空");
                }

                // 3. 获取文件扩展名
                String originalFilename = file.getOriginalFilename();
                if (StringUtils.isEmpty(originalFilename)) {
                    return AjaxResult.error("文件名不能为空");
                }

                int lastDotIndex = originalFilename.lastIndexOf(".");
                if (lastDotIndex == -1 || lastDotIndex == originalFilename.length() - 1) {
                    return AjaxResult.error("文件名格式不正确，必须包含扩展名");
                }

                String fileExtension = originalFilename.substring(lastDotIndex + 1).toLowerCase();

                // 4. 检查文件扩展名是否允许
                String allowedExtensions = "zip,rar,7z,tar,gz";
                if (!allowedExtensions.contains(fileExtension)) {
                    return AjaxResult.error("不支持的文件格式，仅支持：" + allowedExtensions);
                }

                // 5. 删除原有的模板文件和源码目录
                if (StringUtils.isNotEmpty(template.getTemplatePath())) {
                    // 删除原有的模板压缩包文件
                    String relativePath = template.getTemplatePath().startsWith("/profile") ?
                            template.getTemplatePath().substring(8) : template.getTemplatePath();
                    String oldFilePath = RuoYiConfig.getProfile() + relativePath;
                    File oldFile = new File(oldFilePath);
                    if (oldFile.exists()) {
                        oldFile.delete();
                        logger.info("删除原有模板文件: {}", oldFilePath);
                    }
                }

                if (StringUtils.isNotEmpty(template.getSourceCodePath())) {
                    // 删除原有的源码目录
                    File oldSourceCodeDir = new File(template.getSourceCodePath());
                    if (oldSourceCodeDir.exists()) {
                        deleteDirectory(oldSourceCodeDir);
                        logger.info("删除原有源码目录: {}", template.getSourceCodePath());
                    }
                }

                // 6. 上传新的压缩包文件
                String fileName = FileUploadUtils.upload(RuoYiConfig.getScaffoldTemplatePath(), file);
                if (StringUtils.isEmpty(fileName)) {
                    return AjaxResult.error("文件上传失败");
                }

                // 7. 分析新压缩包内容，获取文件数量
                String relativePath = fileName.startsWith("/profile") ? fileName.substring(8) : fileName;
                String fullFilePath = RuoYiConfig.getProfile() + relativePath;
                int fileCount = countFilesInZip(fullFilePath);

                // 8. 解压新文件到源码目录
                String sourceCodePath = extractTemplateToSourceCode(fullFilePath, template.getName());
                if (StringUtils.isEmpty(sourceCodePath)) {
                    return AjaxResult.error("模板解压失败");
                }
                // 9. 更新模板信息
                template.setTemplatePath(fileName);
                template.setSourceCodePath(sourceCodePath);
                template.setFileSize(file.getSize());
                template.setFileCount(fileCount);
                template.setFileExtension(fileExtension);
                template.setUpdateTime(new Date());
                template.setUpdateBy(SecurityUtils.getUsername());
                template.setLastUpdateTime(new Date());
            }


            // 10. 保存到数据库
            int result = updateScaffoldTemplate(template);
            if (result > 0) {
                return AjaxResult.success("模板文件修改成功", template);
            } else {
                return AjaxResult.error("模板更新失败");
            }
        } catch (Exception e) {
            return AjaxResult.error("修改失败：" + e.getMessage());
        }
    }
}
