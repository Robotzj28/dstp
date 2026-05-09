package com.ruoyi.web.controller.project;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectTechnicalInfo;
import com.ruoyi.dev.service.project.IProjectTechnicalInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 项目技术要求Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/technical")
public class ProjectTechnicalController extends BaseController {
    
    @Autowired
    private IProjectTechnicalInfoService projectTechnicalInfoService;

    /**
     * 获取项目技术要求信息
     */
    @RequiresPermissions("project:technical:info")
    @GetMapping("/info/{applicationId}")
    public AjaxResult getInfo(@PathVariable("applicationId") Long applicationId) {
        return success(projectTechnicalInfoService.getTechnicalInfoByApplicationId(applicationId));
    }

    /**
     * 保存项目技术要求信息
     */
    @RequiresPermissions("project:technical:save")
    @Log(title = "项目技术要求", businessType = BusinessType.UPDATE)
    @PostMapping("/save")
    public AjaxResult save(@RequestBody ProjectTechnicalInfo technicalInfo) {
        return success(projectTechnicalInfoService.saveOrUpdateTechnicalInfo(technicalInfo));
    }
}