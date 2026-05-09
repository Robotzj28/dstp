package com.ruoyi.web.controller.dev;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectModule;
import com.ruoyi.dev.service.IProjectModuleService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

/**
 * 项目模块Controller
 *
 * 提供模块树查询、导出、创建、详情、更新、删除接口
 */
@RestController
@RequestMapping("/api/project-modules")
public class ProjectModuleController extends BaseController {

    @Autowired
    private IProjectModuleService moduleService;

    /**
     * 获取项目模块列表
     */
    @GetMapping("/list")
    public AjaxResult list(@RequestParam Map<String, Object> query) {
        return AjaxResult.success(moduleService.list(query));
    }

    /**
     * 获取项目模块树
     */
    @GetMapping("/tree")
    public AjaxResult tree(@RequestParam("projectId") Long projectId) {
        return AjaxResult.success(moduleService.tree(projectId));
    }


    /**
     * 获取项目模块详情
     */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("moduleId") Long moduleId) {
        return AjaxResult.success(moduleService.detail(moduleId));
    }


    /**
     * 创建项目模块
     */
    @Log(title = "项目模块", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody ProjectModule body) {
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("id", moduleService.create(body));
        return AjaxResult.success(data);
    }

    /**
     * 更新项目模块
     */
    @Log(title = "项目模块", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody ProjectModule body) {
        moduleService.update(body);
        return AjaxResult.success();
    }

    /**
     * 删除项目模块
     */
    @Log(title = "项目模块", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestParam("moduleId") Long moduleId) {
        moduleService.remove(moduleId);
        return AjaxResult.success();
    }

}