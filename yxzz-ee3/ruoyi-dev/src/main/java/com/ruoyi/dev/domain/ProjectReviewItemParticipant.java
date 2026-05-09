package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

/**
 * 项目评审项参与人对象
 *
 * @author yxzz
 */
public class ProjectReviewItemParticipant {

    /** 主键ID */
    private Long id;
    
    /** 评审项ID */
    private Long reviewItemId;
    
    /** 用户ID */
    private String userId;
    
    /** 用户名称 */
    private String userName;
    
    /** 岗位 */
    private String position;
    
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    
    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    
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
    
    public String getUserId() {
        return userId;
    }
    
    public void setUserId(String userId) {
        this.userId = userId;
    }
    
    public String getUserName() {
        return userName;
    }
    
    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    public String getPosition() {
        return position;
    }
    
    public void setPosition(String position) {
        this.position = position;
    }
    
    public Date getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    
    public Date getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}