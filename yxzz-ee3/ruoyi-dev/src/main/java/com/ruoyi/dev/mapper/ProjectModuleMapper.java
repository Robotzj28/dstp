package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectModule;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface ProjectModuleMapper {
    /**
     * 查询项目模块列表
     */
    List<ProjectModule> selectProjectModuleList(Map<String, Object> query);

    /**
     * 根据ID查询项目模块
     */
    ProjectModule selectProjectModuleById(Long id);

    /**
     * 根据项目ID、端ID和模块名称查询
     */
    ProjectModule selectByProjectIdPlatformIdAndName(@Param("projectId") Long projectId, @Param("platformId") Long platformId, @Param("moduleName") String moduleName);
    
    /**
     * 根据项目ID和模块名称查询（用于查重）
     */
    ProjectModule selectByPlatformIdAndName(@Param("projectId") Long projectId, @Param("moduleName") String moduleName);

    /**
     * 新增项目模块
     */
    int insertProjectModule(ProjectModule module);

    /**
     * 修改项目模块
     */
    int updateProjectModule(ProjectModule module);

    /**
     * 删除项目模块
     */
    int deleteProjectModuleById(Long id);

    /**
     * 批量删除项目模块
     */
    int deleteProjectModuleByIds(Long[] ids);

    /**
     * 获取端下模块的最大排序号
     */
    Integer selectMaxSortOrderByPlatformId(Long platformId);
} 