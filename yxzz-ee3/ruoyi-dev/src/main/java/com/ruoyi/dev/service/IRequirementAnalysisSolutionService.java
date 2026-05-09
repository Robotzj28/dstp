package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.RequirementAnalysisSolution;
import java.util.List;
import java.util.Map;

/**
 * 需求分析解决方案Service接口
 * 提供解决方案的查询、CRUD等能力。
 */
public interface IRequirementAnalysisSolutionService {
    /**
     * 查询解决方案列表
     * @param query 查询条件（分析ID、类型、关键词等）
     * @return 解决方案列表
     */
    List<RequirementAnalysisSolution> list(Map<String, Object> query);

    /**
     * 新建解决方案
     * @param solution 解决方案实体
     * @return 解决方案ID
     */
    Long create(RequirementAnalysisSolution solution);

    /**
     * 查询解决方案详情
     * @param solutionId 解决方案ID
     * @return 详情
     */
    RequirementAnalysisSolution detail(Long solutionId);

    /**
     * 更新解决方案
     * @param solution 解决方案实体
     * @return 影响行数
     */
    int update(RequirementAnalysisSolution solution);

    /**
     * 删除解决方案
     * @param solutionId 解决方案ID
     * @return 影响行数
     */
    int remove(Long solutionId);

    /**
     * 批量创建解决方案
     * @param analysisId 分析ID
     * @param solutions 解决方案列表
     * @return 创建的解决方案ID列表
     */
    List<Long> batchCreate(Long analysisId, List<RequirementAnalysisSolution> solutions);
}
