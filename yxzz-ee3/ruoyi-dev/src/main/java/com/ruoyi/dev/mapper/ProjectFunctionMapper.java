package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectFunction;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 项目功能 Mapper接口
 */
public interface ProjectFunctionMapper {
    
    // ========== 基础CRUD方法 ==========
    
    /**
     * 根据ID查询功能项
     */
    ProjectFunction selectProjectFunctionById(Long id);

    /**
     * 查询功能项列表（基础查询）
     */
    List<ProjectFunction> selectProjectFunctionList(ProjectFunction function);
    
    /**
     * 查询功能项列表（带参数查询）
     */
    List<ProjectFunction> selectProjectFunctionList(Map<String, Object> params);

    /**
     * 查询功能项列表（带参数和条件）
     */
    List<ProjectFunction> selectProjectFunctionListWithParams(@Param("function") ProjectFunction function,
                                                             @Param("params") Map<String, Object> params);

    /**
     * 新增功能项
     */
    int insertProjectFunction(ProjectFunction function);

    /**
     * 修改功能项
     */
    int updateProjectFunction(ProjectFunction function);

    /**
     * 删除功能项
     */
    int deleteProjectFunctionById(Long id);

    /**
     * 批量删除功能项
     */
    int deleteProjectFunctionByIds(Long[] ids);
    
    // ========== 统计查询方法 ==========
    
    /**
     * 统计项目下功能项总数
     */
    Integer countByProjectId(@Param("projectId") Long projectId);
    
    /**
     * 根据条件统计功能项数量
     */
    Integer countByCondition(Map<String, Object> params);
    
    /**
     * 统计项目下不同模块数量
     */
    Integer countDistinctModulesByProjectId(@Param("projectId") Long projectId);
    
    // ========== 序号和排序相关方法 ==========
    
    /**
     * 获取项目下最大序号
     */
    Integer selectMaxSequenceByProjectId(@Param("projectId") Long projectId);
    
    /**
     * 获取菜单下最大排序号
     */
    Integer selectMaxSortOrderByMenuId(@Param("menuId") Long menuId);
    
    /**
     * 获取项目下最大排序号
     */
    Integer selectMaxSortOrderByProjectId(@Param("projectId") Long projectId);

    /**
     * 更新排序号
     */
    int updateSortOrder(@Param("id") Long id, @Param("sortOrder") Integer sortOrder);
    
    // ========== 查重和验证方法 ==========
    
    /**
     * 根据项目ID和功能名称查询（用于查重）
     */
    ProjectFunction selectByProjectIdAndName(@Param("projectId") Long projectId, 
                                           @Param("functionName") String functionName);
    
    /**
     * 根据功能编码查询（用于查重）
     */
    ProjectFunction selectByFunctionCode(@Param("functionCode") String functionCode);
} 