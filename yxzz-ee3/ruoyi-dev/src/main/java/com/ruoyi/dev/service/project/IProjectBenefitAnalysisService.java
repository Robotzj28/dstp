package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectBenefitAnalysis;

/**
 * 项目收益成本分析Service接口
 *
 * @author yxzz
 */
public interface IProjectBenefitAnalysisService {

    /**
     * 根据ID查询收益成本分析
     *
     * @param id 收益成本分析ID
     * @return 收益成本分析信息
     */
    ProjectBenefitAnalysis getById(Long id);

    /**
     * 根据立项申请ID查询收益成本分析
     *
     * @param applicationId 立项申请ID
     * @return 收益成本分析信息
     */
    ProjectBenefitAnalysis getBenefitAnalysisByApplicationId(Long applicationId);

    /**
     * 新增收益成本分析
     *
     * @param benefitAnalysis 收益成本分析信息
     * @return 结果
     */
    boolean insertBenefitAnalysis(ProjectBenefitAnalysis benefitAnalysis);

    /**
     * 修改收益成本分析
     *
     * @param benefitAnalysis 收益成本分析信息
     * @return 结果
     */
    boolean updateBenefitAnalysis(ProjectBenefitAnalysis benefitAnalysis);

    /**
     * 删除收益成本分析
     *
     * @param id 收益成本分析ID
     * @return 结果
     */
    boolean deleteBenefitAnalysis(Long id);

    /**
     * 根据立项申请ID删除收益成本分析
     *
     * @param applicationId 立项申请ID
     * @return 结果
     */
    boolean deleteBenefitAnalysisByApplicationId(Long applicationId);
}