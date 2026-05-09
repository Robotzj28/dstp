package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IProjectMenuService;
import com.ruoyi.dev.domain.ProjectMenu;
import com.ruoyi.dev.mapper.ProjectMenuMapper;
import com.ruoyi.dev.utils.BaseServiceUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;

import java.util.List;
import java.util.Map;

/**
 * 项目菜单Service业务层处理
 * 提供项目菜单的完整管理功能，包括自动创建和查重等
 */
@Service
public class ProjectMenuServiceImpl implements IProjectMenuService {
    
    @Autowired
    private ProjectMenuMapper menuMapper;
    
    @Override
    public List<ProjectMenu> list(Map<String, Object> query) {
        // 验证必要参数
        BaseServiceUtils.requireNonNull(query.get("projectId"), "项目ID不能为空");
        return menuMapper.selectProjectMenuList(query);
    }
    
    @Override
    public Long create(ProjectMenu menu) {
        // 参数验证
        BaseServiceUtils.requireNonNull(menu, "菜单信息不能为空");
        BaseServiceUtils.requireNonNull(menu.getProjectId(), "项目ID不能为空");
        // 检查重复
        ProjectMenu existing = menuMapper.selectByModuleIdAndName(
            menu.getProjectId(), menu.getMenuName());
        if (existing != null) {
            throw new RuntimeException("菜单名称已存在");
        }
        
        // 设置默认值
        menu.setDelFlag("0");
        if (menu.getSortOrder() == null) {
            Integer maxSortOrder = menuMapper.selectMaxSortOrderByModuleId(menu.getModuleId());
            menu.setSortOrder(maxSortOrder + 1);
        }
        
        // 设置创建信息
        menu.setCreateBy(SecurityUtils.getNickName());
        menu.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
        menu.setCreateTime(DateUtils.getNowDate());
        
        menuMapper.insertProjectMenu(menu);
        return menu.getId();
    }

    @Override
    public ProjectMenu detail(Long menuId) {
        BaseServiceUtils.requireNonNull(menuId, "菜单ID不能为空");
        ProjectMenu menu = menuMapper.selectProjectMenuById(menuId);
        if (menu == null) {
            throw new RuntimeException("项目菜单不存在");
        }
        return menu;
    }

    @Override
    public int update(ProjectMenu menu) {
        BaseServiceUtils.requireNonNull(menu.getId(), "菜单ID不能为空");
        
        // 检查记录是否存在
        ProjectMenu existing = menuMapper.selectProjectMenuById(menu.getId());
        if (existing == null) {
            throw new RuntimeException("项目菜单不存在");
        }
        // 设置更新信息
        menu.setUpdateBy(SecurityUtils.getNickName());
        menu.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        menu.setUpdateTime(DateUtils.getNowDate());
        
        return menuMapper.updateProjectMenu(menu);
    }

    @Override
    public int remove(Long menuId) {
        BaseServiceUtils.requireNonNull(menuId, "菜单ID不能为空");
        
        ProjectMenu menu = menuMapper.selectProjectMenuById(menuId);
        if (menu == null) {
            throw new RuntimeException("项目菜单不存在");
        }
        
        // TODO: 检查是否有关联的功能，决定是否允许删除
        
        return menuMapper.deleteProjectMenuById(menuId);
    }
    
    @Override
    public ProjectMenu findOrCreateByName(Long projectId, String menuName) {
        BaseServiceUtils.requireNonNull(projectId, "项目ID不能为空");
        // 先查找是否存在
        ProjectMenu menu = menuMapper.selectByModuleIdAndName(projectId, menuName);
        if (menu != null) {
            return menu;
        }
        
        // 不存在则创建
        menu = new ProjectMenu();
        menu.setProjectId(projectId);
        menu.setMenuName(menuName);
        menu.setMenuCode(menuName.toLowerCase().replace(" ", "_"));
        menu.setDescription("自动创建的" + menuName + "菜单");
        
        create(menu);
        return menu;
    }
}