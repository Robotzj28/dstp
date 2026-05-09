package com.ruoyi.dev.domain;

import java.util.List;

/**
 * 解决方案设计对象
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public class SolutionDesign {
    
    /** 场景ID */
    private Long scenarioId;
    
    /** 项目ID */
    private Long projectId;
    
    /** 业务逻辑图 */
    private LogicDiagram logicDiagram;
    
    /** 节点描述列表 */
    private List<NodeDescription> nodeDescriptions;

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

    public LogicDiagram getLogicDiagram() {
        return logicDiagram;
    }

    public void setLogicDiagram(LogicDiagram logicDiagram) {
        this.logicDiagram = logicDiagram;
    }

    public List<NodeDescription> getNodeDescriptions() {
        return nodeDescriptions;
    }

    public void setNodeDescriptions(List<NodeDescription> nodeDescriptions) {
        this.nodeDescriptions = nodeDescriptions;
    }

    @Override
    public String toString() {
        return new org.apache.commons.lang3.builder.ToStringBuilder(this, org.apache.commons.lang3.builder.ToStringStyle.MULTI_LINE_STYLE)
            .append("scenarioId", getScenarioId())
            .append("projectId", getProjectId())
            .append("logicDiagram", getLogicDiagram())
            .append("nodeDescriptions", getNodeDescriptions())
            .toString();
    }
}
