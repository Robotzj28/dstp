package com.ruoyi.dev.service.impl;

import java.util.Date;
import java.util.List;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.dev.domain.ProjectDocument;
import com.ruoyi.dev.mapper.ProjectDocumentMapper;
import com.ruoyi.dev.service.IProjectDocumentService;

/**
 * 项目文档Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
@Service
public class ProjectDocumentServiceImpl implements IProjectDocumentService 
{
    @Autowired
    private ProjectDocumentMapper projectDocumentMapper;

    /**
     * 查询项目文档
     * 
     * @param id 项目文档主键
     * @return 项目文档
     */
    @Override
    public ProjectDocument selectProjectDocumentById(Long id)
    {
        return projectDocumentMapper.selectProjectDocumentById(id);
    }

    /**
     * 查询项目文档列表
     * 
     * @param projectDocument 项目文档
     * @return 项目文档
     */
    @Override
    public List<ProjectDocument> selectProjectDocumentList(ProjectDocument projectDocument)
    {
        return projectDocumentMapper.selectProjectDocumentList(projectDocument);
    }

    /**
     * 新增项目文档
     * 
     * @param projectDocument 项目文档
     * @return 结果
     */
    @Override
    public int insertProjectDocument(ProjectDocument projectDocument)
    {
        projectDocument.setCreateTime(DateUtils.getNowDate());
        projectDocument.setUploadTime(new Date());
        projectDocument.setUploaderId(SecurityUtils.getUserId());
        projectDocument.setCreateBy(SecurityUtils.getNickName());
        projectDocument.setCreateUserId(SecurityUtils.getUserId().toString());
        projectDocument.setDelFlag("0");
        
        if (projectDocument.getDownloadCount() == null) {
            projectDocument.setDownloadCount(0);
        }
        if (projectDocument.getViewCount() == null) {
            projectDocument.setViewCount(0);
        }
        
        return projectDocumentMapper.insertProjectDocument(projectDocument);
    }

    /**
     * 修改项目文档
     * 
     * @param projectDocument 项目文档
     * @return 结果
     */
    @Override
    public int updateProjectDocument(ProjectDocument projectDocument)
    {
        projectDocument.setUpdateTime(DateUtils.getNowDate());
        projectDocument.setUpdateBy(SecurityUtils.getNickName());
        projectDocument.setUpdateUserId(SecurityUtils.getUserId().toString());
        return projectDocumentMapper.updateProjectDocument(projectDocument);
    }

    /**
     * 批量删除项目文档
     * 
     * @param ids 需要删除的项目文档主键
     * @return 结果
     */
    @Override
    public int deleteProjectDocumentByIds(Long[] ids)
    {
        return projectDocumentMapper.deleteProjectDocumentByIds(ids);
    }

    /**
     * 删除项目文档信息
     * 
     * @param id 项目文档主键
     * @return 结果
     */
    @Override
    public int deleteProjectDocumentById(Long id)
    {
        return projectDocumentMapper.deleteProjectDocumentById(id);
    }

    /**
     * 上传项目文档
     * 
     * @param projectId 项目ID
     * @param file 文件
     * @param category 分类
     * @param version 版本
     * @param description 描述
     * @return 结果
     */
    @Override
    public AjaxResult uploadDocument(Long projectId, MultipartFile file, String category, String version, String description)
    {
        try
        {
            // 上传文件路径
            String filePath = RuoYiConfig.getUploadPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = fileName;
            
            // 创建文档记录
            ProjectDocument projectDocument = new ProjectDocument();
            projectDocument.setProjectId(projectId);
            projectDocument.setFileName(file.getOriginalFilename());
            projectDocument.setFileUrl(url);
            projectDocument.setFileSize(file.getSize());
            projectDocument.setFileType(file.getContentType());
            projectDocument.setCategory(category);
            projectDocument.setVersion(StringUtils.isNotEmpty(version) ? version : "1.0");
            projectDocument.setDescription(description);
            
            int result = insertProjectDocument(projectDocument);
            
            if (result > 0) {
                AjaxResult ajax = AjaxResult.success("文档上传成功");
                ajax.put("documentId", projectDocument.getId());
                ajax.put("fileName", projectDocument.getFileName());
                ajax.put("fileUrl", projectDocument.getFileUrl());
                return ajax;
            } else {
                return AjaxResult.error("文档保存失败");
            }
        }
        catch (Exception e)
        {
            return AjaxResult.error("文档上传失败：" + e.getMessage());
        }
    }

    /**
     * 下载项目文档
     * 
     * @param id 文档ID
     * @param response 响应对象
     */
    @Override
    public void downloadDocument(Long id, HttpServletResponse response)
    {
        try {
            ProjectDocument document = projectDocumentMapper.selectProjectDocumentById(id);
            if (document == null) {
                throw new RuntimeException("文档不存在");
            }
            
            String realFileName = document.getFileUrl().substring(document.getFileUrl().lastIndexOf("/") + 1);
            String filePath = RuoYiConfig.getUploadPath() + File.separator + realFileName;
            
            response.setContentType("application/octet-stream");
            response.setCharacterEncoding("utf-8");
            response.setContentLength((int) new File(filePath).length());
            response.setHeader("Content-Disposition", "attachment; filename=" + document.getFileName());
            
            FileInputStream fis = new FileInputStream(filePath);
            OutputStream os = response.getOutputStream();
            byte[] buffer = new byte[1024];
            int b = 0;
            while ((b = fis.read(buffer)) > 0) {
                os.write(buffer, 0, b);
            }
            fis.close();
            os.close();
            
            // 更新下载次数
            document.setDownloadCount(document.getDownloadCount() + 1);
            projectDocumentMapper.updateProjectDocument(document);
            
        } catch (Exception e) {
            throw new RuntimeException("文档下载失败：" + e.getMessage());
        }
    }

    /**
     * 预览项目文档
     * 
     * @param id 文档ID
     * @return 预览结果
     */
    @Override
    public AjaxResult previewDocument(Long id)
    {
        try {
            ProjectDocument document = projectDocumentMapper.selectProjectDocumentById(id);
            if (document == null) {
                return AjaxResult.error("文档不存在");
            }
            
            // 更新查看次数
            document.setViewCount(document.getViewCount() + 1);
            projectDocumentMapper.updateProjectDocument(document);
            
            AjaxResult ajax = AjaxResult.success("获取预览信息成功");
            ajax.put("document", document);
            ajax.put("previewUrl", document.getFileUrl());
            return ajax;
            
        } catch (Exception e) {
            return AjaxResult.error("获取预览信息失败：" + e.getMessage());
        }
    }

    /**
     * 获取文档版本历史
     * 
     * @param id 文档ID
     * @return 版本历史列表
     */
    @Override
    public List<?> getDocumentVersions(Long id)
    {
        // TODO: 实现版本历史功能，这里先返回空列表
        return List.of();
    }

    /**
     * 文档版本回滚
     * 
     * @param id 文档ID
     * @param version 版本号
     * @return 结果
     */
    @Override
    public AjaxResult rollbackDocument(Long id, String version)
    {
        // TODO: 实现版本回滚功能
        return AjaxResult.error("版本回滚功能暂未实现");
    }

    /**
     * 根据分类查询文档
     * 
     * @param projectId 项目ID
     * @param category 分类
     * @return 文档列表
     */
    @Override
    public List<ProjectDocument> selectDocumentsByCategory(Long projectId, String category)
    {
        return projectDocumentMapper.selectDocumentsByProjectIdAndCategory(projectId, category);
    }

    /**
     * 根据文件名搜索文档
     * 
     * @param projectId 项目ID
     * @param fileName 文件名
     * @return 文档列表
     */
    @Override
    public List<ProjectDocument> searchDocumentsByFileName(Long projectId, String fileName)
    {
        ProjectDocument searchParam = new ProjectDocument();
        searchParam.setProjectId(projectId);
        searchParam.setFileName(fileName);
        return projectDocumentMapper.selectProjectDocumentList(searchParam);
    }

    /**
     * 获取热门文档
     * 
     * @param projectId 项目ID
     * @param limit 限制数量
     * @return 热门文档列表
     */
    @Override
    public List<ProjectDocument> getPopularDocuments(Long projectId, int limit)
    {
        // TODO: 实现热门文档查询，这里先返回项目下的所有文档
        ProjectDocument searchParam = new ProjectDocument();
        searchParam.setProjectId(projectId);
        return projectDocumentMapper.selectProjectDocumentList(searchParam);
    }

    /**
     * 获取最新文档
     * 
     * @param projectId 项目ID
     * @param limit 限制数量
     * @return 最新文档列表
     */
    @Override
    public List<ProjectDocument> getLatestDocuments(Long projectId, int limit)
    {
        // TODO: 实现最新文档查询，这里先返回项目下的所有文档
        ProjectDocument searchParam = new ProjectDocument();
        searchParam.setProjectId(projectId);
        return projectDocumentMapper.selectProjectDocumentList(searchParam);
    }

    /**
     * 获取文档统计信息
     * 
     * @param projectId 项目ID
     * @return 统计信息
     */
    @Override
    public AjaxResult getDocumentStatistics(Long projectId)
    {
        try {
            ProjectDocument searchParam = new ProjectDocument();
            searchParam.setProjectId(projectId);
            List<ProjectDocument> documents = projectDocumentMapper.selectProjectDocumentList(searchParam);
            
            int totalCount = documents.size();
            long totalSize = documents.stream().mapToLong(doc -> doc.getFileSize() != null ? doc.getFileSize() : 0).sum();
            int totalDownloads = documents.stream().mapToInt(doc -> doc.getDownloadCount() != null ? doc.getDownloadCount() : 0).sum();
            int totalViews = documents.stream().mapToInt(doc -> doc.getViewCount() != null ? doc.getViewCount() : 0).sum();
            
            AjaxResult ajax = AjaxResult.success("获取统计信息成功");
            ajax.put("totalCount", totalCount);
            ajax.put("totalSize", totalSize);
            ajax.put("totalDownloads", totalDownloads);
            ajax.put("totalViews", totalViews);
            
            return ajax;
        } catch (Exception e) {
            return AjaxResult.error("获取统计信息失败：" + e.getMessage());
        }
    }

    /**
     * 保存项目文档信息
     * 
     * @param projectDocument 项目文档
     * @return 结果
     */
    @Override
    public AjaxResult saveDocumentInfo(ProjectDocument projectDocument)
    {
        try {
            // 验证必填字段
            if (projectDocument.getProjectId() == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            if (StringUtils.isEmpty(projectDocument.getFileName())) {
                return AjaxResult.error("文件名称不能为空");
            }
            // 设置默认值
            if (StringUtils.isEmpty(projectDocument.getVersion())) {
                projectDocument.setVersion("1.0");
            }
            
            int result = insertProjectDocument(projectDocument);
            
            if (result > 0) {
                AjaxResult ajax = AjaxResult.success("文档信息保存成功");
                ajax.put("documentId", projectDocument.getId());
                return ajax;
            } else {
                return AjaxResult.error("文档信息保存失败");
            }
        } catch (Exception e) {
            return AjaxResult.error("文档信息保存失败：" + e.getMessage());
        }
    }
} 