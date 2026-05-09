package com.ruoyi.dev.domain.dto;

import com.ruoyi.dev.domain.RequirementAnalysisSolution;
import java.util.List;

/**
 * 批量创建解决方案请求DTO
 */
public class BatchCreateSolutionsRequest {
    
    /**
     * 分析ID
     */
    private Long analysisId;
    
    /**
     * 解决方案列表
     */
    private List<RequirementAnalysisSolution> solutions;
    
    public BatchCreateSolutionsRequest() {}
    
    public Long getAnalysisId() {
        return analysisId;
    }
    
    public void setAnalysisId(Long analysisId) {
        this.analysisId = analysisId;
    }
    
    public List<RequirementAnalysisSolution> getSolutions() {
        return solutions;
    }
    
    public void setSolutions(List<RequirementAnalysisSolution> solutions) {
        this.solutions = solutions;
    }
}
