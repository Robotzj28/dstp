package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 立项申请历史记录对象 project_application_history
 *
 * @author yxzz
 */
public class ProjectApplicationHistory implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 原立项申请ID */
    private Long originalApplicationId;

    /** 评估批次号 */
    @Excel(name = "评估批次号")
    private String assessmentBatchNo;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String projectName;

    /** 项目类型(development/contract/research) */
    @Excel(name = "项目类型", readConverterExp = "development=开发类项目,contract=合同类项目,research=研究类项目")
    private String projectType;

    /** 项目负责人 */
    @Excel(name = "项目负责人")
    private String projectManager;

    /** 项目负责人ID */
    private String projectManagerId;

    /** 项目单位 */
    @Excel(name = "项目单位")
    private String projectUnit;

    /** 项目单位负责人及联系方式 */
    @Excel(name = "项目联系人")
    private String projectContact;

    /** 申请人 */
    @Excel(name = "申请人")
    private String applicant;

    /** 申请人ID */
    private String applicantId;

    /** 申请日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "申请日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date applicationDate;

    /** 项目预算(万元) */
    @Excel(name = "项目预算(万元)")
    private BigDecimal projectBudget;

    /** 申请状态 */
    @Excel(name = "申请状态")
    private String status;

    /** 评估状态 */
    @Excel(name = "评估状态")
    private String evaluationStatus;

    /** 评审状态 */
    @Excel(name = "评审状态")
    private String reviewStatus;

    /** 项目描述 */
    @Excel(name = "项目描述")
    private String description;

    /** 期望交付日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "期望交付日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date expectedDeliveryDate;

    /** 备注 */
    private String remark;

    /** 评估人 */
    @Excel(name = "评估人")
    private String assessmentUser;

    /** 评估人ID */
    private String assessmentUserId;

    /** 评估时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "评估时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date assessmentTime;

    /** 评估结论 */
    @Excel(name = "评估结论")
    private String assessmentConclusion;

    /** 创建者 */
    private String createBy;

    /** 创建者ID */
    private String createUserId;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 请求参数 */
    private Map<String, Object> params;
    
    // getter和setter方法
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getOriginalApplicationId() {
        return originalApplicationId;
    }
    
    public void setOriginalApplicationId(Long originalApplicationId) {
        this.originalApplicationId = originalApplicationId;
    }
    
    public String getAssessmentBatchNo() {
        return assessmentBatchNo;
    }
    
    public void setAssessmentBatchNo(String assessmentBatchNo) {
        this.assessmentBatchNo = assessmentBatchNo;
    }
    
    public String getProjectName() {
        return projectName;
    }
    
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
    
    public String getProjectType() {
        return projectType;
    }
    
    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }
    
    public String getProjectManager() {
        return projectManager;
    }
    
    public void setProjectManager(String projectManager) {
        this.projectManager = projectManager;
    }
    
    public String getProjectManagerId() {
        return projectManagerId;
    }
    
    public void setProjectManagerId(String projectManagerId) {
        this.projectManagerId = projectManagerId;
    }
    
    public String getProjectUnit() {
        return projectUnit;
    }
    
    public void setProjectUnit(String projectUnit) {
        this.projectUnit = projectUnit;
    }
    
    public String getProjectContact() {
        return projectContact;
    }
    
    public void setProjectContact(String projectContact) {
        this.projectContact = projectContact;
    }
    
    public String getApplicant() {
        return applicant;
    }
    
    public void setApplicant(String applicant) {
        this.applicant = applicant;
    }
    
    public String getApplicantId() {
        return applicantId;
    }
    
    public void setApplicantId(String applicantId) {
        this.applicantId = applicantId;
    }
    
    public Date getApplicationDate() {
        return applicationDate;
    }
    
    public void setApplicationDate(Date applicationDate) {
        this.applicationDate = applicationDate;
    }
    
    public BigDecimal getProjectBudget() {
        return projectBudget;
    }
    
    public void setProjectBudget(BigDecimal projectBudget) {
        this.projectBudget = projectBudget;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getEvaluationStatus() {
        return evaluationStatus;
    }
    
    public void setEvaluationStatus(String evaluationStatus) {
        this.evaluationStatus = evaluationStatus;
    }
    
    public String getReviewStatus() {
        return reviewStatus;
    }
    
    public void setReviewStatus(String reviewStatus) {
        this.reviewStatus = reviewStatus;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Date getExpectedDeliveryDate() {
        return expectedDeliveryDate;
    }
    
    public void setExpectedDeliveryDate(Date expectedDeliveryDate) {
        this.expectedDeliveryDate = expectedDeliveryDate;
    }
    
    public String getRemark() {
        return remark;
    }
    
    public void setRemark(String remark) {
        this.remark = remark;
    }
    
    public String getAssessmentUser() {
        return assessmentUser;
    }
    
    public void setAssessmentUser(String assessmentUser) {
        this.assessmentUser = assessmentUser;
    }
    
    public String getAssessmentUserId() {
        return assessmentUserId;
    }
    
    public void setAssessmentUserId(String assessmentUserId) {
        this.assessmentUserId = assessmentUserId;
    }
    
    public Date getAssessmentTime() {
        return assessmentTime;
    }
    
    public void setAssessmentTime(Date assessmentTime) {
        this.assessmentTime = assessmentTime;
    }
    
    public String getAssessmentConclusion() {
        return assessmentConclusion;
    }
    
    public void setAssessmentConclusion(String assessmentConclusion) {
        this.assessmentConclusion = assessmentConclusion;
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