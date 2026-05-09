package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.RuleConfig;

import java.util.List;

/**
 * 资金池规则配置Service接口
 * 
 * @author yxzz
 */
public interface IRuleConfigService {
    /**
     * 查询资金池规则配置列表
     * 
     * @param ruleConfig 资金池规则配置
     * @return 资金池规则配置集合
     */
    List<RuleConfig> selectRuleConfigList(RuleConfig ruleConfig);
    
    /**
     * 查询资金池规则配置详情
     * 
     * @param id 资金池规则配置ID
     * @return 资金池规则配置
     */
    RuleConfig selectRuleConfigById(Long id);
    
    /**
     * 新增资金池规则配置
     * 
     * @param ruleConfig 资金池规则配置
     * @return 结果
     */
    int insertRuleConfig(RuleConfig ruleConfig);
    
    /**
     * 修改资金池规则配置
     * 
     * @param ruleConfig 资金池规则配置
     * @return 结果
     */
    int updateRuleConfig(RuleConfig ruleConfig);
    
    /**
     * 删除资金池规则配置
     * 
     * @param id 资金池规则配置ID
     * @return 结果
     */
    int deleteRuleConfigById(Long id);
    
    /**
     * 批量删除资金池规则配置
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteRuleConfigByIds(Long[] ids);
    
    /**
     * 切换资金池规则配置状态
     * 
     * @param id 资金池规则配置ID
     * @param status 状态
     * @return 结果
     */
    int changeStatus(Long id, Integer status);
    
    /**
     * 查看规则流程图
     *
     * @param id            资金池规则配置ID
     * @param ruleTypeToUse
     * @return 流程图数据
     */
    Object viewRuleGraph(Long id,String ruleTypeToUse);
}