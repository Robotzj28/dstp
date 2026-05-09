package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.ProjectTechnicalInfo;
import com.ruoyi.dev.mapper.ProjectTechnicalInfoMapper;
import com.ruoyi.dev.service.project.IProjectTechnicalInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

/**
 * 项目技术要求Service业务层处理
 *
 * @author yxzz
 */
@Service
public class ProjectTechnicalInfoServiceImpl implements IProjectTechnicalInfoService {

    @Autowired
    private ProjectTechnicalInfoMapper projectTechnicalInfoMapper;

    /**
     * 获取项目技术要求信息
     *
     * @param applicationId 立项申请ID
     * @return 技术要求信息
     */
    @Override
    public ProjectTechnicalInfo getTechnicalInfoByApplicationId(Long applicationId) {
        return projectTechnicalInfoMapper.selectProjectTechnicalInfoByApplicationId(applicationId);
    }

    /**
     * 保存或更新项目技术要求信息
     *
     * @param technicalInfo 技术要求信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> saveOrUpdateTechnicalInfo(ProjectTechnicalInfo technicalInfo) {
        Map<String, Object> result = new HashMap<>();
        
        // 查询是否已存在
        ProjectTechnicalInfo existingInfo = getTechnicalInfoByApplicationId(technicalInfo.getApplicationId());
        
        if (existingInfo != null) {
            // 更新
            existingInfo.setRequirements(technicalInfo.getRequirements());
            existingInfo.setStandards(technicalInfo.getStandards());
            existingInfo.setAcceptanceCriteria(technicalInfo.getAcceptanceCriteria());
            existingInfo.setUpdateBy(SecurityUtils.getUsername());
            existingInfo.setUpdateUserId(SecurityUtils.getUserId().toString());
            existingInfo.setUpdateTime(DateUtils.getNowDate());
            
            projectTechnicalInfoMapper.updateProjectTechnicalInfo(existingInfo);
            result.put("id", existingInfo.getId());
            result.put("applicationId", existingInfo.getApplicationId());
        } else {
            // 新增
            technicalInfo.setCreateBy(SecurityUtils.getUsername());
            technicalInfo.setCreateUserId(SecurityUtils.getUserId().toString());
            technicalInfo.setCreateTime(DateUtils.getNowDate());
            technicalInfo.setUpdateBy(SecurityUtils.getUsername());
            technicalInfo.setUpdateUserId(SecurityUtils.getUserId().toString());
            technicalInfo.setUpdateTime(DateUtils.getNowDate());
            technicalInfo.setDelFlag("0");
            
            projectTechnicalInfoMapper.insertProjectTechnicalInfo(technicalInfo);
            result.put("id", technicalInfo.getId());
            result.put("applicationId", technicalInfo.getApplicationId());
        }
        
        return result;
    }
}