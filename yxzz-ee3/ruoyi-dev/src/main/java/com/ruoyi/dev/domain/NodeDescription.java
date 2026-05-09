package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.annotation.Excel;

/**
 * 节点描述对象 node_descriptions
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public class NodeDescription extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 节点描述ID */
    private String id;

    /** 业务逻辑图ID */
    @Excel(name = "业务逻辑图ID")
    private String logicDiagramId;

    /** 节点ID */
    @Excel(name = "节点ID")
    private String nodeId;

    /** 节点名称 */
    @Excel(name = "节点名称")
    private String nodeName;

    /** 节点类型 */
    @Excel(name = "节点类型", readConverterExp = "start=开始,process=处理,decision=决策,end=结束")
    private String nodeType;

    /** 节点描述 */
    @Excel(name = "节点描述")
    private String description;

    /** 场景ID */
    @Excel(name = "场景ID")
    private Long scenarioId;

    /** 项目ID */
    @Excel(name = "项目ID")
    private Long projectId;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLogicDiagramId() {
        return logicDiagramId;
    }

    public void setLogicDiagramId(String logicDiagramId) {
        this.logicDiagramId = logicDiagramId;
    }

    public String getNodeId() {
        return nodeId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public String getNodeType() {
        return nodeType;
    }

    public void setNodeType(String nodeType) {
        this.nodeType = nodeType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getScenarioId() {
        return scenarioId;
    }

    public void setScenarioId(Long scenarioId) {
        this.scenarioId = scenarioId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    @Override
    public String toString() {
        return new org.apache.commons.lang3.builder.ToStringBuilder(this, org.apache.commons.lang3.builder.ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("logicDiagramId", getLogicDiagramId())
            .append("nodeId", getNodeId())
            .append("nodeName", getNodeName())
            .append("nodeType", getNodeType())
            .append("description", getDescription())
            .append("scenarioId", getScenarioId())
            .append("projectId", getProjectId())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("createBy", getCreateBy())
            .append("updateBy", getUpdateBy())
            .toString();
    }
}
