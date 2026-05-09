package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.ProjectMilestone;
import com.ruoyi.dev.domain.ProjectMilestoneInfo;
import com.ruoyi.dev.mapper.ProjectMilestoneInfoMapper;
import com.ruoyi.dev.mapper.ProjectMilestoneMapper;
import com.ruoyi.dev.service.project.IProjectMilestoneInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 项目进度计划Service业务层处理
 *
 * @author yxzz
 */
@Service
public class ProjectMilestoneInfoServiceImpl implements IProjectMilestoneInfoService {

    @Autowired
    private ProjectMilestoneInfoMapper projectMilestoneInfoMapper;

    @Autowired
    private ProjectMilestoneMapper projectMilestoneMapper;

    /**
     * 获取项目进度计划信息
     *
     * @param applicationId 立项申请ID
     * @return 进度计划信息
     */
    @Override
    public ProjectMilestoneInfo getMilestoneInfoByApplicationId(Long applicationId) {
        // 查询进度计划基本信息
        ProjectMilestoneInfo milestoneInfo = projectMilestoneInfoMapper.selectByApplicationId(applicationId);
        
        if (milestoneInfo != null) {
            // 查询里程碑信息
            List<ProjectMilestone> milestones = projectMilestoneMapper.selectByMilestoneInfoId(milestoneInfo.getId());
            milestoneInfo.setMilestones(milestones);
        }
        
        return milestoneInfo;
    }

    /**
     * 保存或更新项目进度计划信息
     *
     * @param milestoneInfo 进度计划信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> saveOrUpdateMilestoneInfo(ProjectMilestoneInfo milestoneInfo) {
        Map<String, Object> result = new HashMap<>();
        
        // 查询是否已存在
        ProjectMilestoneInfo existingInfo = getMilestoneInfoByApplicationId(milestoneInfo.getApplicationId());
        
        if (existingInfo != null) {
            // 更新进度计划基本信息
            existingInfo.setProjectStartDate(milestoneInfo.getProjectStartDate());
            existingInfo.setProjectEndDate(milestoneInfo.getProjectEndDate());
            existingInfo.setTotalDuration(milestoneInfo.getTotalDuration());
            existingInfo.setScheduleNotes(milestoneInfo.getScheduleNotes());
            existingInfo.setUpdateBy(SecurityUtils.getUsername());
            existingInfo.setUpdateUserId(SecurityUtils.getUserId().toString());
            existingInfo.setUpdateTime(DateUtils.getNowDate());
            
            projectMilestoneInfoMapper.updateById(existingInfo);
            
            // 删除原有里程碑
            projectMilestoneMapper.deleteByMilestoneInfoId(existingInfo.getId());
            
            // 保存新的里程碑
            if (milestoneInfo.getMilestones() != null && !milestoneInfo.getMilestones().isEmpty()) {
                for (ProjectMilestone milestone : milestoneInfo.getMilestones()) {
                    milestone.setMilestoneInfoId(existingInfo.getId());
                    milestone.setCreateTime(DateUtils.getNowDate());
                    milestone.setUpdateTime(DateUtils.getNowDate());
                    milestone.setDelFlag("0");
                    projectMilestoneMapper.insert(milestone);
                }
            }
            
            result.put("id", existingInfo.getId());
            result.put("applicationId", existingInfo.getApplicationId());
        } else {
            // 新增进度计划基本信息
            milestoneInfo.setCreateBy(SecurityUtils.getUsername());
            milestoneInfo.setCreateUserId(SecurityUtils.getUserId().toString());
            milestoneInfo.setCreateTime(DateUtils.getNowDate());
            milestoneInfo.setUpdateBy(SecurityUtils.getUsername());
            milestoneInfo.setUpdateUserId(SecurityUtils.getUserId().toString());
            milestoneInfo.setUpdateTime(DateUtils.getNowDate());
            milestoneInfo.setDelFlag("0");
            
            projectMilestoneInfoMapper.insert(milestoneInfo);
            
            // 保存里程碑
            if (milestoneInfo.getMilestones() != null && !milestoneInfo.getMilestones().isEmpty()) {
                for (ProjectMilestone milestone : milestoneInfo.getMilestones()) {
                    milestone.setMilestoneInfoId(milestoneInfo.getId());
                    milestone.setCreateTime(DateUtils.getNowDate());
                    milestone.setUpdateTime(DateUtils.getNowDate());
                    milestone.setDelFlag("0");
                    projectMilestoneMapper.insert(milestone);
                }
            }
            
            result.put("id", milestoneInfo.getId());
            result.put("applicationId", milestoneInfo.getApplicationId());
        }
        
        return result;
    }
}