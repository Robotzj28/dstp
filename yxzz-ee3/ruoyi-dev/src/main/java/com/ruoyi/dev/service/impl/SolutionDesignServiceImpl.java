package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.ISolutionDesignService;
import com.ruoyi.dev.domain.SolutionDesign;
import com.ruoyi.dev.domain.LogicDiagram;
import com.ruoyi.dev.domain.NodeDescription;
import com.ruoyi.dev.mapper.LogicDiagramMapper;
import com.ruoyi.dev.mapper.NodeDescriptionMapper;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 解决方案设计Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
@Service
public class SolutionDesignServiceImpl implements ISolutionDesignService {
    
    @Autowired
    private LogicDiagramMapper logicDiagramMapper;
    
    @Autowired
    private NodeDescriptionMapper nodeDescriptionMapper;
    
    /**
     * 获取解决方案详情
     * 
     * @param scenarioId 场景ID
     * @param projectId 项目ID
     * @return 解决方案设计
     */
    @Override
    public SolutionDesign getDetail(Long scenarioId, Long projectId) {
        SolutionDesign solutionDesign = new SolutionDesign();
        solutionDesign.setScenarioId(scenarioId);
        solutionDesign.setProjectId(projectId);
        
        // 查询业务逻辑图
        LogicDiagram logicDiagram = logicDiagramMapper.selectByScenarioAndProject(scenarioId, projectId);
        solutionDesign.setLogicDiagram(logicDiagram);
        
        // 查询节点描述列表
        if (logicDiagram != null) {
            NodeDescription nodeDescription = new NodeDescription();
            nodeDescription.setProjectId(projectId);
            nodeDescription.setScenarioId(scenarioId);
            List<NodeDescription> nodeDescriptions = nodeDescriptionMapper.selectNodeDescriptionList(nodeDescription);
            solutionDesign.setNodeDescriptions(nodeDescriptions);
        }
        
        return solutionDesign;
    }
    
    /**
     * 保存业务逻辑图
     * 
     * @param logicDiagram 业务逻辑图
     * @return 保存结果
     */
    @Override
    @Transactional
    public Map<String, Object> saveLogicDiagram(LogicDiagram logicDiagram) {
        Map<String, Object> result = new HashMap<>();
        // 查询是否存在
        LogicDiagram existingDiagram = logicDiagramMapper.selectByScenarioAndProject(
            logicDiagram.getScenarioId(), logicDiagram.getProjectId());
        
        Date now = DateUtils.getNowDate();
        String currentUser = SecurityUtils.getUsername();
        
        if (existingDiagram == null) {
            // 新增
            logicDiagram.setId(IdUtils.simpleUUID());
            logicDiagram.setUploadTime(now);
            logicDiagram.setUploaderId(SecurityUtils.getUserId().toString());
            logicDiagram.setUploaderName(currentUser);
            logicDiagram.setCreateTime(now);
            logicDiagram.setCreateBy(currentUser);
            logicDiagramMapper.insertLogicDiagram(logicDiagram);
        } else {
            // 更新
            logicDiagram.setId(existingDiagram.getId());
            logicDiagram.setUploadTime(now);
            logicDiagram.setUploaderId(SecurityUtils.getUserId().toString());
            logicDiagram.setUploaderName(currentUser);
            logicDiagram.setUpdateTime(now);
            logicDiagram.setUpdateBy(currentUser);
            logicDiagramMapper.updateLogicDiagram(logicDiagram);
        }
        result.put("id", logicDiagram.getId());
        return result;
    }
    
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
    @Override
    public List<NodeDescription> getNodeDescriptionList(String logicDiagramId, Long scenarioId, Long projectId, String nodeType, String keyword) {
        Map<String, Object> params = new HashMap<>();
        params.put("logicDiagramId", logicDiagramId);
        params.put("scenarioId", scenarioId);
        params.put("projectId", projectId);
        if (StringUtils.isNotEmpty(nodeType)) {
            params.put("nodeType", nodeType);
        }
        if (StringUtils.isNotEmpty(keyword)) {
            params.put("keyword", keyword);
        }
        
        return nodeDescriptionMapper.selectByParams(params);
    }
    
    /**
     * 创建节点描述
     * 
     * @param nodeDescription 节点描述
     * @return 创建结果
     */
    @Override
    public Map<String, Object> createNodeDescription(NodeDescription nodeDescription) {
        String id = IdUtils.simpleUUID();
        nodeDescription.setId(id);
        nodeDescription.setCreateTime(DateUtils.getNowDate());
        nodeDescription.setCreateBy(SecurityUtils.getUsername());
        
        int rows = nodeDescriptionMapper.insertNodeDescription(nodeDescription);
        
        Map<String, Object> result = new HashMap<>();
        result.put("id", id);
        result.put("createTime", DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, nodeDescription.getCreateTime()));
        result.put("rows", rows);
        
        return result;
    }
    
    /**
     * 批量创建节点描述
     * 
     * @param nodeDescriptions 节点描述列表
     * @return 创建结果
     */
    @Override
    @Transactional
    public Map<String, Object> batchCreateNodeDescriptions(List<NodeDescription> nodeDescriptions) {
        if (nodeDescriptions == null || nodeDescriptions.isEmpty()) {
            throw new RuntimeException("节点描述列表不能为空");
        }
        
        Date now = DateUtils.getNowDate();
        String currentUser = SecurityUtils.getNickName();
        
        // 为每个节点描述设置ID和创建信息，并验证必填字段
        for (NodeDescription nodeDescription : nodeDescriptions) {
            if (nodeDescription.getScenarioId() == null) {
                throw new RuntimeException("场景ID不能为空");
            }
            // 验证必填字段
            if (StringUtils.isEmpty(nodeDescription.getLogicDiagramId())) {
                nodeDescription.setLogicDiagramId(nodeDescription.getScenarioId().toString());
            }
            if (StringUtils.isEmpty(nodeDescription.getNodeName())) {
                throw new RuntimeException("节点名称不能为空");
            }

            // 设置自动生成的字段
            if (StringUtils.isEmpty(nodeDescription.getId())) {
                nodeDescription.setId(IdUtils.simpleUUID());
            }
            nodeDescription.setCreateTime(now);
            // createBy可以为空，如果为空则插入NULL
            nodeDescription.setCreateBy(currentUser);
        }
        
        // 批量插入
        int totalRows = nodeDescriptionMapper.batchInsertNodeDescriptions(nodeDescriptions);
        
        Map<String, Object> result = new HashMap<>();
        result.put("totalCount", nodeDescriptions.size());
        result.put("successCount", totalRows);
        return result;
    }
    
    /**
     * 更新节点描述
     * 
     * @param nodeDescription 节点描述
     * @return 更新结果
     */
    @Override
    public int updateNodeDescription(NodeDescription nodeDescription) {
        nodeDescription.setUpdateTime(DateUtils.getNowDate());
        nodeDescription.setUpdateBy(SecurityUtils.getUsername());
        return nodeDescriptionMapper.updateNodeDescription(nodeDescription);
    }
    
    /**
     * 删除节点描述
     * 
     * @param id 节点描述ID
     * @return 删除结果
     */
    @Override
    public int removeNodeDescription(String id) {
        return nodeDescriptionMapper.deleteNodeDescriptionById(id);
    }
    
    /**
     * 根据场景ID和项目ID查询业务逻辑图
     * 
     * @param scenarioId 场景ID
     * @param projectId 项目ID
     * @return 业务逻辑图
     */
    @Override
    public LogicDiagram getLogicDiagramByScenarioAndProject(Long scenarioId, Long projectId) {
        return logicDiagramMapper.selectByScenarioAndProject(scenarioId, projectId);
    }
    
    /**
     * 检查节点ID是否存在
     * 
     * @param nodeId 节点ID
     * @param logicDiagramId 业务逻辑图ID
     * @param excludeId 排除的节点描述ID
     * @return 是否存在
     */
    @Override
    public boolean checkNodeIdExists(String nodeId, String logicDiagramId, String excludeId) {
        return nodeDescriptionMapper.checkNodeIdExists(nodeId, logicDiagramId, excludeId) > 0;
    }
    
    /**
     * 验证用户权限
     * 
     * @param scenarioId 场景ID
     * @param projectId 项目ID
     * @param operation 操作类型
     * @return 是否有权限
     */
    @Override
    public boolean checkPermission(Long scenarioId, Long projectId, String operation) {
        // 这里可以根据实际的权限控制逻辑来实现
        // 暂时返回true，表示所有用户都有权限
        return true;
    }
}
