package com.ruoyi.dev.domain.dto;

/**
 * 评审请求DTO
 */
public class ReviewRequest {
    
    /**
     * 分析ID
     */
    private Long analysisId;
    
    /**
     * 评审状态
     */
    private String reviewStatus;
    
    /**
     * 评审意见
     */
    private String reviewComment;
    
    /**
     * 评审人ID
     */
    private Long reviewerId;
    
    public ReviewRequest() {}
    
    public Long getAnalysisId() {
        return analysisId;
    }
    
    public void setAnalysisId(Long analysisId) {
        this.analysisId = analysisId;
    }
    
    public String getReviewStatus() {
        return reviewStatus;
    }
    
    public void setReviewStatus(String reviewStatus) {
        this.reviewStatus = reviewStatus;
    }
    
    public String getReviewComment() {
        return reviewComment;
    }
    
    public void setReviewComment(String reviewComment) {
        this.reviewComment = reviewComment;
    }
    
    public Long getReviewerId() {
        return reviewerId;
    }
    
    public void setReviewerId(Long reviewerId) {
        this.reviewerId = reviewerId;
    }
}
