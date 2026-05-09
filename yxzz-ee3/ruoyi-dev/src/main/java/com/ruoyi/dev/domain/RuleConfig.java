package com.ruoyi.dev.domain;

import com.ruoyi.common.annotation.Excel;

import java.io.Serializable;
import java.util.Date;

/**
 * 资金池规则配置对象 rule_config
 * 
 * @author yxzz
 */
public class RuleConfig implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 规则编号 */
    @Excel(name = "规则编号")
    private String ruleNo;

    /** 规则名称 */
    @Excel(name = "规则名称")
    private String ruleName;

    /** 利润占比(%) */
    @Excel(name = "利润占比(%)")
    private Integer profitRatio;

    /** 成本占比(%) */
    @Excel(name = "成本占比(%)")
    private Integer costRatio;

    /** 状态(1-启用,0-禁用) */
    @Excel(name = "状态", readConverterExp = "1=启用,0=禁用")
    private Integer status;
    
    /** 创建人 */
    private String createUser;
    
    /** 创建时间 */
    private Date createTime;
    
    /** 更新人 */
    private String updateUser;
    
    /** 更新时间 */
    private Date updateTime;

    /** 删除标志（0代表存在 1代表删除） */
    private String delFlag;
    
    /** 节点配置数据 - 非数据库字段 */
    private RuleConfigGraph graphData;
    
    /** 人均产值配置 - 非数据库字段 */
    private RuleConfigProductivity productivitySettings;

    // Getter and Setter methods
    public Long getId() {
        return id;
    }

    public RuleConfig setId(Long id) {
        this.id = id;
        return this;
    }

    public String getRuleNo() {
        return ruleNo;
    }

    public RuleConfig setRuleNo(String ruleNo) {
        this.ruleNo = ruleNo;
        return this;
    }

    public String getRuleName() {
        return ruleName;
    }

    public RuleConfig setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }

    public Integer getProfitRatio() {
        return profitRatio;
    }

    public RuleConfig setProfitRatio(Integer profitRatio) {
        this.profitRatio = profitRatio;
        return this;
    }

    public Integer getCostRatio() {
        return costRatio;
    }

    public RuleConfig setCostRatio(Integer costRatio) {
        this.costRatio = costRatio;
        return this;
    }

    public Integer getStatus() {
        return status;
    }

    public RuleConfig setStatus(Integer status) {
        this.status = status;
        return this;
    }

    public String getCreateUser() {
        return createUser;
    }

    public RuleConfig setCreateUser(String createUser) {
        this.createUser = createUser;
        return this;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public RuleConfig setCreateTime(Date createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getUpdateUser() {
        return updateUser;
    }

    public RuleConfig setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
        return this;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public RuleConfig setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public RuleConfig setDelFlag(String delFlag) {
        this.delFlag = delFlag;
        return this;
    }

    public RuleConfigGraph getGraphData() {
        return graphData;
    }

    public RuleConfig setGraphData(RuleConfigGraph graphData) {
        this.graphData = graphData;
        return this;
    }

    public RuleConfigProductivity getProductivitySettings() {
        return productivitySettings;
    }

    public RuleConfig setProductivitySettings(RuleConfigProductivity productivitySettings) {
        this.productivitySettings = productivitySettings;
        return this;
    }
}