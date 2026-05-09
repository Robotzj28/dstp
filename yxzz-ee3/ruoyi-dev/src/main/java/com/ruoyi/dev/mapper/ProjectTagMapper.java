package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ProjectTag;
import org.apache.ibatis.annotations.Param;

/**
 * 项目标签Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface ProjectTagMapper 
{
    /**
     * 查询项目标签
     * 
     * @param id 项目标签主键
     * @return 项目标签
     */
    public ProjectTag selectProjectTagById(Long id);

    /**
     * 查询项目标签列表
     * 
     * @param projectTag 项目标签
     * @return 项目标签集合
     */
    public List<ProjectTag> selectProjectTagList(ProjectTag projectTag);

    /**
     * 新增项目标签
     * 
     * @param projectTag 项目标签
     * @return 结果
     */
    public int insertProjectTag(ProjectTag projectTag);

    /**
     * 修改项目标签
     * 
     * @param projectTag 项目标签
     * @return 结果
     */
    public int updateProjectTag(ProjectTag projectTag);

    /**
     * 删除项目标签
     * 
     * @param id 项目标签主键
     * @return 结果
     */
    public int deleteProjectTagById(Long id);

    /**
     * 批量删除项目标签
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectTagByIds(Long[] ids);

    /**
     * 根据项目ID查询标签列表
     * 
     * @param projectId 项目ID
     * @return 标签集合
     */
    public List<ProjectTag> selectTagsByProjectId(@Param("projectId") Long projectId);

    /**
     * 查询系统标签库
     * 
     * @return 系统标签集合
     */
    public List<ProjectTag> selectSystemTags();

    /**
     * 根据标签类型查询标签
     * 
     * @param tagType 标签类型
     * @return 标签集合
     */
    public List<ProjectTag> selectTagsByType(@Param("tagType") String tagType);

    /**
     * 根据标签分类查询标签
     * 
     * @param category 标签分类
     * @return 标签集合
     */
    public List<ProjectTag> selectTagsByCategory(@Param("category") String category);

    /**
     * 检查标签名称是否存在
     * 
     * @param tagName 标签名称
     * @param projectId 项目ID
     * @return 结果
     */
    public int checkTagNameExists(@Param("tagName") String tagName, @Param("projectId") Long projectId);

    /**
     * 更新标签使用次数
     * 
     * @param tagId 标签ID
     * @param increment 增量
     * @return 结果
     */
    public int updateTagUsageCount(@Param("tagId") Long tagId, @Param("increment") int increment);

    /**
     * 根据使用次数排序查询热门标签
     * 
     * @param limit 限制数量
     * @return 标签集合
     */
    public List<ProjectTag> selectPopularTags(@Param("limit") int limit);

    /**
     * 根据项目ID删除项目标签
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int deleteTagsByProjectId(@Param("projectId") Long projectId);
} 