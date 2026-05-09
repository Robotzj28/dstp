package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 项目报价计划对象 project_pricing_plan
 *
 * @author yxzz
 */
@Data
public class ProjectPricingPlan implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 立项申请ID */
    @Excel(name = "立项申请ID")
    private Long applicationId;
    
    /** 收益成本分析ID */
    @Excel(name = "收益成本分析ID")
    private Long benefitAnalysisId;
    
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
    
    /** 工作量(人天) */
    @Excel(name = "工作量(人天)")
    private Integer workload;

    /** 人员 */
    @Excel(name = "人员")
    private String staffName;

    /** 人员ID */
    @Excel(name = "人员ID")
    private String staffId;
    
    /** 部门名称 */
    @Excel(name = "部门名称")
    private String departmentName;
    
    /** 部门ID */
    @Excel(name = "部门ID")
    private String departmentId;
    
    /** 岗位名称 */
    @Excel(name = "岗位名称")
    private String positionName;
    
    /** 岗位ID */
    @Excel(name = "岗位ID")
    private String positionId;
    
    /** 成本单价 */
    @Excel(name = "成本单价")
    private BigDecimal costUnitPrice;
    
    /** 报价单价 */
    @Excel(name = "报价单价")
    private BigDecimal quoteUnitPrice;
    
    /** 利润 */
    @Excel(name = "利润")
    private BigDecimal profit;
    
    /** 成本合计 */
    @Excel(name = "成本合计")
    private BigDecimal costTotal;
    
    /** 报价合计 */
    @Excel(name = "报价合计")
    private BigDecimal quoteTotal;
    
    /** 利润合计 */
    @Excel(name = "利润合计")
    private BigDecimal profitTotal;
    
    /** 利润率(%) */
    @Excel(name = "利润率(%)")
    private BigDecimal profitRate;
    
    /** 税率(%) */
    @Excel(name = "税率(%)")
    private BigDecimal taxRate;
    
    /** 税费 */
    @Excel(name = "税费")
    private BigDecimal taxAmount;
    
    /** 直接税比例(%) */
    @Excel(name = "直接税比例(%))")
    private BigDecimal directTaxRate;
    
    /** 直接税金额 */
    @Excel(name = "直接税金额")
    private BigDecimal directTaxAmount;
    
    /** 小计报价合计(不含税) */
    @Excel(name = "小计报价合计(不含税)")
    private BigDecimal subtotalQuote;
    
    /** 状态(DRAFT/CONFIRMED) */
    @Excel(name = "状态", readConverterExp = "DRAFT=草稿,CONFIRMED=已确认")
    private String status;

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
    
    /** 报价共计(全部报价计划的总和) */
    private BigDecimal totalQuoteAmount;
    
    /** 总工作量(全部报价计划的工作量总和) */
    private Integer totalWorkload;
    
    // 显式添加getter方法以解决lombok可能的问题
    public Integer getWorkload() {
        return workload;
    }
    
    public BigDecimal getCostUnitPrice() {
        return costUnitPrice;
    }
    
    public BigDecimal getQuoteTotal() {
        return quoteTotal;
    }
}