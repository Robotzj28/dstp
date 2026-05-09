package com.ruoyi.web.controller.project;

import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.dev.service.project.IProjectResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 项目资源管理Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/resource")
public class ProjectResourceController extends BaseController {
    
    @Autowired
    private IProjectResourceService projectResourceService;

    /**
     * 获取项目人力资源配置清单
     */
    @RequiresPermissions("project:resource:list")
    @GetMapping("/list/{applicationId}")
    public AjaxResult getResourceList(@PathVariable("applicationId") Long applicationId) {
        return success(projectResourceService.getResourceListByApplicationId(applicationId));
    }
}