package com.ruoyi.dev.domain;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 立项申请信息对象 project_application
 *
 * @author yxzz
 */
public class ProjectApplication implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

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

    /** 申请状态(DRAFT/SUBMITTED/PENDING_ASSESSMENT) */
    @Excel(name = "申请状态", readConverterExp = "DRAFT=草稿,SUBMITTED=已提交,PENDING_ASSESSMENT=待评估")
    private String status;

    /** 评估状态(NOT_EVALUATED/EVALUATING/EVALUATED) */
    @Excel(name = "评估状态", readConverterExp = "NOT_EVALUATED=未评估,EVALUATING=评估中,EVALUATED=已评估")
    private String evaluationStatus;

    /** 评审状态(NOT_REVIEWED/IN_PROGRESS/APPROVED/REJECTED) */
    @Excel(name = "评审状态", readConverterExp = "NOT_REVIEWED=未评审,PENDING=待评审,IN_PROGRESS=评审中,APPROVED=已通过,REJECTED=未通过")
    private String reviewStatus;

    /** 合同申请状态(NOT_APPLIED/DRAFT/SUBMITTED) */
    @Excel(name = "合同申请状态", readConverterExp = "NOT_APPLIED=未申请,DRAFT=草稿,SUBMITTED=已提交")
    private String contractApplicationStatus;

    /** 合同评审状态(NOT_REVIEWED/REVIEWING/APPROVED/REJECTED) */
    @Excel(name = "合同评审状态", readConverterExp = "NOT_REVIEWED=未评审,REVIEWING=评审中,APPROVED=已通过,REJECTED=未通过")
    private String contractReviewStatus;

    /** 合同登记状态(UNREGISTERED/REGISTERED) */
    @Excel(name = "合同登记状态", readConverterExp = "UNREGISTERED=未登记,REGISTERED=已登记")
    private String contractRegistrationStatus;

    /** 项目阶段: 1(立项申请)、2(需求评估)、3(项目评审)、4(合同申请)、5(合同评审)、6(合同登记)、
     * 7(执行计划)、8(人力资源配置)、9(启动评审) */
    @Excel(name = "项目阶段", readConverterExp = "1=立项申请,2=需求评估,3=项目评审,4=合同申请,5=合同评审,6=合同登记,7=执行计划,8=人力资源配置,9=启动评审")
    private Integer stage;

    /** 执行计划状态(NOT_STARTED/IN_PROGRESS/COMPLETED) */
    @Excel(name = "执行计划状态", readConverterExp = "NOT_STARTED=未开始,IN_PROGRESS=进行中,COMPLETED=已完成")
    private String executionPlanStatus;

    /** 人力资源配置状态(NOT_CONFIGURED/CONFIGURING/CONFIGURED) */
    @Excel(name = "人力资源配置状态", readConverterExp = "NOT_CONFIGURED=未配置,CONFIGURING=配置中,CONFIGURED=已配置")
    private String resourceAllocationStatus;

    /** 启动评审状态(NOT_STARTED/IN_PROGRESS/APPROVED/REJECTED) */
    @Excel(name = "启动评审状态", readConverterExp = "NOT_STARTED=未开始,IN_PROGRESS=进行中,APPROVED=已通过,REJECTED=已拒绝")
    private String launchReviewStatus;

    /** 最新评审轮次 */
    private Integer reviewRound;

    /** 最后评审时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date lastReviewTime;

    /** 项目描述 */
    @Excel(name = "项目描述")
    private String description;

    /** 期望交付日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "期望交付日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date expectedDeliveryDate;
    
    /** 收益成本分析信息 */
    private ProjectBenefitAnalysis benefitAnalysis;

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

    /** 删除标志 */
    private String delFlag;

    /** 需求文件列表 */
    private List<ProjectRequirementFile> requirementFiles;
    
    /** 请求参数 */
    private Map<String, Object> params;
    
    public Map<String, Object> getParams() {
        if (params == null) {
            params = new HashMap<>();
        }
        return params;
    }

    public void setParams(Map<String, Object> params) {
        this.params = params;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getContractApplicationStatus() {
        return contractApplicationStatus;
    }

    public void setContractApplicationStatus(String contractApplicationStatus) {
        this.contractApplicationStatus = contractApplicationStatus;
    }

    public String getContractReviewStatus() {
        return contractReviewStatus;
    }

    public void setContractReviewStatus(String contractReviewStatus) {
        this.contractReviewStatus = contractReviewStatus;
    }

    public String getContractRegistrationStatus() {
        return contractRegistrationStatus;
    }

    public void setContractRegistrationStatus(String contractRegistrationStatus) {
        this.contractRegistrationStatus = contractRegistrationStatus;
    }

    public Integer getStage() {
        return stage;
    }

    public void setStage(Integer stage) {
        this.stage = stage;
    }

    public String getExecutionPlanStatus() {
        return executionPlanStatus;
    }

    public void setExecutionPlanStatus(String executionPlanStatus) {
        this.executionPlanStatus = executionPlanStatus;
    }

    public String getResourceAllocationStatus() {
        return resourceAllocationStatus;
    }

    public void setResourceAllocationStatus(String resourceAllocationStatus) {
        this.resourceAllocationStatus = resourceAllocationStatus;
    }

    public String getLaunchReviewStatus() {
        return launchReviewStatus;
    }

    public void setLaunchReviewStatus(String launchReviewStatus) {
        this.launchReviewStatus = launchReviewStatus;
    }

    public Integer getReviewRound() {
        return reviewRound;
    }

    public void setReviewRound(Integer reviewRound) {
        this.reviewRound = reviewRound;
    }

    public Date getLastReviewTime() {
        return lastReviewTime;
    }

    public void setLastReviewTime(Date lastReviewTime) {
        this.lastReviewTime = lastReviewTime;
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

    public ProjectBenefitAnalysis getBenefitAnalysis() {
        return benefitAnalysis;
    }

    public void setBenefitAnalysis(ProjectBenefitAnalysis benefitAnalysis) {
        this.benefitAnalysis = benefitAnalysis;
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

    public List<ProjectRequirementFile> getRequirementFiles() {
        return requirementFiles;
    }

    public void setRequirementFiles(List<ProjectRequirementFile> requirementFiles) {
        this.requirementFiles = requirementFiles;
    }
}