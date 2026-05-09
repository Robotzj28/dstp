package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 项目实施计划对象 project_milestone
 *
 * @author yxzz
 */
@Data
public class ProjectMilestone implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;
    
    /** 进度计划ID */
    private Long milestoneInfoId;
    
    /** 阶段名称 */
    private String name;
    
    /** 交付物 */
    private String deliverable;
    
    /** 计划完成日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date planDate;
    
    /** 工期(天) */
    private Integer duration;
    
    /** 进度占比(%) */
    private Integer percentage;
    
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    
    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    
    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
    
    // 显式添加getter和setter方法以解决lombok可能的问题
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getMilestoneInfoId() {
        return milestoneInfoId;
    }
    
    public void setMilestoneInfoId(Long milestoneInfoId) {
        this.milestoneInfoId = milestoneInfoId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDeliverable() {
        return deliverable;
    }
    
    public void setDeliverable(String deliverable) {
        this.deliverable = deliverable;
    }
    
    public Date getPlanDate() {
        return planDate;
    }
    
    public void setPlanDate(Date planDate) {
        this.planDate = planDate;
    }
    
    public Integer getDuration() {
        return duration;
    }
    
    public void setDuration(Integer duration) {
        this.duration = duration;
    }
    
    public Integer getPercentage() {
        return percentage;
    }
    
    public void setPercentage(Integer percentage) {
        this.percentage = percentage;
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
    
    public String getDelFlag() {
        return delFlag;
    }
    
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
}