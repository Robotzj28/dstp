package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.SolutionDesign;
import com.ruoyi.dev.domain.LogicDiagram;
import com.ruoyi.dev.domain.NodeDescription;
import java.util.List;
import java.util.Map;

/**
 * 解决方案设计Service接口
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public interface ISolutionDesignService {
    
    /**
     * 获取解决方案详情
     * 
     * @param scenarioId 场景ID
     * @param projectId 项目ID
     * @return 解决方案设计
     */
    SolutionDesign getDetail(Long scenarioId, Long projectId);
    
    /**
     * 保存业务逻辑图
     * 
     * @param logicDiagram 业务逻辑图
     * @return 保存结果
     */
    Map<String, Object> saveLogicDiagram(LogicDiagram logicDiagram);
    
    /**
     * 获取节点描述列表
     * 
     * @param logicDiagramId 业务逻辑图ID
     * @param scenarioId 场景ID
     * @param projectId 项目ID
     * @param nodeType 节点类型
     * @param keyword 关键词
     * @return 节点描述列表
     */
    List<NodeDescription> getNodeDescriptionList(String logicDiagramId, Long scenarioId, Long projectId, String nodeType, String keyword);
    
    /**
     * 创建节点描述
     * 
     * @param nodeDescription 节点描述
     * @return 创建结果
     */
    Map<String, Object> createNodeDescription(NodeDescription nodeDescription);
    
    /**
     * 批量创建节点描述
     * 
     * @param nodeDescriptions 节点描述列表
     * @return 创建结果
     */
    Map<String, Object> batchCreateNodeDescriptions(List<NodeDescription> nodeDescriptions);
    
    /**
     * 更新节点描述
     * 
     * @param nodeDescription 节点描述
     * @return 更新结果
     */
    int updateNodeDescription(NodeDescription nodeDescription);
    
    /**
     * 删除节点描述
     * 
     * @param id 节点描述ID
     * @return 删除结果
     */
    int removeNodeDescription(String id);
    
    /**
     * 根据场景ID和项目ID查询业务逻辑图
     * 
     * @param scenarioId 场景ID
     * @param projectId 项目ID
     * @return 业务逻辑图
     */
    LogicDiagram getLogicDiagramByScenarioAndProject(Long scenarioId, Long projectId);
    
    /**
     * 检查节点ID是否存在
     * 
     * @param nodeId 节点ID
     * @param logicDiagramId 业务逻辑图ID
     * @param excludeId 排除的节点描述ID
     * @return 是否存在
     */
    boolean checkNodeIdExists(String nodeId, String logicDiagramId, String excludeId);
    
    /**
     * 验证用户权限
     * 
     * @param scenarioId 场景ID
     * @param projectId 项目ID
     * @param operation 操作类型
     * @return 是否有权限
     */
    boolean checkPermission(Long scenarioId, Long projectId, String operation);
}
