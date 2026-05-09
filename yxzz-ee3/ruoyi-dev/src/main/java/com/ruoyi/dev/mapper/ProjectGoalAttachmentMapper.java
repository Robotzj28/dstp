package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectGoalAttachment;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 项目目标附件Mapper接口
 * 
 * @author ruoyi
 */
public interface ProjectGoalAttachmentMapper 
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
     * 根据参数查询项目目标附件列表
     * 
     * @param projectGoalAttachment 项目目标附件基础信息
     * @param params 查询参数
     * @return 项目目标附件集合
     */
    public List<ProjectGoalAttachment> selectProjectGoalAttachmentListWithParams(
            @Param("projectGoalAttachment") ProjectGoalAttachment projectGoalAttachment, 
            @Param("params") Map<String, Object> params);

    /**
     * 新增项目目标附件
     * 
     * @param projectGoalAttachment 项目目标附件
     * @return 结果
     */
    public int insertProjectGoalAttachment(ProjectGoalAttachment projectGoalAttachment);

    /**
     * 批量新增项目目标附件
     * 
     * @param attachments 项目目标附件列表
     * @return 结果
     */
    public int batchInsertProjectGoalAttachments(@Param("attachments") List<ProjectGoalAttachment> attachments);

    /**
     * 修改项目目标附件
     * 
     * @param projectGoalAttachment 项目目标附件
     * @return 结果
     */
    public int updateProjectGoalAttachment(ProjectGoalAttachment projectGoalAttachment);

    /**
     * 删除项目目标附件
     * 
     * @param id 项目目标附件主键
     * @return 结果
     */
    public int deleteProjectGoalAttachmentById(Long id);

    /**
     * 批量删除项目目标附件
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteProjectGoalAttachmentByIds(Long[] ids);

    /**
     * 根据项目ID删除所有附件
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int deleteProjectGoalAttachmentsByProjectId(Long projectId);
}
