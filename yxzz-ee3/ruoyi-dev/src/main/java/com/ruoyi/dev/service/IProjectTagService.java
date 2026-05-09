package com.ruoyi.dev.service;

import java.util.List;
import com.ruoyi.dev.domain.ProjectTag;

/**
 * 项目标签Service接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface IProjectTagService 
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
     * 批量删除项目标签
     * 
     * @param ids 需要删除的项目标签主键集合
     * @return 结果
     */
    public int deleteProjectTagByIds(Long[] ids);

    /**
     * 删除项目标签信息
     * 
     * @param id 项目标签主键
     * @return 结果
     */
    public int deleteProjectTagById(Long id);

    /**
     * 根据项目ID查询标签列表
     * 
     * @param projectId 项目ID
     * @return 标签集合
     */
    public List<ProjectTag> selectTagsByProjectId(Long projectId);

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
    public List<ProjectTag> selectTagsByType(String tagType);

    /**
     * 根据标签分类查询标签
     * 
     * @param category 标签分类
     * @return 标签集合
     */
    public List<ProjectTag> selectTagsByCategory(String category);

    /**
     * 检查标签名称是否存在
     * 
     * @param tagName 标签名称
     * @param projectId 项目ID
     * @return 结果
     */
    public boolean checkTagNameExists(String tagName, Long projectId);



    /**
     * 创建项目标签
     * 
     * @param projectId 项目ID
     * @param tagName 标签名称
     * @param tagColor 标签颜色
     * @param tagType 标签类型
     * @param description 标签描述
     * @param category 标签分类
     * @return 标签对象
     */
    public ProjectTag createProjectTag(Long projectId, String tagName, String tagColor, String tagType, String description, String category);

    /**
     * 批量创建标签
     * 
     * @param projectId 项目ID
     * @param tags 标签数组
     * @return 结果
     */
    public int batchCreateTags(Long projectId, ProjectTag[] tags);
} 