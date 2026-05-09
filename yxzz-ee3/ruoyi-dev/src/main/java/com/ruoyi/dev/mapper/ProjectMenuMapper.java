package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectMenu;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 项目菜单 Mapper接口
 */
public interface ProjectMenuMapper {
    
    /**
     * 根据ID查询菜单
     */
    ProjectMenu selectProjectMenuById(Long id);
    
    /**
     * 查询菜单列表（基础查询）
     */
    List<ProjectMenu> selectProjectMenuList(ProjectMenu menu);
    
    /**
     * 查询菜单列表（带参数查询）
     */
    List<ProjectMenu> selectProjectMenuList(Map<String, Object> params);
    
    /**
     * 新增菜单
     */
    int insertProjectMenu(ProjectMenu menu);
    
    /**
     * 修改菜单
     */
    int updateProjectMenu(ProjectMenu menu);
    
    /**
     * 删除菜单
     */
    int deleteProjectMenuById(Long id);
    
    /**
     * 根据模块ID删除菜单
     */
    int deleteProjectMenuByModuleId(@Param("moduleId") Long moduleId);
    
    /**
     * 根据项目ID和菜单名称查询（用于查重）
     */
    ProjectMenu selectByModuleIdAndName(@Param("projectId") Long projectId, 
                                       @Param("menuName") String menuName);
    
    /**
     * 获取模块下最大排序号
     */
    Integer selectMaxSortOrderByModuleId(@Param("moduleId") Long moduleId);
} 