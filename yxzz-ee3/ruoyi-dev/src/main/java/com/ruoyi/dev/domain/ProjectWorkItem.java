package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 项目工作项对象 project_work_item
 *
 * @author yxzz
 */
public class ProjectWorkItem implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 立项申请ID */
    private Long applicationId;

    /** 序号 */
    @Excel(name = "序号")
    private Integer itemNo;
    
    /** 显示序号（用于导出Excel时按类别分组显示） */
    private Integer displaySequence;

    /** 类别 */
    @Excel(name = "类别")
    private String category;

    /** 模块 */
    @Excel(name = "模块", needMerge = false)
    private String module;

    /** 功能类别 */
    @Excel(name = "功能类别")
    private String functionCategory;

    /** 功能描述 */
    @Excel(name = "功能描述")
    private String functionDescription;

    /** 工作量(人天) */
    @Excel(name = "工作量", suffix = "人天")
    private Integer workload;

    /** 人员 */
    @Excel(name = "人员")
    private String assignedTo;

    /** 人员ID */
    private String assignedUserId;

    /** 部门ID */
    private String departmentId;

    /** 部门名称 */
    @Excel(name = "部门")
    private String departmentName;

    /** 岗位ID */
    private String positionId;

    /** 岗位名称 */
    @Excel(name = "岗位")
    private String positionName;

    /** 预计开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "预计开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date estimatedStartDate;

    /** 预计结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "预计结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date estimatedEndDate;

    /** 实际开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "实际开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date actualStartDate;

    /** 实际结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "实际结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date actualEndDate;

    /** 备注 */
    @Excel(name = "备注")
    private String note;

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
    
    /** 请求参数 */
    private Map<String, Object> params;
    
    // getter和setter方法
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
    
    public Integer getItemNo() {
        return itemNo;
    }
    
    public void setItemNo(Integer itemNo) {
        this.itemNo = itemNo;
    }
    
    public Integer getDisplaySequence() {
        return displaySequence;
    }
    
    public void setDisplaySequence(Integer displaySequence) {
        this.displaySequence = displaySequence;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public String getModule() {
        return module;
    }
    
    public void setModule(String module) {
        this.module = module;
    }
    
    public String getFunctionCategory() {
        return functionCategory;
    }
    
    public void setFunctionCategory(String functionCategory) {
        this.functionCategory = functionCategory;
    }
    
    public String getFunctionDescription() {
        return functionDescription;
    }
    
    public void setFunctionDescription(String functionDescription) {
        this.functionDescription = functionDescription;
    }
    
    public Integer getWorkload() {
        return workload;
    }
    
    public void setWorkload(Integer workload) {
        this.workload = workload;
    }
    
    public String getAssignedTo() {
        return assignedTo;
    }
    
    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }
    
    public String getAssignedUserId() {
        return assignedUserId;
    }
    
    public void setAssignedUserId(String assignedUserId) {
        this.assignedUserId = assignedUserId;
    }
    
    public String getDepartmentId() {
        return departmentId;
    }
    
    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }
    
    public String getDepartmentName() {
        return departmentName;
    }
    
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
    
    public String getPositionId() {
        return positionId;
    }
    
    public void setPositionId(String positionId) {
        this.positionId = positionId;
    }
    
    public String getPositionName() {
        return positionName;
    }
    
    public void setPositionName(String positionName) {
        this.positionName = positionName;
    }
    
    public Date getEstimatedStartDate() {
        return estimatedStartDate;
    }
    
    public void setEstimatedStartDate(Date estimatedStartDate) {
        this.estimatedStartDate = estimatedStartDate;
    }
    
    public Date getEstimatedEndDate() {
        return estimatedEndDate;
    }
    
    public void setEstimatedEndDate(Date estimatedEndDate) {
        this.estimatedEndDate = estimatedEndDate;
    }
    
    public Date getActualStartDate() {
        return actualStartDate;
    }
    
    public void setActualStartDate(Date actualStartDate) {
        this.actualStartDate = actualStartDate;
    }
    
    public Date getActualEndDate() {
        return actualEndDate;
    }
    
    public void setActualEndDate(Date actualEndDate) {
        this.actualEndDate = actualEndDate;
    }
    
    public String getNote() {
        return note;
    }
    
    public void setNote(String note) {
        this.note = note;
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
    
    public Map<String, Object> getParams() {
        if (params == null) {
            params = new HashMap<>();
        }
        return params;
    }
    
    public void setParams(Map<String, Object> params) {
        this.params = params;
    }
}