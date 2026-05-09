package com.ruoyi.web.controller.project;


import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectWorkItemHistory;
import com.ruoyi.dev.service.project.IProjectWorkItemHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 项目工作项历史记录Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/workitem/history")
public class ProjectWorkItemHistoryController extends BaseController {
    
    @Autowired
    private IProjectWorkItemHistoryService historyService;


    /**
     * 获取立项申请关联的工作项历史记录
     */
    @RequiresPermissions("project:workitem:query")
    @GetMapping(value = "/application/{applicationId}")
    public AjaxResult getByApplicationId(@PathVariable("applicationId") Long applicationId) {
        return success(historyService.selectHistoryByApplicationId(applicationId));
    }

    /**
     * 获取评估批次关联的工作项历史记录
     */
    @RequiresPermissions("project:workitem:query")
    @GetMapping(value = "/batch/{batchNo}")
    public AjaxResult getByBatchNo(@PathVariable("batchNo") String batchNo) {
        return success(historyService.selectHistoryByBatchNo(batchNo));
    }

    /**
     * 新增项目工作项历史
     */
    @RequiresPermissions("project:workitem:add")
    @Log(title = "项目工作项历史", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProjectWorkItemHistory history) {
        return toAjax(historyService.insertHistory(history));
    }

    /**
     * 批量新增项目工作项历史
     */
    @RequiresPermissions("project:workitem:add")
    @Log(title = "项目工作项历史批量添加", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult batchAdd(@RequestBody List<ProjectWorkItemHistory> histories) {
        return toAjax(historyService.batchInsertHistory(histories));
    }

    /**
     * 修改项目工作项历史
     */
    @RequiresPermissions("project:workitem:edit")
    @Log(title = "项目工作项历史", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult update(@RequestBody ProjectWorkItemHistory history) {
        return toAjax(historyService.updateById(history));
    }

    /**
     * 删除项目工作项历史
     */
    @RequiresPermissions("project:workitem:remove")
    @Log(title = "项目工作项历史", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(historyService.deleteHistoryByIds(ids));
    }


}