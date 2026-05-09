package com.ruoyi.dev.service.impl.project;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.RuleConfig;
import com.ruoyi.dev.domain.RuleConfigGraph;
import com.ruoyi.dev.domain.RuleConfigProductivity;
import com.ruoyi.dev.mapper.RuleConfigGraphMapper;
import com.ruoyi.dev.mapper.RuleConfigMapper;
import com.ruoyi.dev.mapper.RuleConfigProductivityMapper;
import com.ruoyi.dev.service.project.IRuleConfigService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 资金池规则配置Service业务层处理
 * * @author yxzz
 */
@Service
public class RuleConfigServiceImpl implements IRuleConfigService {

    private static final Logger log = LoggerFactory.getLogger(RuleConfigServiceImpl.class);

    @Autowired
    private RuleConfigMapper ruleConfigMapper;

    @Autowired
    private RuleConfigGraphMapper ruleConfigGraphMapper;

    @Autowired
    private RuleConfigProductivityMapper ruleConfigProductivityMapper;

    /**
     * 查询资金池规则配置列表
     * * @param ruleConfig 资金池规则配置
     * @return 资金池规则配置
     */
    @Override
    public List<RuleConfig> selectRuleConfigList(RuleConfig ruleConfig) {
        return ruleConfigMapper.selectList(ruleConfig);
    }

    /**
     * 查询资金池规则配置详情
     * * @param id 资金池规则配置ID
     * @return 资金池规则配置
     */
    @Override
    public RuleConfig selectRuleConfigById(Long id) {
        // 获取规则基本信息
        RuleConfig ruleConfig = ruleConfigMapper.selectById(id);
        if (ruleConfig != null) {
            // 获取节点规则配置
            RuleConfigGraph graphData = ruleConfigGraphMapper.selectByRuleId(id);
            if (graphData != null) {
                // 注意：这里设置的是RuleConfigGraph对象，其内部的graphData字段（String类型）才是JSON字符串
                ruleConfig.setGraphData(graphData);
            }

            // 获取人均产值配置
            RuleConfigProductivity productivitySettings = ruleConfigProductivityMapper.selectByRuleId(id);
            if (productivitySettings != null) {
                ruleConfig.setProductivitySettings(productivitySettings);
            }
        }
        return ruleConfig;
    }

    /**
     * 新增资金池规则配置
     * * @param ruleConfig 资金池规则配置
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertRuleConfig(RuleConfig ruleConfig) {
        // 设置规则编号 RULE + 年月 + 3位序号
        String ruleNo = generateRuleNo();
        ruleConfig.setRuleNo(ruleNo);

        // 设置创建人
        ruleConfig.setCreateUser(SecurityUtils.getUsername());
        // 设置创建时间
        ruleConfig.setCreateTime(new java.util.Date());

        // 插入规则基本信息
        int rows = ruleConfigMapper.insert(ruleConfig);

        // 插入节点规则配置
        if (ruleConfig.getGraphData() != null && ruleConfig.getGraphData().getGraphData() != null) {
            // ruleConfig.getGraphData() 返回 RuleConfigGraph 对象
            RuleConfigGraph graphData = ruleConfig.getGraphData();
            graphData.setRuleId(ruleConfig.getId());
            ruleConfigGraphMapper.insert(graphData);
        }

        // 插入人均产值配置
        if (ruleConfig.getProductivitySettings() != null) {
            RuleConfigProductivity productivitySettings = ruleConfig.getProductivitySettings();
            productivitySettings.setRuleId(ruleConfig.getId());
            ruleConfigProductivityMapper.insert(productivitySettings);
        }

        return rows;
    }

    /**
     * 修改资金池规则配置
     * 
     * @param ruleConfig 资金池规则配置
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateRuleConfig(RuleConfig ruleConfig) {
        // 设置更新人
        ruleConfig.setUpdateUser(SecurityUtils.getUsername());
        
        // 更新规则基本信息
        int rows = ruleConfigMapper.updateById(ruleConfig);

        // 更新节点规则配置
        if (ruleConfig.getGraphData() != null) {
            RuleConfigGraph graphData = ruleConfig.getGraphData();
            // 先查询是否存在
            RuleConfigGraph existGraph = ruleConfigGraphMapper.selectByRuleId(ruleConfig.getId());
            if (existGraph != null) {
                graphData.setId(existGraph.getId());
                ruleConfigGraphMapper.updateById(graphData);
            } else {
                ruleConfigGraphMapper.insert(graphData);
            }
        }
        
        // 更新人均产值配置
        if (ruleConfig.getProductivitySettings() != null) {
            RuleConfigProductivity productivitySettings = ruleConfig.getProductivitySettings();
            // 先查询是否存在
            RuleConfigProductivity existProductivity = ruleConfigProductivityMapper.selectByRuleId(ruleConfig.getId());
            if (existProductivity != null) {
                productivitySettings.setId(existProductivity.getId());
                ruleConfigProductivityMapper.updateById(productivitySettings);
            } else {
                productivitySettings.setRuleId(ruleConfig.getId());
                ruleConfigProductivityMapper.insert(productivitySettings);
            }
        }

        return rows;
    }

    /**
     * 删除资金池规则配置
     * * @param id 资金池规则配置ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteRuleConfigById(Long id) {
        // 删除相关节点规则配置
        ruleConfigGraphMapper.deleteByRuleId(id);
        
        // 删除相关人均产值配置
        ruleConfigProductivityMapper.deleteByRuleId(id);
        
        // 删除规则基本信息
        return ruleConfigMapper.deleteById(id);
    }

    /**
     * 批量删除资金池规则配置
     * * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteRuleConfigByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRuleConfigById(id); // 调用单个删除方法以确保所有关联数据被删除
        }
        // ruleConfigMapper.deleteBatchIds(List.of(ids)); // 如果deleteRuleConfigById已包含所有逻辑，则这行不需要
        return ids.length;
    }

    /**
     * 切换资金池规则配置状态
     * * @param id 资金池规则配置ID
     * @param status 状态
     * @return 结果
     */
    @Override
    public int changeStatus(Long id, Integer status) {
        RuleConfig ruleConfig = new RuleConfig();
        ruleConfig.setId(id);
        ruleConfig.setStatus(status);
        ruleConfig.setUpdateUser(SecurityUtils.getUsername());
        return ruleConfigMapper.updateById(ruleConfig);
    }


    /**
     * 查看规则流程图
     * (已更新为包含 topLevelPercentage 计算, 并根据 ruleTypeToUse 参数选择规则)
     * * @param id 资金池规则配置ID
     * @param ruleTypeToUse 使用的规则类型 ("cost", "productivity", "percentageOnly", 或 null/empty for default)
     * @return 流程图数据 (JSONObject) 或 null
     */
    @Override
    public Object viewRuleGraph(Long id, String ruleTypeToUse) { // Added ruleTypeToUse parameter
        RuleConfigGraph graphDataEntity = ruleConfigGraphMapper.selectByRuleId(id);
        if (graphDataEntity != null && StringUtils.isNotEmpty(graphDataEntity.getGraphData())) {
            try {
                Object parsedJson = JSON.parse(graphDataEntity.getGraphData());
                if (!(parsedJson instanceof JSONObject)) {
                    log.warn("Graph data for rule ID {} is not a JSONObject. Raw data: {}", id, graphDataEntity.getGraphData());
                    return graphDataEntity.getGraphData();
                }
                JSONObject graphJsonObject = (JSONObject) parsedJson;

                String rootId = graphJsonObject.getString("rootId");
                JSONArray nodesArray = graphJsonObject.getJSONArray("nodes");
                JSONArray linesArray = graphJsonObject.getJSONArray("lines");

                if (nodesArray == null || rootId == null) {
                    log.warn("Graph data for rule ID {} is missing 'nodes' or 'rootId'.", id);
                    return graphJsonObject;
                }

                Map<String, JSONObject> nodeMap = new HashMap<>();
                for (int i = 0; i < nodesArray.size(); i++) {
                    JSONObject node = nodesArray.getJSONObject(i);
                    if (node != null && node.getString("id") != null) {
                        nodeMap.put(node.getString("id"), node);
                    }
                }

                Map<String, String> childToParentMap = new HashMap<>();
                if (linesArray != null) {
                    for (int i = 0; i < linesArray.size(); i++) {
                        JSONObject line = linesArray.getJSONObject(i);
                        if (line != null && line.getString("to") != null && line.getString("from") != null) {
                            childToParentMap.put(line.getString("to"), line.getString("from"));
                        }
                    }
                }

                Map<String, Double> memoizedTopLevelPercentages = new HashMap<>();

                for (int i = 0; i < nodesArray.size(); i++) {
                    JSONObject nodeObject = nodesArray.getJSONObject(i);
                    if (nodeObject == null) continue;
                    String nodeId = nodeObject.getString("id");
                    if (nodeId == null) continue;

                    JSONObject data = nodeObject.getJSONObject("data");
                    if (data == null) {
                        data = new JSONObject();
                        nodeObject.put("data", data);
                    }

                    double topLevelPerc = calculateTopLevelPercentageRecursive(nodeId, rootId, nodeMap, childToParentMap, memoizedTopLevelPercentages, ruleTypeToUse); // Pass ruleTypeToUse
                    data.put("topLevelPercentage", topLevelPerc);
                }
                return graphJsonObject;
            } catch (Exception e) {
                log.error("Error processing graph data for rule ID {}: {}", id, e.getMessage(), e);
                return graphDataEntity.getGraphData();
            }
        }
        return null;
    }

    /**
     * 辅助方法：递归计算顶级百分比
     * (Helper method to recursively calculate top-level percentage)
     * This version uses the ruleTypeToUse parameter to select the appropriate ratio.
     */
    private double calculateTopLevelPercentageRecursive(String nodeId, String rootId,
                                                        Map<String, JSONObject> nodeMap,
                                                        Map<String, String> childToParentMap,
                                                        Map<String, Double> memo,
                                                        String ruleTypeToUse) { // Added ruleTypeToUse parameter
        if (memo.containsKey(nodeId + "_" + ruleTypeToUse)) { // Memoization key includes ruleTypeToUse
            return memo.get(nodeId + "_" + ruleTypeToUse);
        }

        if (nodeId.equals(rootId)) {
            memo.put(nodeId + "_" + ruleTypeToUse, 100.0);
            return 100.0;
        }

        String parentId = childToParentMap.get(nodeId);
        if (parentId == null) {
            log.warn("Node {} (not root) has no parent in childToParentMap. Cannot calculate top-level percentage. Defaulting to 0.", nodeId);
            memo.put(nodeId + "_" + ruleTypeToUse, 0.0);
            return 0.0;
        }

        // Recursive call must also pass ruleTypeToUse
        double parentTopLevelPercentage = calculateTopLevelPercentageRecursive(parentId, rootId, nodeMap, childToParentMap, memo, ruleTypeToUse);

        JSONObject currentNodeDetails = nodeMap.get(nodeId);
        if (currentNodeDetails == null) {
            log.error("Node details not found for ID: {}. Defaulting its contribution to 0.", nodeId);
            memo.put(nodeId + "_" + ruleTypeToUse, 0.0);
            return 0.0;
        }
        JSONObject currentNodeData = currentNodeDetails.getJSONObject("data");
        if (currentNodeData == null) {
            log.error("Node data not found for ID: {}. Defaulting its contribution to 0.", nodeId);
            memo.put(nodeId + "_" + ruleTypeToUse, 0.0);
            return 0.0;
        }

        Double percentageOfCurrentToItsParent = null;
        String logRuleUsed = "N/A";

        if ("cost".equalsIgnoreCase(ruleTypeToUse)) {
            logRuleUsed = "costRule.ratio";
            JSONObject costRule = currentNodeData.getJSONObject("costRule");
            if (costRule != null && costRule.get("ratio") instanceof Number) {
                String baseNodeIdInRule = costRule.getString("baseNodeId");
                if (parentId.equals(baseNodeIdInRule) || "parent".equalsIgnoreCase(baseNodeIdInRule)) {
                    percentageOfCurrentToItsParent = costRule.getDouble("ratio");
                } else {
                    log.warn("Node {}: ruleTypeToUse is 'cost', but 'costRule.baseNodeId' ({}) does not match parent ({}) and is not 'parent'. Fallback may apply.", nodeId, baseNodeIdInRule, parentId);
                }
            } else {
                log.warn("Node {}: ruleTypeToUse is 'cost', but costRule or its ratio is invalid. Fallback may apply.", nodeId);
            }
        } else if ("productivity".equalsIgnoreCase(ruleTypeToUse)) {
            logRuleUsed = "productivityRule.ratio";
            JSONObject productivityRule = currentNodeData.getJSONObject("productivityRule");
            if (productivityRule != null && productivityRule.get("ratio") instanceof Number) {
                String baseNodeIdInRule = productivityRule.getString("baseNodeId");
                if (parentId.equals(baseNodeIdInRule) || "parent".equalsIgnoreCase(baseNodeIdInRule)) {
                    percentageOfCurrentToItsParent = productivityRule.getDouble("ratio");
                } else {
                    log.warn("Node {}: ruleTypeToUse is 'productivity', but 'productivityRule.baseNodeId' ({}) does not match parent ({}) and is not 'parent'. Fallback may apply.", nodeId, baseNodeIdInRule, parentId);
                }
            } else {
                log.warn("Node {}: ruleTypeToUse is 'productivity', but productivityRule or its ratio is invalid. Fallback may apply.", nodeId);
            }
        }

        // Fallback to 'percentage' field if the specified ruleType didn't yield a value,
        // or if ruleTypeToUse is "percentageOnly" or not specified (null/empty).
        if (percentageOfCurrentToItsParent == null) {
            if (StringUtils.isEmpty(ruleTypeToUse) || "percentageOnly".equalsIgnoreCase(ruleTypeToUse) || "cost".equalsIgnoreCase(ruleTypeToUse) || "productivity".equalsIgnoreCase(ruleTypeToUse)) {
                // If specific rule was requested but failed, or if 'percentageOnly' or no specific rule was requested, try 'percentage'.
                logRuleUsed = "'percentage' field (primary or fallback)";
                Object percentageObj = currentNodeData.get("percentage");
                if (percentageObj instanceof Number) {
                    percentageOfCurrentToItsParent = ((Number) percentageObj).doubleValue();
                } else if (percentageObj != null) {
                    try {
                        percentageOfCurrentToItsParent = Double.parseDouble(percentageObj.toString());
                    } catch (NumberFormatException e) {
                        log.warn("Node {}: 'percentage' field ({}) is not a valid number while attempting to use as primary/fallback.", nodeId, percentageObj);
                    }
                }
            }
        }

        if (percentageOfCurrentToItsParent == null) {
            log.error("Critical: Unable to determine parent-relative percentage for node: {}. Parent: {}. Tried ruleType: '{}', then 'percentage'. Defaulting link's contribution to 0.", nodeId, parentId, ruleTypeToUse);
            percentageOfCurrentToItsParent = 0.0;
            logRuleUsed = "none (defaulted to 0.0)";
        }

        log.debug("Node {}: Using {} ({}) for parent-relative percentage based on ruleTypeToUse: '{}'.", nodeId, logRuleUsed, percentageOfCurrentToItsParent, ruleTypeToUse);

        double calculatedTopLevelPercentage = parentTopLevelPercentage * (percentageOfCurrentToItsParent / 100.0);
        memo.put(nodeId + "_" + ruleTypeToUse, calculatedTopLevelPercentage);
        return calculatedTopLevelPercentage;
    }

    /**
     * 生成规则编号
     * * @return 规则编号
     */
    private String generateRuleNo() {
        // 获取当前年月
        String yearMonth = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMM"));

        // 查询当前最大序号
        RuleConfig latestRule = ruleConfigMapper.selectLatestRuleByPrefix("RULE" + yearMonth);

        int sequence = 1;
        if (latestRule != null && latestRule.getRuleNo() != null) {
            // 提取序号部分, 例如 RULE202305001 -> 001
            if (latestRule.getRuleNo().length() > 10) { // 基本检查格式 "RULEYYYYMMSEQ"
                String sequenceStr = latestRule.getRuleNo().substring(10); // "RULE" (4) + YYYYMM (6) = 10
                try {
                    sequence = Integer.parseInt(sequenceStr) + 1;
                } catch (NumberFormatException e) {
                    log.warn("Could not parse sequence number from ruleNo: {}. Defaulting to 1.", latestRule.getRuleNo(), e);
                    sequence = 1; // 解析失败，使用默认值1
                }
            } else {
                log.warn("RuleNo {} does not match expected format for sequence extraction. Defaulting to 1.", latestRule.getRuleNo());
                sequence = 1; // 格式不符，使用默认值
            }
        }

        // 格式化序号为3位数字
        return String.format("RULE%s%03d", yearMonth, sequence);
    }
}
