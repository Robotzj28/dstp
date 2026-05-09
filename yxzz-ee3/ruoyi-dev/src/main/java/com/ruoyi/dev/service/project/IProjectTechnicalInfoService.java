package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectTechnicalInfo;

import java.util.Map;

/**
 * 项目技术要求Service接口
 *
 * @author yxzz
 */
public interface IProjectTechnicalInfoService {

    /**
     * 获取项目技术要求信息
     *
     * @param applicationId 立项申请ID
     * @return 技术要求信息
     */
    ProjectTechnicalInfo getTechnicalInfoByApplicationId(Long applicationId);

    /**
     * 保存或更新项目技术要求信息
     *
     * @param technicalInfo 技术要求信息
     * @return 结果
     */
    Map<String, Object> saveOrUpdateTechnicalInfo(ProjectTechnicalInfo technicalInfo);
}