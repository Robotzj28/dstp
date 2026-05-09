package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.RuleConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 资金池规则配置Mapper接口
 * 
 * @author yxzz
 */
@Mapper
public interface RuleConfigMapper {
    /**
     * 根据ID查询资金池规则配置
     *
     * @param id 资金池规则配置ID
     * @return 资金池规则配置
     */
    RuleConfig selectById(Long id);

    /**
     * 查询资金池规则配置列表
     *
     * @param ruleConfig 资金池规则配置
     * @return 资金池规则配置集合
     */
    List<RuleConfig> selectList(RuleConfig ruleConfig);

    /**
     * 根据规则编号前缀查询最新的规则配置
     *
     * @param prefix 规则编号前缀
     * @return 最新的规则配置
     */
    RuleConfig selectLatestRuleByPrefix(@Param("prefix") String prefix);

    /**
     * 新增资金池规则配置
     *
     * @param ruleConfig 资金池规则配置
     * @return 结果
     */
    int insert(RuleConfig ruleConfig);

    /**
     * 修改资金池规则配置
     *
     * @param ruleConfig 资金池规则配置
     * @return 结果
     */
    int updateById(RuleConfig ruleConfig);

    /**
     * 删除资金池规则配置
     *
     * @param id 资金池规则配置ID
     * @return 结果
     */
    int deleteById(Long id);
}