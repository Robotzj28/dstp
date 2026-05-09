package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 项目收益成本分析对象 project_benefit_analysis
 *
 * @author yxzz
 */
public class ProjectBenefitAnalysis implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 立项申请ID */
    @Excel(name = "立项申请ID")
    private Long applicationId;

    /** 成本法金额 */
    @Excel(name = "成本法金额")
    private BigDecimal costMethodAmount;

    /** 人均产值法金额 */
    @Excel(name = "人均产值法金额")
    private BigDecimal perCapitaOutputAmount;
    
    /** 税率(%) */
    @Excel(name = "税率(%)")
    private BigDecimal taxRate;
    
    /** 核算规则ID */
    @Excel(name = "核算规则ID")
    private Long calculationRuleId;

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

    public BigDecimal getCostMethodAmount() {
        return costMethodAmount;
    }

    public void setCostMethodAmount(BigDecimal costMethodAmount) {
        this.costMethodAmount = costMethodAmount;
    }

    public BigDecimal getPerCapitaOutputAmount() {
        return perCapitaOutputAmount;
    }

    public void setPerCapitaOutputAmount(BigDecimal perCapitaOutputAmount) {
        this.perCapitaOutputAmount = perCapitaOutputAmount;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }

    public Long getCalculationRuleId() {
        return calculationRuleId;
    }

    public void setCalculationRuleId(Long calculationRuleId) {
        this.calculationRuleId = calculationRuleId;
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
}