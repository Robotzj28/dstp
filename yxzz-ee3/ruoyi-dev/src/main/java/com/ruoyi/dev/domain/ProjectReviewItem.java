package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 项目评审项对象
 *
 * @author yxzz
 */
@Data
public class ProjectReviewItem {

    /** 评审项ID */
    private Long id;
    
    /** 立项申请ID */
    private Long applicationId;
    
    /** 评审类型ID */
    private Long reviewTypeId;
    
    /** 评审类型名称 */
    private String reviewTypeName;
    
    /** 评审状态(PASSED/REJECTED/PENDING) */
    private String status;
    
    /** 评审方式(ONLINE/OFFLINE) */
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
    
    /** 创建者ID */
    private String createUserId;
    
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    
    /** 更新者 */
    private String updateBy;
    
    /** 更新者ID */
    private String updateUserId;
    
    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    
    /** 删除标志 */
    private String delFlag;
    
    /** 参与人列表 */
    private List<ProjectReviewItemParticipant> participants;
    
    // Getter and Setter methods
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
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
    
    public String getCreateUserId() {
        return createUserId;
    }
    
    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
    }
    
    public Date getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    
    public String getUpdateBy() {
        return updateBy;
    }
    
    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }
    
    public String getUpdateUserId() {
        return updateUserId;
    }
    
    public void setUpdateUserId(String updateUserId) {
        this.updateUserId = updateUserId;
    }
    
    public Date getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    
    public String getDelFlag() {
        return delFlag;
    }
    
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
    
    public List<ProjectReviewItemParticipant> getParticipants() {
        return participants;
    }
    
    public void setParticipants(List<ProjectReviewItemParticipant> participants) {
        this.participants = participants;
    }
}