package com.ruoyi.dev.domain;

import java.io.Serializable;
import java.util.Date;

/**
 * 资金池规则节点配置对象 rule_config_graph
 * 
 * @author yxzz
 */
public class RuleConfigGraph implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 规则ID */
    private Long ruleId;

    /** 节点配置数据(JSON) */
    private String graphData;
    
    /** 创建时间 */
    private Date createTime;
    
    /** 更新时间 */
    private Date updateTime;

    /** 顶级百分比节点配置数据(JSON) */
    private String topLevelGraphData;

    // Getter and Setter methods
    public Long getId() {
        return id;
    }

    public RuleConfigGraph setId(Long id) {
        this.id = id;
        return this;
    }

    public Long getRuleId() {
        return ruleId;
    }

    public RuleConfigGraph setRuleId(Long ruleId) {
        this.ruleId = ruleId;
        return this;
    }

    public String getGraphData() {
        return graphData;
    }

    public RuleConfigGraph setGraphData(String graphData) {
        this.graphData = graphData;
        return this;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public RuleConfigGraph setCreateTime(Date createTime) {
        this.createTime = createTime;
        return this;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public RuleConfigGraph setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public String getTopLevelGraphData() {
        return topLevelGraphData;
    }

    public RuleConfigGraph setTopLevelGraphData(String topLevelGraphData) {
        this.topLevelGraphData = topLevelGraphData;
        return this;
    }
}