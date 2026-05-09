package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.ProjectPlatform;
import java.util.List;
import java.util.Map;

/**
 * 项目端Service接口
 */
public interface IProjectPlatformService {
    /**
     * 查询项目端列表
     */
    List<ProjectPlatform> list(Map<String, Object> query);

    /**
     * 创建项目端
     */
    Long create(ProjectPlatform platform);

    /**
     * 获取项目端详情
     */
    ProjectPlatform detail(Long id);

    /**
     * 更新项目端
     */
    int update(ProjectPlatform platform);

    /**
     * 删除项目端
     */
    int remove(Long id);

    /**
     * 根据项目ID和端名称查找或创建端
     */
    ProjectPlatform findOrCreateByName(Long projectId, String platformName);
}
