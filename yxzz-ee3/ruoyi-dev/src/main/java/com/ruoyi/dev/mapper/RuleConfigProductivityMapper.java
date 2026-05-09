package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.RuleConfigProductivity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 资金池规则人均产值配置Mapper接口
 * 
 * @author yxzz
 */
@Mapper
public interface RuleConfigProductivityMapper {

    /**
     * 根据规则ID查询人均产值配置
     *
     * @param ruleId 规则ID
     * @return 人均产值配置信息
     */
    RuleConfigProductivity selectByRuleId(@Param("ruleId") Long ruleId);

    /**
     * 根据ID查询资金池规则人均产值配置
     *
     * @param id 主键ID
     * @return 资金池规则人均产值配置
     */
    RuleConfigProductivity selectById(Long id);

    /**
     * 查询资金池规则人均产值配置列表
     *
     * @param ruleConfigProductivity 资金池规则人均产值配置信息
     * @return 资金池规则人均产值配置集合
     */
    java.util.List<RuleConfigProductivity> selectList(RuleConfigProductivity ruleConfigProductivity);

    /**
     * 新增资金池规则人均产值配置
     *
     * @param ruleConfigProductivity 资金池规则人均产值配置信息
     * @return 结果
     */
    int insert(RuleConfigProductivity ruleConfigProductivity);

    /**
     * 修改资金池规则人均产值配置
     *
     * @param ruleConfigProductivity 资金池规则人均产值配置信息
     * @return 结果
     */
    int updateById(RuleConfigProductivity ruleConfigProductivity);

    /**
     * 根据规则ID删除人均产值配置
     *
     * @param ruleId 规则ID
     * @return 结果
     */
    int deleteByRuleId(@Param("ruleId") Long ruleId);

    /**
     * 删除资金池规则人均产值配置
     *
     * @param id 主键ID
     * @return 结果
     */
    int deleteById(Long id);
}