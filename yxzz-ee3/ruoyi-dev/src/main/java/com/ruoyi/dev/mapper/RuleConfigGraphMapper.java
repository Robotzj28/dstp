package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.RuleConfigGraph;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 资金池规则节点配置Mapper接口
 * 
 * @author yxzz
 */
@Mapper
public interface RuleConfigGraphMapper {

    /**
     * 根据规则ID查询节点配置
     *
     * @param ruleId 规则ID
     * @return 节点配置信息
     */
    RuleConfigGraph selectByRuleId(@Param("ruleId") Long ruleId);

    /**
     * 根据ID查询资金池规则节点配置
     * 
     * @param id 资金池规则节点配置ID
     * @return 资金池规则节点配置
     */
    public RuleConfigGraph selectById(Long id);

    /**
     * 新增资金池规则节点配置
     * 
     * @param ruleConfigGraph 资金池规则节点配置
     * @return 结果
     */
    public int insert(RuleConfigGraph ruleConfigGraph);

    /**
     * 修改资金池规则节点配置
     * 
     * @param ruleConfigGraph 资金池规则节点配置
     * @return 结果
     */
    public int updateById(RuleConfigGraph ruleConfigGraph);

    /**
     * 根据规则ID删除节点配置
     *
     * @param ruleId 规则ID
     * @return 结果
     */
    public int deleteByRuleId(@Param("ruleId") Long ruleId);

    /**
     * 删除资金池规则节点配置
     * 
     * @param id 资金池规则节点配置ID
     * @return 结果
     */
    public int deleteById(Long id);
}