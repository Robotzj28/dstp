package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 项目回款条件对象 project_payment_info
 *
 * @author yxzz
 */
@Data
public class ProjectPaymentInfo implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;
    
    /** 立项申请ID */
    private Long applicationId;
    
    /** 回款方式 */
    private String paymentMethod;
    
    /** 总金额 */
    private BigDecimal totalAmount;
    
    /** 预计回款日 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date paymentDate;
    
    /** 开票类型 */
    private String invoiceType;
    
    /** 税率 */
    private String taxRate;
    
    /** 开票内容 */
    private String invoiceContent;
    
    /** 回款备注 */
    private String remarks;
    
    /** 回款责任人 */
    private String responsiblePerson;
    
    /** 最晚回款日 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date latestPaymentDate;
    
    /** 预计完款周期 */
    private String completionPeriod;
    
    /** 周期单位 */
    private String periodUnit;
    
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
    
    /** 回款阶段列表 */
    private List<ProjectPaymentStage> stages;
    
    // 显式添加getter和setter方法以解决lombok可能的问题
    public List<ProjectPaymentStage> getStages() {
        return stages;
    }
    
    public void setStages(List<ProjectPaymentStage> stages) {
        this.stages = stages;
    }
    
    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }
    
    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
    }
    
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    
    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }
    
    public void setUpdateUserId(String updateUserId) {
        this.updateUserId = updateUserId;
    }
    
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
    
    // 添加缺失的getter方法
    public Long getId() {
        return id;
    }
    
    public Long getApplicationId() {
        return applicationId;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    
    public Date getPaymentDate() {
        return paymentDate;
    }
    
    public String getInvoiceType() {
        return invoiceType;
    }
    
    public String getTaxRate() {
        return taxRate;
    }
    
    public String getInvoiceContent() {
        return invoiceContent;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    public String getResponsiblePerson() {
        return responsiblePerson;
    }
    
    public Date getLatestPaymentDate() {
        return latestPaymentDate;
    }
    
    public String getCompletionPeriod() {
        return completionPeriod;
    }
    
    public String getPeriodUnit() {
        return periodUnit;
    }
    
    public String getCreateBy() {
        return createBy;
    }
    
    public String getCreateUserId() {
        return createUserId;
    }
    
    public Date getCreateTime() {
        return createTime;
    }
    
    public String getUpdateBy() {
        return updateBy;
    }
    
    public String getUpdateUserId() {
        return updateUserId;
    }
    
    public Date getUpdateTime() {
        return updateTime;
    }
    
    public String getRemark() {
        return remark;
    }
    
    public String getDelFlag() {
        return delFlag;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }
    
    public void setInvoiceType(String invoiceType) {
        this.invoiceType = invoiceType;
    }
    
    public void setTaxRate(String taxRate) {
        this.taxRate = taxRate;
    }
    
    public void setInvoiceContent(String invoiceContent) {
        this.invoiceContent = invoiceContent;
    }
    
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    
    public void setResponsiblePerson(String responsiblePerson) {
        this.responsiblePerson = responsiblePerson;
    }
    
    public void setLatestPaymentDate(Date latestPaymentDate) {
        this.latestPaymentDate = latestPaymentDate;
    }
    
    public void setCompletionPeriod(String completionPeriod) {
        this.completionPeriod = completionPeriod;
    }
    
    public void setPeriodUnit(String periodUnit) {
        this.periodUnit = periodUnit;
    }
    
    public void setRemark(String remark) {
        this.remark = remark;
    }
}