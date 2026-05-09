package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IRequirementAnalysisService;
import com.ruoyi.dev.service.IAnalysisRequirementRelationService;
import com.ruoyi.dev.domain.RequirementAnalysis;
import com.ruoyi.dev.domain.AnalysisRequirementRelation;
import com.ruoyi.dev.domain.dto.AiAnalyzeRequest;
import com.ruoyi.dev.domain.dto.ReviewRequest;
import com.ruoyi.dev.mapper.RequirementAnalysisMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static com.ruoyi.dev.service.impl.BaseServiceUtils.*;

/**
 * 需求分析Service业务层处理
 *
 * 提供需求分析的分页、创建、详情、更新、删除、AI 分析与评审等能力。
 */
@Service
public class RequirementAnalysisServiceImpl implements IRequirementAnalysisService {

    @Autowired
    private RequirementAnalysisMapper analysisMapper;

    @Autowired
    private IAnalysisRequirementRelationService analysisRequirementRelationService;

    /**
     * 分页查询需求分析
     *
     * @param query 查询参数，需包含 projectId，可选 status、keyword等
     * @return 需求分析列表（分页由Controller层startPage()处理）
     */
    @Override
    public List<RequirementAnalysis> page(Map<String, Object> query) {
        Long projectId = toLong(query == null ? null : query.get("projectId"));
        if (projectId == null) throw new IllegalArgumentException("projectId is required");

        RequirementAnalysis filter = new RequirementAnalysis();
        filter.setProjectId(projectId);
        Map<String, Object> params = buildStandardParams(query, projectId);
        params.put("status", strOrNull(query.get("status")));
        params.put("keyword", strOrNull(query.get("keyword")));

        List<RequirementAnalysis> analysisList = analysisMapper.selectRequirementAnalysisListWithParams(filter, params);
        
        // 为每个分析查询关联的需求数量
        for (RequirementAnalysis analysis : analysisList) {
            List<AnalysisRequirementRelation> relations = analysisRequirementRelationService.selectByAnalysisId(analysis.getId());
            // 可以在RequirementAnalysis实体中添加一个transient字段来存储关联需求列表
            // 这里暂时先不修改实体类，只在detail方法中返回完整信息
            analysis.setRelatedRequirements(relations);
        }
        
        return analysisList;
    }

    /**
     * 创建需求分析
     *
     * @param analysis 需求分析实体，需包含 projectId、title
     * @return 生成的主键ID
     */
    @Override
    public Long create(RequirementAnalysis analysis) {
        if (analysis == null || analysis.getProjectId() == null) {
            throw new IllegalArgumentException("projectId is required");
        }
        if (isBlank(analysis.getTitle())) {
            throw new IllegalArgumentException("title is required");
        }
        analysis.setDelFlag("0");
        analysisMapper.insertRequirementAnalysis(analysis);
        return analysis.getId();
    }

    /**
     * 获取需求分析详情
     *
     * @param analysisId 需求分析ID
     * @return 需求分析详情
     */
    @Override
    public RequirementAnalysis detail(Long analysisId) {
        if (analysisId == null) throw new IllegalArgumentException("analysisId is required");
        RequirementAnalysis analysis = analysisMapper.selectRequirementAnalysisById(analysisId);
        
        // 查询关联的需求列表
        if (analysis != null) {
            List<AnalysisRequirementRelation> relations = analysisRequirementRelationService.selectByAnalysisId(analysisId);
            // 将关联需求信息设置到analysis对象中
            analysis.setRelatedRequirements(relations);
        }
        
        return analysis;
    }

    /**
     * 更新需求分析
     *
     * @param analysis 需求分析实体，需包含 id
     * @return 影响行数
     */
    @Override
    public int update(RequirementAnalysis analysis) {
        if (analysis == null || analysis.getId() == null) {
            throw new IllegalArgumentException("id is required");
        }
        return analysisMapper.updateRequirementAnalysis(analysis);
    }

    /**
     * 删除需求分析
     *
     * @param analysisId 需求分析ID
     * @return 影响行数
     */
    @Override
    public int remove(Long analysisId) {
        if (analysisId == null) throw new IllegalArgumentException("analysisId is required");
        
        // 删除关联关系
        analysisRequirementRelationService.deleteByAnalysisId(analysisId);
        
        return analysisMapper.deleteRequirementAnalysisById(analysisId);
    }

    /**
     * AI 分析需求
     *
     * @param request 请求参数
     * @return 分析结果
     */
    @Override
    public Map<String, Object> aiAnalyze(AiAnalyzeRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("request body is required");
        }
        Map<String, Object> map = new HashMap<>();
        map.put("result", "AI analysis content");
        map.put("version", "v1");
        return map;
    }

    /**
     * 评审需求分析
     *
     * @param analysisId 需求分析ID
     * @param reviewInfo 评审信息（reviewResult、reviewComments）
     * @return 影响行数
     */
    @Override
    public int review(Long analysisId, ReviewRequest reviewInfo) {
        if (analysisId == null) throw new IllegalArgumentException("analysisId is required");
        if (reviewInfo == null) throw new IllegalArgumentException("review info is required");
        RequirementAnalysis patch = new RequirementAnalysis();
        patch.setId(analysisId);
        patch.setReviewResult(reviewInfo.getReviewStatus());
        patch.setReviewComments(reviewInfo.getReviewComment());
        patch.setReviewTime(new Date());
        return analysisMapper.updateRequirementAnalysis(patch);
    }

    private static boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
    private static Long toLong(Object v) { return v == null ? null : (v instanceof Number ? ((Number) v).longValue() : parseLong(String.valueOf(v))); }
    private static Long parseLong(String s) { try { return Long.parseLong(s); } catch (Exception e) { return null; } }
    private static int toInt(Object v) { try { return v instanceof Number ? ((Number) v).intValue() : Integer.parseInt(String.valueOf(v)); } catch (Exception e) { return 0; } }
    private static String strOrNull(Object v) { return v == null ? null : String.valueOf(v); }
} 