package com.ruoyi.web.controller.dev;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectPlatform;
import com.ruoyi.dev.service.IProjectPlatformService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 项目端管理Controller
 * 根据API文档实现项目端的CRUD操作
 */
@RestController
@RequestMapping("/api/project-platforms")
public class ProjectPlatformController extends BaseController {

    @Autowired
    private IProjectPlatformService platformService;

    /**
     * 获取项目端列表
     */
    @GetMapping("/list")
    public AjaxResult list(@RequestParam Map<String, Object> query) {
        List<ProjectPlatform> list = platformService.list(query);
        return AjaxResult.success(list);
    }

    /**
     * 获取项目端详情
     */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("platformId") Long platformId) {
        return AjaxResult.success(platformService.detail(platformId));
    }

    /**
     * 创建项目端
     */
    @Log(title = "项目端", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody ProjectPlatform platform) {
        Long id = platformService.create(platform);
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("id", id);
        data.put("platformName", platform.getPlatformName());
        return AjaxResult.success(data);
    }

    /**
     * 更新项目端
     */
    @Log(title = "项目端", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody ProjectPlatform platform) {
        return toAjax(platformService.update(platform));
    }

    /**
     * 删除项目端
     */
    @Log(title = "项目端", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestParam("platformId") Long platformId) {
        return toAjax(platformService.remove(platformId));
    }
}
