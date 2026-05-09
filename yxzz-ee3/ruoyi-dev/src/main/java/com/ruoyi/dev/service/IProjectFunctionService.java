package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.ProjectFunction;
import java.util.List;
import java.util.Map;

/**
 * 项目功能Service接口
 * 根据API文档实现完整的功能清单管理，包括自动创建端、模块、菜单等功能
 */
public interface IProjectFunctionService {
    
    // ========== 核心CRUD接口 ==========
    
    /**
     * 获取功能清单列表
     * @param projectFunction 查询条件（projectId必填，支持多维度筛选）
     * @return 功能清单列表
     */
    List<ProjectFunction> list(ProjectFunction projectFunction);
    
    /**
     * 获取功能清单树形结构
     * @param projectFunction 查询条件（projectId必填，支持多维度筛选）
     * @return 树形结构数据
     */
    Map<String, Object> tree(ProjectFunction projectFunction);


    /**
     * 获取功能项详情
     * @param functionId 功能项ID
     * @return 功能项详情
     */
    ProjectFunction detail(Long functionId);


    /**
     * 删除功能项
     * @param functionId 功能项ID
     * @return 影响行数
     */
    int remove(Long functionId);
    

    /**
     * 批量删除功能项
     * @param request 批量删除请求参数
     * @return 批量删除结果
     */
    Map<String, Object> batchDelete(Map<String, Object> request);
    
    /**
     * 批量更新状态
     * @param request 批量更新状态请求参数
     * @return 批量更新结果
     */
    Map<String, Object> batchUpdateStatus(Map<String, Object> request);
    
    // ========== 导入导出接口 ==========
    
    /**
     * 导出功能清单
     * @param request 导出请求参数
     * @return 导出结果（下载链接等）
     */
    Map<String, Object> export(Map<String, Object> request);
    
    /**
     * 导入功能清单
     * @param request 导入请求参数
     * @return 导入结果
     */
    Map<String, Object> importData(Map<String, Object> request);
    
    // ========== 统计接口 ==========
    
    /**
     * 获取功能统计数据
     * @param projectId 项目ID
     * @return 统计数据
     */
    Map<String, Object> statistics(Long projectId);
    
    // ========== 兼容性接口（保持向后兼容） ==========

    /**
     * 新建功能节点（兼容旧接口）
     * @param function 节点实体
     * @return 节点ID
     */
    Long create(ProjectFunction function);

    /**
     * 更新功能节点（兼容旧接口）
     * @param function 节点实体
     * @return 影响行数
     */
    int update(ProjectFunction function);

    /**
     * 批量创建功能节点（兼容旧接口）
     * @param functions 节点列表
     * @return 成功条数
     */
    int batchCreate(List<ProjectFunction> functions);

    /**
     * AI生成功能结构
     * @param request 生成参数
     * @return 生成结果
     */
    Map<String, Object> aiGenerate(Map<String, Object> request);
} 