package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IProjectModuleService;
import com.ruoyi.dev.domain.ProjectModule;
import com.ruoyi.dev.mapper.ProjectModuleMapper;
import com.ruoyi.dev.utils.BaseServiceUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;

/**
 * 项目模块Service业务层处理
 * 提供项目模块的完整管理功能，包括自动创建和查重等
 */
@Service
public class ProjectModuleServiceImpl implements IProjectModuleService {
    
    @Autowired
    private ProjectModuleMapper moduleMapper;
    
    @Override
    public List<ProjectModule> list(Map<String, Object> query) {
        // 验证必要参数
        BaseServiceUtils.requireNonNull(query.get("projectId"), "项目ID不能为空");
        return moduleMapper.selectProjectModuleList(query);
    }

    @Override
    public Map<String, Object> tree(Long projectId) {
        BaseServiceUtils.requireNonNull(projectId, "项目ID不能为空");
        
        Map<String, Object> query = new HashMap<>();
        query.put("projectId", projectId);
        List<ProjectModule> allModules = list(query);
        
        Map<String, Object> result = new HashMap<>();
        result.put("projectId", projectId);
        result.put("modules", buildModuleList(allModules));
        return result;
    }
    
    /**
     * 导出项目模块树
     *
     * @param projectId 项目ID
     * @return 导出数据
     */
    @Override
    public Object exportTree(Long projectId) {
        return tree(projectId);
    }
    
    /**
     * 创建项目模块
     *
     * @param module 模块实体，需包含 projectId、name
     * @return 生成的主键ID
     */
    @Override
    public Long create(ProjectModule module) {
        if (module == null || module.getProjectId() == null) {
            throw new IllegalArgumentException("projectId is required");
        }
        if (isBlank(module.getModuleName())) {
            throw new IllegalArgumentException("name is required");
        }
        // 设置BaseEntity字段
        module.setCreateBy(SecurityUtils.getNickName());
        module.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
        module.setCreateTime(DateUtils.getNowDate());
        module.setDelFlag("0");
        moduleMapper.insertProjectModule(module);
        return module.getId();
    }
    

    /**
     * 构建模块列表
     *
     * @param modules 模块列表
     * @return 格式化的模块列表
     */
    private List<Map<String, Object>> buildModuleList(List<ProjectModule> modules) {
        List<Map<String, Object>> result = new ArrayList<>();
        if (modules == null || modules.isEmpty()) {
            return result;
        }
        
        for (ProjectModule module : modules) {
            Map<String, Object> node = new HashMap<>();
            node.put("id", module.getId());
            node.put("moduleName", module.getModuleName());
            node.put("moduleCode", module.getModuleCode());
            node.put("sortOrder", module.getSortOrder());
            node.put("createTime", module.getCreateTime());
            node.put("updateTime", module.getUpdateTime());
            result.add(node);
        }
        
        // 按排序字段排序
        result.sort((a, b) -> {
            Integer sortA = (Integer) a.get("sortOrder");
            Integer sortB = (Integer) b.get("sortOrder");
            if (sortA == null) sortA = 0;
            if (sortB == null) sortB = 0;
            return sortA.compareTo(sortB);
        });
        
        return result;
    }
    
    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
    
    @Override
    public ProjectModule detail(Long moduleId) {
        BaseServiceUtils.requireNonNull(moduleId, "模块ID不能为空");
        ProjectModule module = moduleMapper.selectProjectModuleById(moduleId);
        if (module == null) {
            throw new RuntimeException("项目模块不存在");
        }
        return module;
    }
    
    @Override
    public int update(ProjectModule module) {
        BaseServiceUtils.requireNonNull(module.getId(), "模块ID不能为空");
        
        // 检查记录是否存在
        ProjectModule existing = moduleMapper.selectProjectModuleById(module.getId());
        if (existing == null) {
            throw new RuntimeException("项目模块不存在");
        }

        // 设置更新信息
        module.setUpdateBy(SecurityUtils.getNickName());
        module.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        module.setUpdateTime(DateUtils.getNowDate());
        
        return moduleMapper.updateProjectModule(module);
    }
    
    @Override
    public int remove(Long moduleId) {
        BaseServiceUtils.requireNonNull(moduleId, "模块ID不能为空");
        
        ProjectModule module = moduleMapper.selectProjectModuleById(moduleId);
        if (module == null) {
            throw new RuntimeException("项目模块不存在");
        }
        
        // TODO: 检查是否有关联的菜单和功能，决定是否允许删除
        
        return moduleMapper.deleteProjectModuleById(moduleId);
    }
    
    @Override
    public ProjectModule findOrCreateByName(Long projectId, String moduleName) {
        BaseServiceUtils.requireNonNull(projectId, "项目ID不能为空");
        BaseServiceUtils.requireNonEmpty(moduleName, "模块名称不能为空");
        
        // 先查找是否存在
        ProjectModule module = moduleMapper.selectByPlatformIdAndName(projectId, moduleName);
        if (module != null) {
            return module;
        }
        
        // 不存在则创建
        module = new ProjectModule();
        module.setProjectId(projectId);
        module.setModuleName(moduleName);
        module.setModuleCode(moduleName.toLowerCase().replace(" ", "_"));
        module.setDescription("自动创建的" + moduleName + "模块");
        
        create(module);
        return module;
    }
} 