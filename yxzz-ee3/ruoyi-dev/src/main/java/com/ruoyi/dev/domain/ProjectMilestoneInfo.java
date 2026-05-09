package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 项目进度计划对象 project_milestone_info
 *
 * @author yxzz
 */
@Data
public class ProjectMilestoneInfo implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;
    
    /** 立项申请ID */
    private Long applicationId;
    
    /** 项目开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date projectStartDate;
    
    /** 预计结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date projectEndDate;
    
    /** 项目总周期 */
    private String totalDuration;
    
    /** 进度要求备注 */
    private String scheduleNotes;
    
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
    
    /** 备注 */
    private String remark;
    
    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
    
    /** 里程碑列表 */
    private List<ProjectMilestone> milestones;
    
    // 显式添加getter和setter方法以解决lombok可能的问题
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
    
    public Date getProjectStartDate() {
        return projectStartDate;
    }
    
    public void setProjectStartDate(Date projectStartDate) {
        this.projectStartDate = projectStartDate;
    }
    
    public Date getProjectEndDate() {
        return projectEndDate;
    }
    
    public void setProjectEndDate(Date projectEndDate) {
        this.projectEndDate = projectEndDate;
    }
    
    public String getTotalDuration() {
        return totalDuration;
    }
    
    public void setTotalDuration(String totalDuration) {
        this.totalDuration = totalDuration;
    }
    
    public String getScheduleNotes() {
        return scheduleNotes;
    }
    
    public void setScheduleNotes(String scheduleNotes) {
        this.scheduleNotes = scheduleNotes;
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
    
    public String getRemark() {
        return remark;
    }
    
    public void setRemark(String remark) {
        this.remark = remark;
    }
    
    public String getDelFlag() {
        return delFlag;
    }
    
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
    
    public List<ProjectMilestone> getMilestones() {
        return milestones;
    }
    
    public void setMilestones(List<ProjectMilestone> milestones) {
        this.milestones = milestones;
    }
}