package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.Requirement;
import java.util.List;
import java.util.Map;

/**
 * 需求Service接口
 * 提供需求的分页查询、CRUD、AI生成与导入导出能力。
 */
public interface IRequirementService {
    /**
     * 分页查询需求
     * @param query 查询条件（项目、状态、优先级、关键词等）
     * @return 需求列表（分页由Controller层startPage()处理）
     */
    List<Requirement> page(Map<String, Object> query);

    /**
     * 新建需求
     * @param requirement 需求实体
     * @return 需求ID
     */
    Long create(Requirement requirement);

    /**
     * 查询需求详情
     * @param requirementId 需求ID
     * @return 需求详情
     */
    Requirement detail(Long requirementId);

    /**
     * 更新需求
     * @param requirement 需求实体
     * @return 影响行数
     */
    int update(Requirement requirement);

    /**
     * 删除需求
     * @param requirementId 需求ID
     * @return 影响行数
     */
    int remove(Long requirementId);

    /**
     * AI生成需求
     * @param request 生成请求（提示词、上下文等）
     * @return 生成结果
     */
    Map<String, Object> aiGenerate(Map<String, Object> request);

    /**
     * 导入需求数据
     * @param projectId 项目ID
     * @param fileMeta 文件元数据/文件句柄
     * @return 导入条数
     */
    int importData(Long projectId, Object fileMeta);

    /**
     * 导出需求数据
     * @param query 导出条件
     * @return 导出结果（字节或下载链接）
     */
    Object exportData(Map<String, Object> query);

    /**
     * 批量创建需求
     * @param projectId 项目ID
     * @param requirements 需求列表
     */
    void batchCreate(Long projectId, List<Requirement> requirements);
} 