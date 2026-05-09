package com.ruoyi.dev.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.dev.mapper.ProjectTagMapper;
import com.ruoyi.dev.domain.ProjectTag;
import com.ruoyi.dev.service.IProjectTagService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 项目标签Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
@Service
public class ProjectTagServiceImpl implements IProjectTagService 
{
    @Autowired
    private ProjectTagMapper projectTagMapper;

    /**
     * 查询项目标签
     * 
     * @param id 项目标签主键
     * @return 项目标签
     */
    @Override
    public ProjectTag selectProjectTagById(Long id)
    {
        return projectTagMapper.selectProjectTagById(id);
    }

    /**
     * 查询项目标签列表
     * 
     * @param projectTag 项目标签
     * @return 项目标签
     */
    @Override
    public List<ProjectTag> selectProjectTagList(ProjectTag projectTag)
    {
        return projectTagMapper.selectProjectTagList(projectTag);
    }

    /**
     * 新增项目标签
     * 
     * @param projectTag 项目标签
     * @return 结果
     */
    @Override
    public int insertProjectTag(ProjectTag projectTag)
    {
        projectTag.setCreateBy(SecurityUtils.getNickName());
        projectTag.setCreateTime(DateUtils.getNowDate());
        return projectTagMapper.insertProjectTag(projectTag);
    }

    /**
     * 修改项目标签
     * 
     * @param projectTag 项目标签
     * @return 结果
     */
    @Override
    public int updateProjectTag(ProjectTag projectTag)
    {
        projectTag.setUpdateBy(SecurityUtils.getNickName());
        projectTag.setUpdateTime(DateUtils.getNowDate());
        return projectTagMapper.updateProjectTag(projectTag);
    }

    /**
     * 批量删除项目标签
     * 
     * @param ids 需要删除的项目标签主键
     * @return 结果
     */
    @Override
    public int deleteProjectTagByIds(Long[] ids)
    {
        return projectTagMapper.deleteProjectTagByIds(ids);
    }

    /**
     * 删除项目标签信息
     * 
     * @param id 项目标签主键
     * @return 结果
     */
    @Override
    public int deleteProjectTagById(Long id)
    {
        return projectTagMapper.deleteProjectTagById(id);
    }

    /**
     * 根据项目ID查询标签列表
     * 
     * @param projectId 项目ID
     * @return 标签列表
     */
    @Override
    public List<ProjectTag> selectTagsByProjectId(Long projectId)
    {
        ProjectTag projectTag = new ProjectTag();
        projectTag.setProjectId(projectId);
        return projectTagMapper.selectProjectTagList(projectTag);
    }

    /**
     * 查询系统标签库
     * 
     * @return 系统标签集合
     */
    @Override
    public List<ProjectTag> selectSystemTags()
    {
        // 简单实现，返回所有标签
        return projectTagMapper.selectProjectTagList(new ProjectTag());
    }

    /**
     * 根据标签类型查询标签
     * 
     * @param tagType 标签类型
     * @return 标签集合
     */
    @Override
    public List<ProjectTag> selectTagsByType(String tagType)
    {
        ProjectTag projectTag = new ProjectTag();
        projectTag.setTagType(tagType);
        return projectTagMapper.selectProjectTagList(projectTag);
    }

    /**
     * 根据标签分类查询标签
     * 
     * @param category 标签分类
     * @return 标签集合
     */
    @Override
    public List<ProjectTag> selectTagsByCategory(String category)
    {
        ProjectTag projectTag = new ProjectTag();
        projectTag.setCategory(category);
        return projectTagMapper.selectProjectTagList(projectTag);
    }

    /**
     * 检查标签名称是否存在
     * 
     * @param tagName 标签名称
     * @param projectId 项目ID（可选）
     * @return 是否存在
     */
    @Override
    public boolean checkTagNameExists(String tagName, Long projectId)
    {
        ProjectTag searchTag = new ProjectTag();
        searchTag.setTagName(tagName);
        if (projectId != null) {
            searchTag.setProjectId(projectId);
        }
        List<ProjectTag> list = projectTagMapper.selectProjectTagList(searchTag);
        return !list.isEmpty();
    }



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
    @Override
    public ProjectTag createProjectTag(Long projectId, String tagName, String tagColor, String tagType, String description, String category)
    {
        ProjectTag tag = new ProjectTag();
        tag.setProjectId(projectId);
        tag.setTagName(tagName);
        tag.setTagColor(tagColor);
        tag.setTagType(tagType);
        tag.setDescription(description);
        tag.setCategory(category);
        tag.setCreateTime(DateUtils.getNowDate());
        tag.setCreateBy(SecurityUtils.getNickName());
        
        projectTagMapper.insertProjectTag(tag);
        return tag;
    }

    /**
     * 批量创建标签
     * 
     * @param projectId 项目ID
     * @param tags 标签数组
     * @return 结果
     */
    @Override
    @Transactional
    public int batchCreateTags(Long projectId, ProjectTag[] tags)
    {
        int result = 0;
        for (ProjectTag tag : tags) {
            tag.setProjectId(projectId);
            tag.setCreateTime(DateUtils.getNowDate());
            tag.setCreateBy(SecurityUtils.getNickName());
            result += projectTagMapper.insertProjectTag(tag);
        }
        return result;
    }
} 