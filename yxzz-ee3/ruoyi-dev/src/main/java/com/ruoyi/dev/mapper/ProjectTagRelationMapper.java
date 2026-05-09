package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ProjectTagRelation;
import org.apache.ibatis.annotations.Param;

/**
 * 项目标签关联Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface ProjectTagRelationMapper 
{
    /**
     * 查询项目标签关联
     * 
     * @param id 项目标签关联主键
     * @return 项目标签关联
     */
    public ProjectTagRelation selectProjectTagRelationById(Long id);

    /**
     * 查询项目标签关联列表
     * 
     * @param projectTagRelation 项目标签关联
     * @return 项目标签关联集合
     */
    public List<ProjectTagRelation> selectProjectTagRelationList(ProjectTagRelation projectTagRelation);

    /**
     * 新增项目标签关联
     * 
     * @param projectTagRelation 项目标签关联
     * @return 结果
     */
    public int insertProjectTagRelation(ProjectTagRelation projectTagRelation);

    /**
     * 修改项目标签关联
     * 
     * @param projectTagRelation 项目标签关联
     * @return 结果
     */
    public int updateProjectTagRelation(ProjectTagRelation projectTagRelation);

    /**
     * 删除项目标签关联
     * 
     * @param id 项目标签关联主键
     * @return 结果
     */
    public int deleteProjectTagRelationById(Long id);

    /**
     * 批量删除项目标签关联
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectTagRelationByIds(Long[] ids);

    /**
     * 批量插入项目标签关联
     * 
     * @param relations 项目标签关联集合
     * @return 结果
     */
    public int batchInsertProjectTagRelation(List<ProjectTagRelation> relations);

    /**
     * 根据项目ID删除标签关联
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int deleteByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据标签ID删除关联
     * 
     * @param tagId 标签ID
     * @return 结果
     */
    public int deleteByTagId(@Param("tagId") Long tagId);

    /**
     * 根据项目ID和标签ID删除关联
     * 
     * @param projectId 项目ID
     * @param tagId 标签ID
     * @return 结果
     */
    public int deleteByProjectIdAndTagId(@Param("projectId") Long projectId, @Param("tagId") Long tagId);

    /**
     * 根据项目ID和标签ID数组删除关联
     * 
     * @param projectId 项目ID
     * @param tagIds 标签ID数组
     * @return 结果
     */
    public int deleteByProjectIdAndTagIds(@Param("projectId") Long projectId, @Param("tagIds") Long[] tagIds);

    /**
     * 检查项目标签关联是否存在
     * 
     * @param projectId 项目ID
     * @param tagId 标签ID
     * @return 结果
     */
    public int checkRelationExists(@Param("projectId") Long projectId, @Param("tagId") Long tagId);

    /**
     * 根据项目ID查询关联的标签ID列表
     * 
     * @param projectId 项目ID
     * @return 标签ID集合
     */
    public List<Long> selectTagIdsByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据标签ID查询关联的项目ID列表
     * 
     * @param tagId 标签ID
     * @return 项目ID集合
     */
    public List<Long> selectProjectIdsByTagId(@Param("tagId") Long tagId);
} 