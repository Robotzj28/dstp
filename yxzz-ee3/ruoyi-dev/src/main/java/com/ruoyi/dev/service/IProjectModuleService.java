package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.ProjectModule;
import java.util.List;
import java.util.Map;

/**
 * 项目模块Service接口
 * 提供模块的完整管理功能，包括自动创建和查重等
 */
public interface IProjectModuleService {
    
    /**
     * 获取项目模块列表
     * @param query 查询参数
     * @return 模块列表
     */
    List<ProjectModule> list(Map<String, Object> query);
    
    /**
     * 查询模块树
     * @param projectId 项目ID
     * @return 树结构
     */
    Map<String, Object> tree(Long projectId);

    /**
     * 导出模块树
     * @param projectId 项目ID
     * @return 导出结果
     */
    Object exportTree(Long projectId);

    /**
     * 新建模块
     * @param module 模块实体
     * @return 模块ID
     */
    Long create(ProjectModule module);

    /**
     * 查询模块详情
     * @param moduleId 模块ID
     * @return 模块详情
     */
    ProjectModule detail(Long moduleId);

    /**
     * 更新模块
     * @param module 模块实体
     * @return 影响行数
     */
    int update(ProjectModule module);

    /**
     * 删除模块
     * @param moduleId 模块ID
     * @return 影响行数
     */
    int remove(Long moduleId);
    
    /**
     * 根据名称查找或创建模块（自动创建逻辑）
     * @param projectId 项目ID
     * @param moduleName 模块名称
     * @return 模块实体
     */
    ProjectModule findOrCreateByName(Long projectId, String moduleName);
} 