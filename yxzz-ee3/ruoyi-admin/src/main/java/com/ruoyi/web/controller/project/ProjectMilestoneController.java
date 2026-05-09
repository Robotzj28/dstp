package com.ruoyi.web.controller.project;


import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectMilestoneInfo;
import com.ruoyi.dev.service.project.IProjectMilestoneInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 项目进度计划Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/milestone")
public class ProjectMilestoneController extends BaseController {
    
    @Autowired
    private IProjectMilestoneInfoService projectMilestoneInfoService;

    /**
     * 获取项目进度计划信息
     */
    @RequiresPermissions("project:milestone:info")
    @GetMapping("/info/{applicationId}")
    public AjaxResult getInfo(@PathVariable("applicationId") Long applicationId) {
        return success(projectMilestoneInfoService.getMilestoneInfoByApplicationId(applicationId));
    }

    /**
     * 保存项目进度计划信息
     */
    @RequiresPermissions("project:milestone:save")
    @Log(title = "项目进度计划", businessType = BusinessType.UPDATE)
    @PostMapping("/save")
    public AjaxResult save(@RequestBody ProjectMilestoneInfo milestoneInfo) {
        return success(projectMilestoneInfoService.saveOrUpdateMilestoneInfo(milestoneInfo));
    }
}