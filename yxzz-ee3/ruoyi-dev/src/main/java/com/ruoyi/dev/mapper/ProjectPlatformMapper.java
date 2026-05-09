package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectPlatform;
import java.util.List;
import java.util.Map;

/**
 * 项目端Mapper接口
 */
public interface ProjectPlatformMapper {
    /**
     * 查询项目端列表
     */
    List<ProjectPlatform> selectProjectPlatformList(Map<String, Object> query);

    /**
     * 根据ID查询项目端
     */
    ProjectPlatform selectProjectPlatformById(Long id);

    /**
     * 根据项目ID和端名称查询
     */
    ProjectPlatform selectByProjectIdAndName(Long projectId, String platformName);

    /**
     * 新增项目端
     */
    int insertProjectPlatform(ProjectPlatform projectPlatform);

    /**
     * 修改项目端
     */
    int updateProjectPlatform(ProjectPlatform projectPlatform);

    /**
     * 删除项目端
     */
    int deleteProjectPlatformById(Long id);

    /**
     * 批量删除项目端
     */
    int deleteProjectPlatformByIds(Long[] ids);

    /**
     * 获取项目下端的最大排序号
     */
    Integer selectMaxSortOrderByProjectId(Long projectId);
}
