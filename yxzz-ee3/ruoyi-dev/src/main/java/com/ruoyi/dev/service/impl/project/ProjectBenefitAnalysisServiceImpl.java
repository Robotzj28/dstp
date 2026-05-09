package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.ProjectBenefitAnalysis;
import com.ruoyi.dev.mapper.ProjectBenefitAnalysisMapper;
import com.ruoyi.dev.service.project.IProjectBenefitAnalysisService;
import com.ruoyi.dev.service.project.IProjectPricingPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 项目收益成本分析Service业务层处理
 *
 * @author yxzz
 */
@Service
public class ProjectBenefitAnalysisServiceImpl implements IProjectBenefitAnalysisService {

    @Autowired
    private ProjectBenefitAnalysisMapper benefitAnalysisMapper;
    
    @Autowired
    private IProjectPricingPlanService projectPricingPlanService;

    /**
     * 根据立项申请ID查询收益成本分析
     *
     * @param applicationId 立项申请ID
     * @return 收益成本分析信息
     */
    @Override
    public ProjectBenefitAnalysis getById(Long id) {
        return benefitAnalysisMapper.selectById(id);
    }
    
    @Override
    public ProjectBenefitAnalysis getBenefitAnalysisByApplicationId(Long applicationId) {
        return benefitAnalysisMapper.selectBenefitAnalysisByApplicationId(applicationId);
    }

    /**
     * 新增收益成本分析
     *
     * @param benefitAnalysis 收益成本分析信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean insertBenefitAnalysis(ProjectBenefitAnalysis benefitAnalysis) {
        // 设置创建者信息
        benefitAnalysis.setCreateBy(SecurityUtils.getUsername());
        benefitAnalysis.setCreateUserId(SecurityUtils.getUserId().toString());
        benefitAnalysis.setCreateTime(DateUtils.getNowDate());
        
        boolean result = benefitAnalysisMapper.insert(benefitAnalysis) > 0;
        
        if (result) {
            // 初始化项目报价计划
            projectPricingPlanService.initializePricingPlans(benefitAnalysis.getApplicationId(), benefitAnalysis.getId());
        }
        
        return result;
    }

    /**
     * 修改收益成本分析
     *
     * @param benefitAnalysis 收益成本分析信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateBenefitAnalysis(ProjectBenefitAnalysis benefitAnalysis) {
        // 设置更新者信息
        benefitAnalysis.setUpdateBy(SecurityUtils.getUsername());
        benefitAnalysis.setUpdateUserId(SecurityUtils.getUserId().toString());
        benefitAnalysis.setUpdateTime(DateUtils.getNowDate());
        
        boolean result = benefitAnalysisMapper.updateById(benefitAnalysis) > 0;
        
        if (result) {
            // 重新初始化项目报价计划
            projectPricingPlanService.initializePricingPlans(benefitAnalysis.getApplicationId(), benefitAnalysis.getId());
        }
        
        return result;
    }

    /**
     * 删除收益成本分析
     *
     * @param id 收益成本分析ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteBenefitAnalysis(Long id) {
        ProjectBenefitAnalysis benefitAnalysis = benefitAnalysisMapper.selectById(id);
        if (benefitAnalysis != null) {
            // 删除相关的项目报价计划
            projectPricingPlanService.deletePricingPlansByBenefitAnalysisId(id);
        }

        return benefitAnalysisMapper.deleteById(id) > 0;
    }

    /**
     * 根据立项申请ID删除收益成本分析
     *
     * @param applicationId 立项申请ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteBenefitAnalysisByApplicationId(Long applicationId) {
        // 删除相关的项目报价计划
        projectPricingPlanService.deletePricingPlansByApplicationId(applicationId);

        return benefitAnalysisMapper.deleteByApplicationId(applicationId) > 0;
    }
}