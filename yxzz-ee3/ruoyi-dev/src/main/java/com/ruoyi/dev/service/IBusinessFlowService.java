package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.BusinessFlow;
import java.util.List;
import java.util.Map;

/**
 * 业务流程图Service接口
 * 提供流程图的查询、CRUD、AI生成与数据保存能力。
 */
public interface IBusinessFlowService {
    /**
     * 按条件查询流程图列表
     * @param query 查询条件（项目、分类、关键词等）
     * @return 列表
     */
    List<BusinessFlow> list(Map<String, Object> query);

    /**
     * 新建流程图
     * @param flow 流程实体
     * @return 流程ID
     */
    Long create(BusinessFlow flow);

    /**
     * 查询流程图详情
     * @param flowId 流程ID
     * @return 详情
     */
    BusinessFlow detail(Long flowId);

    /**
     * 更新流程图
     * @param flow 流程实体
     * @return 影响行数
     */
    int update(BusinessFlow flow);

    /**
     * 删除流程图
     * @param flowId 流程ID
     * @return 影响行数
     */
    int remove(Long flowId);

    /**
     * AI生成流程内容
     * @param request 生成参数
     * @return 生成结果
     */
    Map<String, Object> aiGenerate(Map<String, Object> request);

    /**
     * 保存流程图数据（XML/SVG等）
     * @param flowId 流程ID
     * @param data 数据内容
     * @return 影响行数
     */
    int saveData(Long flowId, Map<String, Object> data);
} 