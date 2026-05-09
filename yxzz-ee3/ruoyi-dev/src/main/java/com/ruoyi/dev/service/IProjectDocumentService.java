package com.ruoyi.dev.service;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.dev.domain.ProjectDocument;

/**
 * 项目文档Service接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface IProjectDocumentService 
{
    /**
     * 查询项目文档
     *
     * @param id 项目文档主键
     * @return 项目文档
     */
    public ProjectDocument selectProjectDocumentById(Long id);

    /**
     * 查询项目文档列表
     *
     * @param projectDocument 项目文档
     * @return 项目文档集合
     */
    public List<ProjectDocument> selectProjectDocumentList(ProjectDocument projectDocument);

    /**
     * 新增项目文档
     *
     * @param projectDocument 项目文档
     * @return 结果
     */
    public int insertProjectDocument(ProjectDocument projectDocument);

    /**
     * 修改项目文档
     *
     * @param projectDocument 项目文档
     * @return 结果
     */
    public int updateProjectDocument(ProjectDocument projectDocument);

    /**
     * 批量删除项目文档
     *
     * @param ids 需要删除的项目文档主键集合
     * @return 结果
     */
    public int deleteProjectDocumentByIds(Long[] ids);

    /**
     * 删除项目文档信息
     *
     * @param id 项目文档主键
     * @return 结果
     */
    public int deleteProjectDocumentById(Long id);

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
    public AjaxResult uploadDocument(Long projectId, MultipartFile file, String category, String version, String description);

    /**
     * 下载项目文档
     *
     * @param id 文档ID
     * @param response 响应对象
     */
    public void downloadDocument(Long id, HttpServletResponse response);

    /**
     * 预览项目文档
     *
     * @param id 文档ID
     * @return 预览结果
     */
    public AjaxResult previewDocument(Long id);

    /**
     * 获取文档版本历史
     *
     * @param id 文档ID
     * @return 版本历史列表
     */
    public List<?> getDocumentVersions(Long id);

    /**
     * 文档版本回滚
     *
     * @param id 文档ID
     * @param version 版本号
     * @return 结果
     */
    public AjaxResult rollbackDocument(Long id, String version);

    /**
     * 根据分类查询文档
     *
     * @param projectId 项目ID
     * @param category 分类
     * @return 文档列表
     */
    public List<ProjectDocument> selectDocumentsByCategory(Long projectId, String category);

    /**
     * 根据文件名搜索文档
     *
     * @param projectId 项目ID
     * @param fileName 文件名
     * @return 文档列表
     */
    public List<ProjectDocument> searchDocumentsByFileName(Long projectId, String fileName);

    /**
     * 获取热门文档
     *
     * @param projectId 项目ID
     * @param limit 限制数量
     * @return 热门文档列表
     */
    public List<ProjectDocument> getPopularDocuments(Long projectId, int limit);

    /**
     * 获取最新文档
     *
     * @param projectId 项目ID
     * @param limit 限制数量
     * @return 最新文档列表
     */
    public List<ProjectDocument> getLatestDocuments(Long projectId, int limit);

    /**
     * 获取文档统计信息
     *
     * @param projectId 项目ID
     * @return 统计信息
     */
    public AjaxResult getDocumentStatistics(Long projectId);

    /**
     * 保存项目文档信息
     *
     * @param projectDocument 项目文档
     * @return 结果
     */
    public AjaxResult saveDocumentInfo(ProjectDocument projectDocument);
} 