package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.ProjectGoalAttachment;
import java.util.List;
import java.util.Map;

/**
 * 项目目标附件Service接口
 * 
 * @author ruoyi
 */
public interface IProjectGoalAttachmentService 
{
    /**
     * 查询项目目标附件
     * 
     * @param id 项目目标附件主键
     * @return 项目目标附件
     */
    public ProjectGoalAttachment selectProjectGoalAttachmentById(Long id);

    /**
     * 根据项目ID查询附件列表
     * 
     * @param projectId 项目ID
     * @return 项目目标附件集合
     */
    public List<ProjectGoalAttachment> selectProjectGoalAttachmentsByProjectId(Long projectId);

    /**
     * 查询项目目标附件列表
     * 
     * @param projectGoalAttachment 项目目标附件
     * @return 项目目标附件集合
     */
    public List<ProjectGoalAttachment> selectProjectGoalAttachmentList(ProjectGoalAttachment projectGoalAttachment);

    /**
     * 分页查询项目目标附件列表
     * 
     * @param query 查询条件
     * @return 项目目标附件集合
     */
    public List<ProjectGoalAttachment> page(Map<String, Object> query);

    /**
     * 新增项目目标附件
     * 
     * @param projectGoalAttachment 项目目标附件
     * @return 附件ID
     */
    public Long insertProjectGoalAttachment(ProjectGoalAttachment projectGoalAttachment);

    /**
     * 批量新增项目目标附件
     * 
     * @param attachments 项目目标附件列表
     * @return 影响行数
     */
    public int batchInsertProjectGoalAttachments(List<ProjectGoalAttachment> attachments);

    /**
     * 修改项目目标附件
     * 
     * @param projectGoalAttachment 项目目标附件
     * @return 影响行数
     */
    public int updateProjectGoalAttachment(ProjectGoalAttachment projectGoalAttachment);

    /**
     * 批量删除项目目标附件
     * 
     * @param ids 需要删除的项目目标附件主键集合
     * @return 结果
     */
    public int deleteProjectGoalAttachmentByIds(Long[] ids);

    /**
     * 删除项目目标附件信息
     * 
     * @param id 项目目标附件主键
     * @return 结果
     */
    public int deleteProjectGoalAttachmentById(Long id);

    /**
     * 根据项目ID删除所有附件（用于先删除后新增的批量处理）
     * 
     * @param projectId 项目ID
     * @return 影响行数
     */
    public int deleteProjectGoalAttachmentsByProjectId(Long projectId);

    /**
     * 替换项目的附件列表（先删除后新增）
     * 
     * @param projectId 项目ID
     * @param attachments 新的附件列表
     * @return 影响行数
     */
    public int replaceProjectGoalAttachments(Long projectId, List<ProjectGoalAttachment> attachments);

    /**
     * 统计项目目标附件数量
     * 
     * @param query 查询条件
     * @return 数量
     */
    public long countProjectGoalAttachments(Map<String, Object> query);
}
