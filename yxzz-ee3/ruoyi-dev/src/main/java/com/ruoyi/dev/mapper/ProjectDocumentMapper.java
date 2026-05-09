package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ProjectDocument;
import org.apache.ibatis.annotations.Param;

/**
 * 项目文档Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface ProjectDocumentMapper 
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
     * 删除项目文档
     * 
     * @param id 项目文档主键
     * @return 结果
     */
    public int deleteProjectDocumentById(Long id);

    /**
     * 批量删除项目文档
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectDocumentByIds(Long[] ids);

    /**
     * 根据项目ID查询文档列表
     * 
     * @param projectId 项目ID
     * @return 文档集合
     */
    public List<ProjectDocument> selectDocumentsByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据项目ID和分类查询文档列表
     * 
     * @param projectId 项目ID
     * @param category 文档分类
     * @return 文档集合
     */
    public List<ProjectDocument> selectDocumentsByProjectIdAndCategory(@Param("projectId") Long projectId, @Param("category") String category);

    /**
     * 根据上传者ID查询文档列表
     * 
     * @param uploaderId 上传者ID
     * @return 文档集合
     */
    public List<ProjectDocument> selectDocumentsByUploaderId(@Param("uploaderId") Long uploaderId);

    /**
     * 根据文件名搜索文档
     * 
     * @param projectId 项目ID
     * @param fileName 文件名
     * @return 文档集合
     */
    public List<ProjectDocument> selectDocumentsByFileName(@Param("projectId") Long projectId, @Param("fileName") String fileName);

    /**
     * 更新文档下载次数
     * 
     * @param id 文档ID
     * @return 结果
     */
    public int updateDownloadCount(@Param("id") Long id);

    /**
     * 更新文档查看次数
     * 
     * @param id 文档ID
     * @return 结果
     */
    public int updateViewCount(@Param("id") Long id);

    /**
     * 统计项目文档数量
     * 
     * @param projectId 项目ID
     * @return 文档数量
     */
    public int countDocumentsByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据项目ID删除所有文档
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int deleteByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据分类统计文档数量
     * 
     * @param projectId 项目ID
     * @param category 文档分类
     * @return 文档数量
     */
    public int countDocumentsByCategory(@Param("projectId") Long projectId, @Param("category") String category);

    /**
     * 查询热门文档（按下载次数排序）
     * 
     * @param projectId 项目ID
     * @param limit 限制数量
     * @return 文档集合
     */
    public List<ProjectDocument> selectPopularDocuments(@Param("projectId") Long projectId, @Param("limit") int limit);

    /**
     * 查询最新文档
     * 
     * @param projectId 项目ID
     * @param limit 限制数量
     * @return 文档集合
     */
    public List<ProjectDocument> selectLatestDocuments(@Param("projectId") Long projectId, @Param("limit") int limit);

    /**
     * 根据文件类型查询文档
     * 
     * @param projectId 项目ID
     * @param fileType 文件类型
     * @return 文档集合
     */
    public List<ProjectDocument> selectDocumentsByFileType(@Param("projectId") Long projectId, @Param("fileType") String fileType);

    /**
     * 统计项目文档总大小
     * 
     * @param projectId 项目ID
     * @return 总大小（字节）
     */
    public Long sumDocumentsSizeByProjectId(@Param("projectId") Long projectId);
} 