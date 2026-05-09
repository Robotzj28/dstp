package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectMilestoneInfo;

import java.util.Map;

/**
 * 项目进度计划Service接口
 *
 * @author yxzz
 */
public interface IProjectMilestoneInfoService {

    /**
     * 获取项目进度计划信息
     *
     * @param applicationId 立项申请ID
     * @return 进度计划信息
     */
    ProjectMilestoneInfo getMilestoneInfoByApplicationId(Long applicationId);

    /**
     * 保存或更新项目进度计划信息
     *
     * @param milestoneInfo 进度计划信息
     * @return 结果
     */
    Map<String, Object> saveOrUpdateMilestoneInfo(ProjectMilestoneInfo milestoneInfo);
}