package com.ruoyi.dev.service.impl;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.dev.mapper.ProjectGoalAttachmentMapper;
import com.ruoyi.dev.domain.ProjectGoalAttachment;
import com.ruoyi.dev.service.IProjectGoalAttachmentService;
import static com.ruoyi.dev.service.impl.BaseServiceUtils.*;

/**
 * 项目目标附件Service业务层处理
 * 
 * @author ruoyi
 */
@Service
@Transactional
public class ProjectGoalAttachmentServiceImpl implements IProjectGoalAttachmentService 
{
    private static final Logger log = LoggerFactory.getLogger(ProjectGoalAttachmentServiceImpl.class);

    @Autowired
    private ProjectGoalAttachmentMapper projectGoalAttachmentMapper;

    /**
     * 查询项目目标附件
     * 
     * @param id 项目目标附件主键
     * @return 项目目标附件
     */
    @Override
    public ProjectGoalAttachment selectProjectGoalAttachmentById(Long id)
    {
        if (id == null || id <= 0) {
            throw new ServiceException("附件ID无效");
        }
        return projectGoalAttachmentMapper.selectProjectGoalAttachmentById(id);
    }

    /**
     * 根据项目ID查询附件列表
     * 
     * @param projectId 项目ID
     * @return 项目目标附件集合
     */
    @Override
    public List<ProjectGoalAttachment> selectProjectGoalAttachmentsByProjectId(Long projectId)
    {
        if (projectId == null || projectId <= 0) {
            return new ArrayList<>();
        }
        List<ProjectGoalAttachment> list = projectGoalAttachmentMapper.selectProjectGoalAttachmentsByProjectId(projectId);
        return list != null ? list : new ArrayList<>();
    }

    /**
     * 查询项目目标附件列表
     * 
     * @param projectGoalAttachment 项目目标附件
     * @return 项目目标附件
     */
    @Override
    public List<ProjectGoalAttachment> selectProjectGoalAttachmentList(ProjectGoalAttachment projectGoalAttachment)
    {
        return projectGoalAttachmentMapper.selectProjectGoalAttachmentList(projectGoalAttachment);
    }

    /**
     * 分页查询项目目标附件列表
     * 
     * @param query 查询条件
     * @return 项目目标附件集合
     */
    @Override
    public List<ProjectGoalAttachment> page(Map<String, Object> query)
    {
        ProjectGoalAttachment projectGoalAttachment = new ProjectGoalAttachment();
        
        // 解析查询参数
        if (query.containsKey("projectId")) {
            projectGoalAttachment.setProjectId(toLong(query.get("projectId")));
        }

        Map<String, Object> params = new HashMap<>();
        if (query.containsKey("keyword")) {
            params.put("keyword", query.get("keyword"));
        }

        List<ProjectGoalAttachment> list = projectGoalAttachmentMapper.selectProjectGoalAttachmentListWithParams(
            projectGoalAttachment, params);
        return list != null ? list : new ArrayList<>();
    }

    /**
     * 新增项目目标附件
     * 
     * @param projectGoalAttachment 项目目标附件
     * @return 附件ID
     */
    @Override
    public Long insertProjectGoalAttachment(ProjectGoalAttachment projectGoalAttachment)
    {
        // 设置创建信息
        projectGoalAttachment.setCreateBy(SecurityUtils.getUsername());
        projectGoalAttachment.setCreateTime(DateUtils.getNowDate());
        projectGoalAttachment.setDelFlag("0");

        int result = projectGoalAttachmentMapper.insertProjectGoalAttachment(projectGoalAttachment);
        if (result <= 0) {
            throw new ServiceException("新增附件失败");
        }

        return projectGoalAttachment.getId();
    }

    /**
     * 批量新增项目目标附件
     * 
     * @param attachments 项目目标附件列表
     * @return 影响行数
     */
    @Override
    public int batchInsertProjectGoalAttachments(List<ProjectGoalAttachment> attachments)
    {
        if (attachments == null || attachments.isEmpty()) {
            return 0;
        }

        // 验证并设置基础信息
        String currentUser = SecurityUtils.getUsername();
        Date currentTime = DateUtils.getNowDate();
        
        for (ProjectGoalAttachment attachment : attachments) {
            attachment.setCreateBy(currentUser);
            attachment.setCreateTime(currentTime);
            attachment.setDelFlag("0");
        }

        return projectGoalAttachmentMapper.batchInsertProjectGoalAttachments(attachments);
    }

    /**
     * 修改项目目标附件
     * 
     * @param projectGoalAttachment 项目目标附件
     * @return 影响行数
     */
    @Override
    public int updateProjectGoalAttachment(ProjectGoalAttachment projectGoalAttachment)
    {
        // 参数验证
        if (projectGoalAttachment.getId() == null || projectGoalAttachment.getId() <= 0) {
            throw new ServiceException("附件ID不能为空");
        }
        // 设置更新信息
        projectGoalAttachment.setUpdateBy(SecurityUtils.getUsername());
        projectGoalAttachment.setUpdateTime(DateUtils.getNowDate());

        return projectGoalAttachmentMapper.updateProjectGoalAttachment(projectGoalAttachment);
    }

    /**
     * 批量删除项目目标附件
     * 
     * @param ids 需要删除的项目目标附件主键
     * @return 结果
     */
    @Override
    public int deleteProjectGoalAttachmentByIds(Long[] ids)
    {
        if (ids == null || ids.length == 0) {
            throw new ServiceException("删除ID不能为空");
        }
        return projectGoalAttachmentMapper.deleteProjectGoalAttachmentByIds(ids);
    }

    /**
     * 删除项目目标附件信息
     * 
     * @param id 项目目标附件主键
     * @return 结果
     */
    @Override
    public int deleteProjectGoalAttachmentById(Long id)
    {
        if (id == null || id <= 0) {
            throw new ServiceException("附件ID无效");
        }
        return projectGoalAttachmentMapper.deleteProjectGoalAttachmentById(id);
    }

    /**
     * 根据项目ID删除所有附件（用于先删除后新增的批量处理）
     * 
     * @param projectId 项目ID
     * @return 影响行数
     */
    @Override
    public int deleteProjectGoalAttachmentsByProjectId(Long projectId)
    {
        if (projectId == null || projectId <= 0) {
            return 0;
        }
        return projectGoalAttachmentMapper.deleteProjectGoalAttachmentsByProjectId(projectId);
    }

    /**
     * 替换项目的附件列表（先删除后新增）
     * 
     * @param projectId 项目ID
     * @param attachments 新的附件列表
     * @return 影响行数
     */
    @Override
    @Transactional
    public int replaceProjectGoalAttachments(Long projectId, List<ProjectGoalAttachment> attachments)
    {
        if (projectId == null || projectId <= 0) {
            throw new ServiceException("项目ID无效");
        }

        // 先删除该项目的所有附件
        deleteProjectGoalAttachmentsByProjectId(projectId);

        // 如果新附件列表为空，则只删除不新增
        if (attachments == null || attachments.isEmpty()) {
            log.info("清空了项目 {} 的所有附件", projectId);
            return 0;
        }

        // 批量新增新的附件
        attachments.forEach(attachment -> attachment.setProjectId(projectId));
        int result = batchInsertProjectGoalAttachments(attachments);
        
        log.info("替换了项目 {} 的附件，新增 {} 个附件", projectId, result);
        return result;
    }

    /**
     * 统计项目目标附件数量
     * 
     * @param query 查询条件
     * @return 数量
     */
    @Override
    public long countProjectGoalAttachments(Map<String, Object> query)
    {
        List<ProjectGoalAttachment> list = page(query);
        return list != null ? list.size() : 0;
    }

}
