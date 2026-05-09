package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectPricingPlan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 项目报价计划Mapper接口
 *
 * @author yxzz
 */
@Mapper
@Repository
public interface ProjectPricingPlanMapper {

    /**
     * 根据立项申请ID查询报价计划列表
     *
     * @param applicationId 立项申请ID
     * @return 报价计划列表
     */
    List<ProjectPricingPlan> selectPricingPlansByApplicationId(@Param("applicationId") Long applicationId);
    
    /**
     * 根据收益成本分析ID查询报价计划列表
     *
     * @param benefitAnalysisId 收益成本分析ID
     * @return 报价计划列表
     */
    List<ProjectPricingPlan> selectPricingPlansByBenefitAnalysisId(@Param("benefitAnalysisId") Long benefitAnalysisId);
    
    /**
     * 根据立项申请ID删除报价计划
     *
     * @param applicationId 立项申请ID
     * @return 结果
     */
    int deletePricingPlansByApplicationId(@Param("applicationId") Long applicationId);
    
    /**
     * 根据收益成本分析ID删除报价计划
     *
     * @param benefitAnalysisId 收益成本分析ID
     * @return 结果
     */
    int deletePricingPlansByBenefitAnalysisId(@Param("benefitAnalysisId") Long benefitAnalysisId);

    /**
     * 根据ID查询项目报价计划
     *
     * @param id 项目报价计划ID
     * @return 项目报价计划信息
     */
    ProjectPricingPlan selectById(Long id);

    /**
     * 查询项目报价计划列表
     *
     * @param projectPricingPlan 项目报价计划信息
     * @return 项目报价计划集合
     */
    List<ProjectPricingPlan> selectList(ProjectPricingPlan projectPricingPlan);

    /**
     * 新增项目报价计划
     *
     * @param projectPricingPlan 项目报价计划信息
     * @return 结果
     */
    int insert(ProjectPricingPlan projectPricingPlan);

    /**
     * 修改项目报价计划
     *
     * @param projectPricingPlan 项目报价计划信息
     * @return 结果
     */
    int updateById(ProjectPricingPlan projectPricingPlan);

    /**
     * 删除项目报价计划
     *
     * @param id 项目报价计划ID
     * @return 结果
     */
    int deleteById(Long id);

    /**
     * 批量插入报价计划
     *
     * @param pricingPlans 报价计划列表
     * @return 结果
     */
    int batchInsertPricingPlans(@Param("list") List<ProjectPricingPlan> pricingPlans);
}