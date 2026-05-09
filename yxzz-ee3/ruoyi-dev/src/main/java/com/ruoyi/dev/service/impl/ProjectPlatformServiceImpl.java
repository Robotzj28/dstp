package com.ruoyi.dev.service.impl;

import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.dev.domain.ProjectPlatform;
import com.ruoyi.dev.mapper.ProjectPlatformMapper;
import com.ruoyi.dev.service.IProjectPlatformService;
import com.ruoyi.dev.utils.BaseServiceUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 项目端Service业务层处理
 */
@Service
public class ProjectPlatformServiceImpl implements IProjectPlatformService {

    @Autowired
    private ProjectPlatformMapper platformMapper;

    @Override
    public List<ProjectPlatform> list(Map<String, Object> query) {
        // 验证必要参数
        BaseServiceUtils.requireNonNull(query.get("projectId"), "项目ID不能为空");
        return platformMapper.selectProjectPlatformList(query);
    }

    @Override
    public Long create(ProjectPlatform platform) {
        // 参数验证
        BaseServiceUtils.requireNonNull(platform.getProjectId(), "项目ID不能为空");
        BaseServiceUtils.requireNonEmpty(platform.getPlatformName(), "端名称不能为空");

        // 检查重复
        ProjectPlatform existing = platformMapper.selectByProjectIdAndName(
            platform.getProjectId(), platform.getPlatformName());
        if (existing != null) {
            throw new RuntimeException("端名称已存在");
        }

        // 设置默认值
        platform.setDelFlag("0");
        if (platform.getSortOrder() == null) {
            Integer maxSortOrder = platformMapper.selectMaxSortOrderByProjectId(platform.getProjectId());
            platform.setSortOrder(maxSortOrder + 1);
        }

        // 设置创建信息
        platform.setCreateBy(SecurityUtils.getNickName());
        platform.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
        platform.setCreateTime(DateUtils.getNowDate());

        platformMapper.insertProjectPlatform(platform);
        return platform.getId();
    }

    @Override
    public ProjectPlatform detail(Long id) {
        BaseServiceUtils.requireNonNull(id, "端ID不能为空");
        ProjectPlatform platform = platformMapper.selectProjectPlatformById(id);
        if (platform == null) {
            throw new RuntimeException("项目端不存在");
        }
        return platform;
    }

    @Override
    public int update(ProjectPlatform platform) {
        BaseServiceUtils.requireNonNull(platform.getId(), "端ID不能为空");

        // 检查记录是否存在
        ProjectPlatform existing = platformMapper.selectProjectPlatformById(platform.getId());
        if (existing == null) {
            throw new RuntimeException("项目端不存在");
        }

        // 设置更新信息
        platform.setUpdateBy(SecurityUtils.getNickName());
        platform.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        platform.setUpdateTime(DateUtils.getNowDate());

        return platformMapper.updateProjectPlatform(platform);
    }

    @Override
    public int remove(Long id) {
        BaseServiceUtils.requireNonNull(id, "端ID不能为空");
        
        ProjectPlatform platform = platformMapper.selectProjectPlatformById(id);
        if (platform == null) {
            throw new RuntimeException("项目端不存在");
        }

        // TODO: 检查是否有关联的模块和功能，决定是否允许删除

        return platformMapper.deleteProjectPlatformById(id);
    }

    @Override
    public ProjectPlatform findOrCreateByName(Long projectId, String platformName) {
        BaseServiceUtils.requireNonNull(projectId, "项目ID不能为空");
        BaseServiceUtils.requireNonEmpty(platformName, "端名称不能为空");

        // 先查找是否存在
        ProjectPlatform platform = platformMapper.selectByProjectIdAndName(projectId, platformName);
        if (platform != null) {
            return platform;
        }

        // 不存在则创建
        platform = new ProjectPlatform();
        platform.setProjectId(projectId);
        platform.setPlatformName(platformName);
        platform.setPlatformCode(platformName.toLowerCase().replace("端", "_platform"));
        platform.setDescription("自动创建的" + platformName);
        
        create(platform);
        return platform;
    }
}
