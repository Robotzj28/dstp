package com.ruoyi.dev.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 项目评审项历史记录视图对象
 *
 * @author yxzz
 */
public class ProjectReviewItemHistoryVO implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 历史记录ID */
    private Long id;
    
    /** 评审项ID */
    private Long reviewItemId;
    
    /** 立项申请ID */
    private Long applicationId;
    
    /** 评审类型ID */
    private Long reviewTypeId;
    
    /** 评审类型名称 */
    private String reviewTypeName;
    
    /** 评审状态 */
    private String status;
    
    /** 评审状态文本 */
    private String statusText;
    
    /** 评审方式 */
    private String reviewMethod;
    
    /** 评审轮次 */
    private Integer reviewRound;
    
    /** 评审时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;
    
    /** 评审意见 */
    private String reviewComments;
    
    /** 创建者 */
    private String createBy;
    
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    
    /** 参与人员列表 */
    private List<ReviewParticipant> participants;
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getReviewItemId() {
        return reviewItemId;
    }
    
    public void setReviewItemId(Long reviewItemId) {
        this.reviewItemId = reviewItemId;
    }
    
    public Long getApplicationId() {
        return applicationId;
    }
    
    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }
    
    public Long getReviewTypeId() {
        return reviewTypeId;
    }
    
    public void setReviewTypeId(Long reviewTypeId) {
        this.reviewTypeId = reviewTypeId;
    }
    
    public String getReviewTypeName() {
        return reviewTypeName;
    }
    
    public void setReviewTypeName(String reviewTypeName) {
        this.reviewTypeName = reviewTypeName;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getStatusText() {
        return statusText;
    }
    
    public void setStatusText(String statusText) {
        this.statusText = statusText;
    }
    
    public String getReviewMethod() {
        return reviewMethod;
    }
    
    public void setReviewMethod(String reviewMethod) {
        this.reviewMethod = reviewMethod;
    }
    
    public Integer getReviewRound() {
        return reviewRound;
    }
    
    public void setReviewRound(Integer reviewRound) {
        this.reviewRound = reviewRound;
    }
    
    public Date getReviewTime() {
        return reviewTime;
    }
    
    public void setReviewTime(Date reviewTime) {
        this.reviewTime = reviewTime;
    }
    
    public String getReviewComments() {
        return reviewComments;
    }
    
    public void setReviewComments(String reviewComments) {
        this.reviewComments = reviewComments;
    }
    
    public String getCreateBy() {
        return createBy;
    }
    
    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }
    
    public Date getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    
    public List<ReviewParticipant> getParticipants() {
        return participants;
    }
    
    public void setParticipants(List<ReviewParticipant> participants) {
        this.participants = participants;
    }
    
    /**
     * 评审参与人
     */
    public static class ReviewParticipant implements Serializable {
        
        private static final long serialVersionUID = 1L;
        
        /** 用户ID */
        private String userId;
        
        /** 姓名 */
        private String name;
        
        /** 岗位 */
        private String position;
        
        public String getUserId() {
            return userId;
        }
        
        public void setUserId(String userId) {
            this.userId = userId;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public String getPosition() {
            return position;
        }
        
        public void setPosition(String position) {
            this.position = position;
        }
    }
}