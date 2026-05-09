package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.RequirementAnalysis;
import com.ruoyi.dev.domain.dto.AiAnalyzeRequest;
import com.ruoyi.dev.domain.dto.ReviewRequest;
import java.util.List;
import java.util.Map;

/**
 * 需求分析Service接口
 * 提供需求分析的分页查询、CRUD、AI分析与评审能力。
 */
public interface IRequirementAnalysisService {
    /**
     * 分页查询需求分析
     * @param query 查询条件（项目、状态、关键词、分页参数等）
     * @return 分页结果（total/list等）
     */
    List<RequirementAnalysis> page(Map<String, Object> query);

    /**
     * 新建需求分析
     * @param analysis 分析实体
     * @return 分析ID
     */
    Long create(RequirementAnalysis analysis);

    /**
     * 查询分析详情
     * @param analysisId 分析ID
     * @return 详情
     */
    RequirementAnalysis detail(Long analysisId);

    /**
     * 更新需求分析
     * @param analysis 分析实体
     * @return 影响行数
     */
    int update(RequirementAnalysis analysis);

    /**
     * 删除需求分析
     * @param analysisId 分析ID
     * @return 影响行数
     */
    int remove(Long analysisId);

    /**
     * AI分析
     * @param request 分析请求参数
     * @return 分析结论/建议
     */
    Map<String, Object> aiAnalyze(AiAnalyzeRequest request);

    /**
     * 评审需求分析
     * @param analysisId 分析ID
     * @param reviewInfo 评审信息（结论/意见/时间等）
     * @return 影响行数
     */
    int review(Long analysisId, ReviewRequest reviewInfo);
} 