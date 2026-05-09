package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.FunctionDiagram;
import java.util.List;
import java.util.Map;

/**
 * 功能结构图Service接口
 * 提供结构图的查询、CRUD、AI生成与数据保存能力。
 */
public interface IFunctionDiagramService {
    /**
     * 按条件查询结构图列表
     * @param query 查询条件（项目、分类、关键词等）
     * @return 列表
     */
    List<FunctionDiagram> list(Map<String, Object> query);

    /**
     * 新建结构图
     * @param diagram 结构图实体
     * @return 结构图ID
     */
    Long create(FunctionDiagram diagram);

    /**
     * 查询结构图详情
     * @param diagramId 结构图ID
     * @return 详情
     */
    FunctionDiagram detail(Long diagramId);

    /**
     * 更新结构图
     * @param diagram 结构图实体
     * @return 影响行数
     */
    int update(FunctionDiagram diagram);

    /**
     * 删除结构图
     * @param diagramId 结构图ID
     * @return 影响行数
     */
    int remove(Long diagramId);

    /**
     * AI生成结构内容
     * @param request 生成参数
     * @return 生成结果
     */
    Map<String, Object> aiGenerate(Map<String, Object> request);

    /**
     * 保存结构图数据（XML/SVG等）
     * @param diagramId 结构图ID
     * @param data 数据内容
     * @return 影响行数
     */
    int saveData(Long diagramId, Map<String, Object> data);
} 