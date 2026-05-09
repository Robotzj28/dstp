package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.NodeDescription;
import java.util.List;
import java.util.Map;

/**
 * 节点描述Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public interface NodeDescriptionMapper {
    
    /**
     * 查询节点描述
     * 
     * @param id 节点描述主键
     * @return 节点描述
     */
    NodeDescription selectNodeDescriptionById(String id);
    
    /**
     * 根据业务逻辑图ID查询节点描述列表
     * 
     * @param logicDiagramId 业务逻辑图ID
     * @return 节点描述集合
     */
    List<NodeDescription> selectByLogicDiagramId(String logicDiagramId);
    
    /**
     * 根据参数查询节点描述列表
     * 
     * @param params 查询参数
     * @return 节点描述集合
     */
    List<NodeDescription> selectByParams(Map<String, Object> params);
    
    /**
     * 查询节点描述列表
     * 
     * @param nodeDescription 节点描述
     * @return 节点描述集合
     */
    List<NodeDescription> selectNodeDescriptionList(NodeDescription nodeDescription);
    
    /**
     * 新增节点描述
     * 
     * @param nodeDescription 节点描述
     * @return 结果
     */
    int insertNodeDescription(NodeDescription nodeDescription);
    
    /**
     * 批量新增节点描述
     * 
     * @param nodeDescriptions 节点描述列表
     * @return 结果
     */
    int batchInsertNodeDescriptions(List<NodeDescription> nodeDescriptions);
    
    /**
     * 修改节点描述
     * 
     * @param nodeDescription 节点描述
     * @return 结果
     */
    int updateNodeDescription(NodeDescription nodeDescription);
    
    /**
     * 删除节点描述
     * 
     * @param id 节点描述主键
     * @return 结果
     */
    int deleteNodeDescriptionById(String id);
    
    /**
     * 批量删除节点描述
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteNodeDescriptionByIds(String[] ids);
    
    /**
     * 检查节点ID是否存在
     * 
     * @param nodeId 节点ID
     * @param logicDiagramId 业务逻辑图ID
     * @param excludeId 排除的节点描述ID
     * @return 结果
     */
    int checkNodeIdExists(String nodeId, String logicDiagramId, String excludeId);
}
