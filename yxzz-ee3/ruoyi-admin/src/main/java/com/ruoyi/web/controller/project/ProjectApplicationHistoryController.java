package com.ruoyi.web.controller.project;



import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectApplicationHistory;
import com.ruoyi.dev.service.project.IProjectApplicationHistoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 立项申请历史记录Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/application/history")
public class ProjectApplicationHistoryController extends BaseController {
    
    @Autowired
    private IProjectApplicationHistoryService historyService;

    /**
     * 获取原立项申请最新的历史记录
     */
    @RequiresPermissions("project:application:query")
    @GetMapping(value = "/latest/{originalId}")
    public AjaxResult getLatestHistory(@PathVariable("originalId") Long originalId) {
        return success(historyService.selectLatestByOriginalId(originalId));
    }

    /**
     * 新增立项申请历史
     */
    @RequiresPermissions("project:application:add")
    @Log(title = "立项申请历史", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProjectApplicationHistory history) {
        return toAjax(historyService.insertHistory(history));
    }

    /**
     * 修改立项申请历史
     */
    @RequiresPermissions("project:application:edit")
    @Log(title = "立项申请历史", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult update(@RequestBody ProjectApplicationHistory history) {
        return toAjax(historyService.updateById(history));
    }

    /**
     * 删除立项申请历史
     */
    @RequiresPermissions("project:application:remove")
    @Log(title = "立项申请历史", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(historyService.deleteHistoryByIds(ids));
    }
} 