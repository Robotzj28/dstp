package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.ProjectMenu;
import java.util.List;
import java.util.Map;

/**
 * 项目菜单Service接口
 * 提供菜单的完整管理功能，包括自动创建和查重等
 */
public interface IProjectMenuService {
    
    /**
     * 获取项目菜单列表
     * @param query 查询参数
     * @return 菜单列表
     */
    List<ProjectMenu> list(Map<String, Object> query);
    
    /**
     * 新建菜单
     * @param menu 菜单实体
     * @return 菜单ID
     */
    Long create(ProjectMenu menu);

    /**
     * 查询菜单详情
     * @param menuId 菜单ID
     * @return 菜单详情
     */
    ProjectMenu detail(Long menuId);

    /**
     * 更新菜单
     * @param menu 菜单实体
     * @return 影响行数
     */
    int update(ProjectMenu menu);

    /**
     * 删除菜单
     * @param menuId 菜单ID
     * @return 影响行数
     */
    int remove(Long menuId);
    
    /**
     * 根据名称查找或创建菜单（自动创建逻辑）
     * @param projectId 项目ID
     * @param platformId 端ID
     * @param moduleId 模块ID
     * @param menuName 菜单名称
     * @return 菜单实体
     */
    ProjectMenu findOrCreateByName(Long projectId, String menuName);
} 