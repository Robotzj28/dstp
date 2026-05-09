package com.ruoyi.dev.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Date;
import java.util.List;

/**
 * 评审项DTO对象
 *
 * @author yxzz
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReviewItemDTO {

    /** 评审项ID */
    private Long id;
    
    /** 评审项ID（兼容字段） */
    private Long reviewItemId;
    
    /** 立项申请ID */
    private Long applicationId;
    
    /** 评审类型ID */
    private Long reviewTypeId;
    
    /** 评审状态(PASSED/REJECTED/PENDING) */
    private String status;
    
    /** 评审方式(ONLINE/OFFLINE) */
    private String reviewMethod;
    
    /** 评审时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;
    
    /** 评审意见 */
    private String reviewComments;
    
    /** 参与人列表 */
    private List<Participant> participants;

    // getter和setter方法
    public Long getId() {
        // 优先返回id，如果id为null则返回reviewItemId
        return id != null ? id : reviewItemId;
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
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getReviewMethod() {
        return reviewMethod;
    }
    
    public void setReviewMethod(String reviewMethod) {
        this.reviewMethod = reviewMethod;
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
    
    public List<Participant> getParticipants() {
        return participants;
    }
    
    public void setParticipants(List<Participant> participants) {
        this.participants = participants;
    }

    /**
     * 参与人信息
     */
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Participant {
        private String userId;
        private String name;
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