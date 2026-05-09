package com.ruoyi.dev.domain;

import java.io.Serializable;
import java.util.Date;

/**
 * 资金池规则人均产值配置对象 rule_config_productivity
 * 
 * @author yxzz
 */
public class RuleConfigProductivity implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 规则ID */
    private Long ruleId;

    /** 年产值(万元) */
    private Double yearlyValue;

    /** 月工作天数 */
    private Integer monthlyWorkDays;

    /** 月产值(万元) */
    private Float monthlyValue;

    /** 月人均产值(元) */
    private Integer monthlyProductivityValue;

    /** 日产值(元) */
    private Integer dailyValue;

    /** 备注 */
    private String remark;
    
    /** 创建时间 */
    private Date createTime;
    
    /** 更新时间 */
    private Date updateTime;

    // Getter and Setter methods
    public Long getId() {
        return id;
    }

    public RuleConfigProductivity setId(Long id) {
        this.id = id;
        return this;
    }

    public Long getRuleId() {
        return ruleId;
    }

    public RuleConfigProductivity setRuleId(Long ruleId) {
        this.ruleId = ruleId;
        return this;
    }

    public Double getYearlyValue() {
        return yearlyValue;
    }

    public RuleConfigProductivity setYearlyValue(Double yearlyValue) {
        this.yearlyValue = yearlyValue;
        return this;
    }

    public Integer getMonthlyWorkDays() {
        return monthlyWorkDays;
    }

    public RuleConfigProductivity setMonthlyWorkDays(Integer monthlyWorkDays) {
        this.monthlyWorkDays = monthlyWorkDays;
        return this;
    }

    public Float getMonthlyValue() {
        return monthlyValue;
    }

    public RuleConfigProductivity setMonthlyValue(Float monthlyValue) {
        this.monthlyValue = monthlyValue;
        return this;
    }

    public Integer getMonthlyProductivityValue() {
        return monthlyProductivityValue;
    }

    public RuleConfigProductivity setMonthlyProductivityValue(Integer monthlyProductivityValue) {
        this.monthlyProductivityValue = monthlyProductivityValue;
        return this;
    }

    public Integer getDailyValue() {
        return dailyValue;
    }

    public RuleConfigProductivity setDailyValue(Integer dailyValue) {
        this.dailyValue = dailyValue;
        return this;
    }

    public String getRemark() {
        return remark;
    }

    public RuleConfigProductivity setRemark(String remark) {
        this.remark = remark;
        return this;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public RuleConfigProductivity setCreateTime(Date createTime) {
        this.createTime = createTime;
        return this;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public RuleConfigProductivity setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
        return this;
    }
}