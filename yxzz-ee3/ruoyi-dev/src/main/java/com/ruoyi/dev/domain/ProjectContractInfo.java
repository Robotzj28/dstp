package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 项目合同信息对象 project_contract_info
 *
 * @author yxzz
 */
public class ProjectContractInfo implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;
    
    /** 立项申请ID */
    private Long applicationId;
    
    /** 合同名称 */
    private String name;
    
    /** 合同编号 */
    private String contractNo;
    
    /** 合同类型 */
    private String type;
    
    /** 合同金额 */
    private BigDecimal amount;
    
    /** 合同软件部分金额 */
    private BigDecimal softwareAmount;
    
    /** 签约日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date signDate;
    
    /** 合同期限 */
    private Integer duration;
    
    /** 期限单位 */
    private String durationUnit;
    
    /** 合同摘要 */
    private String summary;
    
    /** 合同模板ID */
    private String templateId;
    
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
    
    /** 甲方信息 */
    private ProjectContractParty partyA;
    
    /** 乙方信息 */
    private ProjectContractParty partyB;
    
    /** 合同文件列表 */
    private List<ProjectContractFile> files;
    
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
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getContractNo() {
        return contractNo;
    }
    
    public void setContractNo(String contractNo) {
        this.contractNo = contractNo;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    
    public BigDecimal getSoftwareAmount() {
        return softwareAmount;
    }
    
    public void setSoftwareAmount(BigDecimal softwareAmount) {
        this.softwareAmount = softwareAmount;
    }
    
    public Date getSignDate() {
        return signDate;
    }
    
    public void setSignDate(Date signDate) {
        this.signDate = signDate;
    }
    
    public Integer getDuration() {
        return duration;
    }
    
    public void setDuration(Integer duration) {
        this.duration = duration;
    }
    
    public String getDurationUnit() {
        return durationUnit;
    }
    
    public void setDurationUnit(String durationUnit) {
        this.durationUnit = durationUnit;
    }
    
    public String getSummary() {
        return summary;
    }
    
    public void setSummary(String summary) {
        this.summary = summary;
    }
    
    public String getTemplateId() {
        return templateId;
    }
    
    public void setTemplateId(String templateId) {
        this.templateId = templateId;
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
    
    public ProjectContractParty getPartyA() {
        return partyA;
    }
    
    public void setPartyA(ProjectContractParty partyA) {
        this.partyA = partyA;
    }
    
    public ProjectContractParty getPartyB() {
        return partyB;
    }
    
    public void setPartyB(ProjectContractParty partyB) {
        this.partyB = partyB;
    }
    
    public List<ProjectContractFile> getFiles() {
        return files;
    }
    
    public void setFiles(List<ProjectContractFile> files) {
        this.files = files;
    }
}