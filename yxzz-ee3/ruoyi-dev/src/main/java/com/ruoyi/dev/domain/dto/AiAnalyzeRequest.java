package com.ruoyi.dev.domain.dto;

import java.util.List;

/**
 * AI分析请求DTO
 */
public class AiAnalyzeRequest {
    
    /**
     * 需求ID列表
     */
    private List<Long> requirementIds;
    
    /**
     * 分析标题
     */
    private String title;
    
    /**
     * 分析描述
     */
    private String description;
    
    /**
     * 分析类型
     */
    private String analysisType;
    
    public AiAnalyzeRequest() {}
    
    public List<Long> getRequirementIds() {
        return requirementIds;
    }
    
    public void setRequirementIds(List<Long> requirementIds) {
        this.requirementIds = requirementIds;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getAnalysisType() {
        return analysisType;
    }
    
    public void setAnalysisType(String analysisType) {
        this.analysisType = analysisType;
    }
}
