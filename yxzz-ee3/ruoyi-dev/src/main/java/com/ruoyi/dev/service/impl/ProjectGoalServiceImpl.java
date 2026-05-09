package com.ruoyi.dev.service.impl;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.dev.mapper.ProjectGoalMapper;
import com.ruoyi.dev.mapper.ProjectMapper;
import com.ruoyi.dev.domain.ProjectGoal;
import com.ruoyi.dev.domain.Project;
import com.ruoyi.dev.service.IProjectGoalService;
import com.ruoyi.dev.service.IProjectGoalAttachmentService;
import static com.ruoyi.dev.service.impl.BaseServiceUtils.*;

/**
 * 项目目标管理Service业务层处理
 * 
 * @author ruoyi
 */
@Service
@Transactional
public class ProjectGoalServiceImpl implements IProjectGoalService 
{
    private static final Logger log = LoggerFactory.getLogger(ProjectGoalServiceImpl.class);

    @Autowired
    private ProjectGoalMapper projectGoalMapper;

    @Autowired
    private ProjectMapper projectMapper;

    @Autowired
    private IProjectGoalAttachmentService projectGoalAttachmentService;

    /**
     * 查询项目目标管理
     * 
     * @param id 项目目标管理主键
     * @return 项目目标管理
     */
    @Override
    public ProjectGoal selectProjectGoalById(Long id)
    {
        if (id == null || id <= 0) {
            throw new ServiceException("项目目标ID无效");
        }
        return projectGoalMapper.selectProjectGoalById(id);
    }

    /**
     * 根据项目ID查询项目目标详情（包含附件列表）
     * 
     * @param projectId 项目ID
     * @return 项目目标管理
     */
    @Override
    public ProjectGoal selectProjectGoalDetailByProjectId(Long projectId)
    {
        if (projectId == null || projectId <= 0) {
            throw new ServiceException("项目ID无效");
        }

        ProjectGoal projectGoal = projectGoalMapper.selectProjectGoalByProjectId(projectId);
        if (projectGoal != null) {
            // 查询附件列表
            projectGoal.setAttachments(
                projectGoalAttachmentService.selectProjectGoalAttachmentsByProjectId(projectId)
            );
        }
        return projectGoal;
    }

    /**
     * 查询项目目标管理列表
     * 
     * @param projectGoal 项目目标管理
     * @return 项目目标管理
     */
    @Override
    public List<ProjectGoal> selectProjectGoalList(ProjectGoal projectGoal)
    {
        return projectGoalMapper.selectProjectGoalList(projectGoal);
    }

    /**
     * 分页查询项目目标管理列表
     * 
     * @param query 查询条件
     * @return 项目目标管理集合
     */
    @Override
    public List<ProjectGoal> page(Map<String, Object> query)
    {
        ProjectGoal projectGoal = new ProjectGoal();
        
        // 解析查询参数
        if (query.containsKey("projectId")) {
            projectGoal.setProjectId(toLong(query.get("projectId")));
        }

        Map<String, Object> params = new HashMap<>();
        if (query.containsKey("keyword")) {
            params.put("keyword", query.get("keyword"));
        }

        List<ProjectGoal> list = projectGoalMapper.selectProjectGoalListWithParams(projectGoal, params);
        return list != null ? list : new ArrayList<>();
    }

    /**
     * 新增项目目标管理
     * 
     * @param projectGoal 项目目标管理
     * @return 项目目标ID
     */
    @Override
    @Transactional
    public Long insertProjectGoal(ProjectGoal projectGoal)
    {
        // 参数验证
        if (projectGoal.getProjectId() == null || projectGoal.getProjectId() <= 0) {
            throw new ServiceException("项目ID不能为空");
        }

        // 设置创建信息
        projectGoal.setCreateBy(SecurityUtils.getUsername());
        projectGoal.setCreateTime(DateUtils.getNowDate());
        projectGoal.setDelFlag("0");

        // 保存项目目标
        int result = projectGoalMapper.insertProjectGoal(projectGoal);
        if (result <= 0) {
            throw new ServiceException("创建项目目标失败");
        }

        // 批量保存附件
        if (projectGoal.getAttachments() != null && !projectGoal.getAttachments().isEmpty()) {
            projectGoal.getAttachments().forEach(attachment -> {
                attachment.setProjectId(projectGoal.getProjectId());
                attachment.setCreateBy(SecurityUtils.getUsername());
                attachment.setCreateTime(DateUtils.getNowDate());
                attachment.setDelFlag("0");
            });
            projectGoalAttachmentService.batchInsertProjectGoalAttachments(projectGoal.getAttachments());
        }

        log.info("用户 {} 创建了项目目标，项目ID: {}", SecurityUtils.getUsername(), projectGoal.getProjectId());
        return projectGoal.getId();
    }

    /**
     * 修改项目目标管理
     * 
     * @param projectGoal 项目目标管理
     * @return 影响行数
     */
    @Override
    @Transactional
    public void updateProjectGoal(ProjectGoal projectGoal)
    {
        // 参数验证
        if (projectGoal.getProjectId() == null) {
            throw new ServiceException("项目ID不能为空");
        }
        // 检查记录是否存在
        ProjectGoal existingGoal = projectGoalMapper.selectProjectGoalByProjectId(projectGoal.getProjectId());
        if (existingGoal == null) {
            //如果不存在 做新增
            insertProjectGoal(projectGoal);
        }else {
            // 设置更新信息
            projectGoal.setId(existingGoal.getId());
            projectGoal.setUpdateBy(SecurityUtils.getUsername());
            projectGoal.setUpdateTime(DateUtils.getNowDate());

            // 更新项目目标
            projectGoalMapper.updateProjectGoal(projectGoal);
            // 先删除后新增的批量处理策略
            projectGoalAttachmentService.replaceProjectGoalAttachments(
                    projectGoal.getProjectId(),
                    projectGoal.getAttachments()
            );
        }


    }

    /**
     * 批量删除项目目标管理
     * 
     * @param ids 需要删除的项目目标管理主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteProjectGoalByIds(Long[] ids)
    {
        if (ids == null || ids.length == 0) {
            throw new ServiceException("删除ID不能为空");
        }

        // 删除相关附件
        for (Long id : ids) {
            ProjectGoal projectGoal = projectGoalMapper.selectProjectGoalById(id);
            if (projectGoal != null) {
                projectGoalAttachmentService.deleteProjectGoalAttachmentsByProjectId(projectGoal.getProjectId());
            }
        }

        return projectGoalMapper.deleteProjectGoalByIds(ids);
    }

    /**
     * 删除项目目标管理信息
     * 
     * @param id 项目目标管理主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteProjectGoalById(Long id)
    {
        if (id == null || id <= 0) {
            throw new ServiceException("项目目标ID无效");
        }

        // 查询项目目标信息
        ProjectGoal projectGoal = projectGoalMapper.selectProjectGoalById(id);
        if (projectGoal == null) {
            throw new ServiceException("项目目标不存在");
        }

        // 删除相关附件
        projectGoalAttachmentService.deleteProjectGoalAttachmentsByProjectId(projectGoal.getProjectId());

        // 删除项目目标
        return projectGoalMapper.deleteProjectGoalById(id);
    }

    /**
     * 检查项目是否已存在目标记录
     * 
     * @param projectId 项目ID
     * @param excludeId 排除的记录ID（用于更新时排除自身）
     * @return 是否存在
     */
    @Override
    public boolean checkProjectGoalExists(Long projectId, Long excludeId)
    {
        if (projectId == null || projectId <= 0) {
            return false;
        }
        return projectGoalMapper.checkProjectGoalExists(projectId, excludeId) > 0;
    }

    /**
     * 验证项目ID的有效性
     * 
     * @param projectId 项目ID
     * @return 是否有效
     */
    @Override
    public boolean validateProjectId(Long projectId)
    {
        if (projectId == null || projectId <= 0) {
            return false;
        }
        Project project = projectMapper.selectProjectById(projectId);
        return project != null && !"2".equals(project.getDelFlag());
    }

    /**
     * 统计项目目标数量
     * 
     * @param query 查询条件
     * @return 数量
     */
    @Override
    public long countProjectGoals(Map<String, Object> query)
    {
        List<ProjectGoal> list = page(query);
        return list != null ? list.size() : 0;
    }
}
