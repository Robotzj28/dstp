package com.ruoyi.web.controller.dev;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectMenu;
import com.ruoyi.dev.service.IProjectMenuService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

/**
 * 项目菜单Controller
 *
 * 提供项目菜单的创建、查询、更新、删除接口
 */
@RestController
@RequestMapping("/api/project-menus")
public class ProjectMenuController extends BaseController {

    @Autowired
    private IProjectMenuService menuService;

    /**
     * 获取项目菜单列表
     */
    @GetMapping("/list")
    public AjaxResult list(@RequestParam Map<String, Object> query) {
        return AjaxResult.success(menuService.list(query));
    }

    /**
     * 创建项目菜单
     */
    @Log(title = "项目菜单", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody ProjectMenu body) {
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("id", menuService.create(body));
        return AjaxResult.success(data);
    }

    /**
     * 获取菜单详情
     */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("menuId") Long menuId) {
        return AjaxResult.success(menuService.detail(menuId));
    }

    /**
     * 更新项目菜单
     */
    @Log(title = "项目菜单", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody ProjectMenu body) {
        return toAjax(menuService.update(body));
    }

    /**
     * 删除项目菜单
     */
    @Log(title = "项目菜单", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestParam("menuId") Long menuId) {
        return toAjax(menuService.remove(menuId));
    }
}