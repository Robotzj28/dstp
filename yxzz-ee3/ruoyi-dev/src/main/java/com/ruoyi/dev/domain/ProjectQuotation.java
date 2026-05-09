package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 项目报价单对象
 *
 * @author yxzz
 */
@Data
public class ProjectQuotation  {

    private static final long serialVersionUID = 1L;

    /** 创建者 */
    private String createBy;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 更新者 */
    private String updateBy;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    /** 主键ID */
    private Long id;

    /** 立项申请ID */
    @Excel(name = "立项申请ID")
    private Long applicationId;

    /** 报价单名称 */
    @Excel(name = "报价单名称")
    private String name;

    /** 是否为活跃报价单 */
    @Excel(name = "是否为活跃报价单", readConverterExp = "0=否,1=是")
    private Boolean isActive;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 联系人 */
    @Excel(name = "联系人")
    private String contactPerson;

    /** 报价日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "报价日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date quotationDate;

    /** 报价项目明细 */
    private List<ProjectQuotationItem> items;
    
    /** 总报价金额 */
    private BigDecimal totalQuoted;
    
    /** 税额 */
    private BigDecimal taxAmount;
    
    // Getter and Setter methods
    public String getCreateBy() {
        return createBy;
    }
    
    public void setCreateBy(String createBy) {
        this.createBy = createBy;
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
    
    public Boolean getIsActive() {
        return isActive;
    }
    
    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public String getContactPerson() {
        return contactPerson;
    }
    
    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }
    
    public Date getQuotationDate() {
        return quotationDate;
    }
    
    public void setQuotationDate(Date quotationDate) {
        this.quotationDate = quotationDate;
    }
    
    public List<ProjectQuotationItem> getItems() {
        return items;
    }
    
    public void setItems(List<ProjectQuotationItem> items) {
        this.items = items;
    }
    
    public BigDecimal getTotalQuoted() {
        return totalQuoted;
    }
    
    public void setTotalQuoted(BigDecimal totalQuoted) {
        this.totalQuoted = totalQuoted;
    }
    
    public BigDecimal getTaxAmount() {
        return taxAmount;
    }
    
    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }
    
    /** 含税总报价 */
    private BigDecimal grandTotalQuoted;
    
    /** 最低谈判价 */
    private BigDecimal minNegotiationPrice;
    
    /** 最高谈判价 */
    private BigDecimal maxNegotiationPrice;
    
    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
    
    public BigDecimal getGrandTotalQuoted() {
        return grandTotalQuoted;
    }
    
    public void setGrandTotalQuoted(BigDecimal grandTotalQuoted) {
        this.grandTotalQuoted = grandTotalQuoted;
    }
    
    public BigDecimal getMinNegotiationPrice() {
        return minNegotiationPrice;
    }
    
    public void setMinNegotiationPrice(BigDecimal minNegotiationPrice) {
        this.minNegotiationPrice = minNegotiationPrice;
    }
    
    public BigDecimal getMaxNegotiationPrice() {
        return maxNegotiationPrice;
    }
    
    public void setMaxNegotiationPrice(BigDecimal maxNegotiationPrice) {
        this.maxNegotiationPrice = maxNegotiationPrice;
    }
    
    public String getDelFlag() {
        return delFlag;
    }
    
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
}