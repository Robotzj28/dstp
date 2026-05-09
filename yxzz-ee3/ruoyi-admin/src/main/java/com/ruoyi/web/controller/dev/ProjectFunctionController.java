package com.ruoyi.web.controller.dev;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectFunction;
import com.ruoyi.dev.service.IProjectFunctionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.util.Map;

/**
 * 项目功能管理Controller
 * 根据API文档实现功能清单的完整接口
 */
@RestController
@RequestMapping("/api/project-functions")
public class ProjectFunctionController extends BaseController {

    @Autowired
    private IProjectFunctionService functionService;

    /**
     * 功能列表
     */
    @GetMapping("/list")
    public TableDataInfo list(ProjectFunction projectFunction) {
        startPage();
        List<ProjectFunction> list = functionService.list(projectFunction);
        return getDataTable(list);
    }

    /**
     * 创建功能
     */
    @Log(title = "项目功能", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody ProjectFunction body) {
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("id", functionService.create(body));
        return AjaxResult.success(data);
    }

    /**
     * 功能详情
     */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("functionId") Long functionId) {
        return AjaxResult.success(functionService.detail(functionId));
    }

    /**
     * 更新功能
     */
    @Log(title = "项目功能", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody ProjectFunction body) {
        return toAjax(functionService.update(body));
    }

    /**
     * 删除功能
     */
    @Log(title = "项目功能", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestParam("functionId") Long functionId) {
        return toAjax(functionService.remove(functionId));
    }

    /**
     * 批量创建功能
     */
    @Log(title = "项目功能-批量创建", businessType = BusinessType.INSERT)
    @PostMapping("/batch-create")
    public AjaxResult batchCreate(@RequestBody List<ProjectFunction> functions) {
        if (functions == null || functions.isEmpty()) {
            return AjaxResult.error("功能列表不能为空");
        }
        
        try {
            return toAjax(functionService.batchCreate(functions));
        } catch (IllegalArgumentException e) {
            return AjaxResult.error(e.getMessage());
        } catch (RuntimeException e) {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 获取功能清单（树形）
     */
    @GetMapping("/tree")
    public AjaxResult tree(ProjectFunction projectFunction) {
        return AjaxResult.success(functionService.tree(projectFunction));
    }

    /**
     * 导出功能清单
     */
    @Log(title = "功能清单导出", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public AjaxResult export(@RequestBody Map<String, Object> request) {
        return AjaxResult.success(functionService.export(request));
    }

    /**
     * 功能统计数据
     */
    @GetMapping("/statistics")
    public AjaxResult statistics(@RequestParam("projectId") Long projectId) {
        return AjaxResult.success(functionService.statistics(projectId));
    }

    /**
     * 批量删除功能项
     */
    @Log(title = "功能清单批量删除", businessType = BusinessType.DELETE)
    @DeleteMapping("/batch-delete")
    public AjaxResult batchDelete(@RequestBody Map<String, Object> request) {
        return AjaxResult.success(functionService.batchDelete(request));
    }

    /**
     * 批量更新状态
     */
    @Log(title = "功能清单批量状态更新", businessType = BusinessType.UPDATE)
    @PutMapping("/batch-update-status")
    public AjaxResult batchUpdateStatus(@RequestBody Map<String, Object> request) {
        return AjaxResult.success(functionService.batchUpdateStatus(request));
    }

    /**
     * AI 生成功能
     */
    @Log(title = "项目功能-AI生成", businessType = BusinessType.OTHER)
    @PostMapping("/ai-generate")
    public AjaxResult aiGenerate(@RequestBody Map<String, Object> request) {
        return AjaxResult.success(functionService.aiGenerate(request));
    }
}