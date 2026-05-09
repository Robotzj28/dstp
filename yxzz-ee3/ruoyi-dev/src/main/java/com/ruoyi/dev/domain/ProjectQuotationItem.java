package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 项目报价项对象
 *
 * @author yxzz
 */

public class ProjectQuotationItem  {

    private static final long serialVersionUID = 1L;



    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;


    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    /** 主键ID */
    private Long id;

    /** 报价单ID */
    private Long quotationId;

    /** 类别 */
    @Excel(name = "类别")
    private String category;

    /** 模块 */
    @Excel(name = "模块")
    private String module;

    /** 功能类别 */
    @Excel(name = "功能类别")
    private String functionCategory;

    /** 功能描述 */
    @Excel(name = "功能描述")
    private String functionDescription;

    /** 工作量(天) */
    @Excel(name = "工作量(天)")
    private Integer workDays;

    /** 报价单价(元/人/天) */
    @Excel(name = "报价单价")
    private BigDecimal quotedUnitPrice;

    /** 报价合计 */
    @Excel(name = "报价合计")
    private BigDecimal quotedTotal;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;
    
    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
    
    // Getter and Setter methods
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
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getQuotationId() {
        return quotationId;
    }
    
    public void setQuotationId(Long quotationId) {
        this.quotationId = quotationId;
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
    
    public Integer getWorkDays() {
        return workDays;
    }
    
    public void setWorkDays(Integer workDays) {
        this.workDays = workDays;
    }
    
    public BigDecimal getQuotedUnitPrice() {
        return quotedUnitPrice;
    }
    
    public void setQuotedUnitPrice(BigDecimal quotedUnitPrice) {
        this.quotedUnitPrice = quotedUnitPrice;
    }
    
    public BigDecimal getQuotedTotal() {
        return quotedTotal;
    }
    
    public void setQuotedTotal(BigDecimal quotedTotal) {
        this.quotedTotal = quotedTotal;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    
    public String getDelFlag() {
        return delFlag;
    }
    
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
}