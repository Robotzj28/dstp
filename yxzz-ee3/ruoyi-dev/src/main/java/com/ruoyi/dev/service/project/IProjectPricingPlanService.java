package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectPricingPlan;

import java.util.List;

/**
 * 项目报价计划Service接口
 *
 * @author yxzz
 */
public interface IProjectPricingPlanService {

    /**
     * 根据立项申请ID查询报价计划列表
     *
     * @param applicationId 立项申请ID
     * @return 报价计划列表
     */
    List<ProjectPricingPlan> getPricingPlansByApplicationId(Long applicationId);



    /**
     * 新增报价计划
     *
     * @param pricingPlan 报价计划信息
     * @return 结果
     */
    boolean insertPricingPlan(ProjectPricingPlan pricingPlan);

    /**
     * 批量新增报价计划
     *
     * @param pricingPlans 报价计划列表
     * @return 结果
     */
    boolean batchInsertPricingPlans(List<ProjectPricingPlan> pricingPlans);

    /**
     * 修改报价计划
     *
     * @param pricingPlan 报价计划信息
     * @return 结果
     */
    boolean updatePricingPlan(ProjectPricingPlan pricingPlan);

    /**
     * 删除报价计划
     *
     * @param id 报价计划ID
     * @return 结果
     */
    boolean deletePricingPlan(Long id);

    /**
     * 根据立项申请ID删除报价计划
     *
     * @param applicationId 立项申请ID
     * @return 结果
     */
    boolean deletePricingPlansByApplicationId(Long applicationId);

    /**
     * 根据收益成本分析ID删除报价计划
     *
     * @param benefitAnalysisId 收益成本分析ID
     * @return 结果
     */
    boolean deletePricingPlansByBenefitAnalysisId(Long benefitAnalysisId);

    /**
     * 初始化项目报价计划
     * 
     * @param applicationId 立项申请ID
     * @param benefitAnalysisId 收益成本分析ID
     * @return 结果
     */
    boolean initializePricingPlans(Long applicationId, Long benefitAnalysisId);

    /**
     * 批量修改报价计划
     *
     * @param pricingPlans 报价计划列表
     * @return 结果
     */
    boolean batchUpdatePricingPlan(List<ProjectPricingPlan> pricingPlans);
}