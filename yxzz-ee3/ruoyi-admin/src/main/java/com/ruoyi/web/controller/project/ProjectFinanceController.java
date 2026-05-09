package com.ruoyi.web.controller.project;



import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.dev.service.project.IProjectFinanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 项目财务管理Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/finance")
public class ProjectFinanceController extends BaseController {
    
    @Autowired
    private IProjectFinanceService projectFinanceService;

    /**
     * 获取项目财务成本核算明细
     */
    @RequiresPermissions("project:finance:cost")
    @GetMapping("/cost/{applicationId}")
    public AjaxResult getCost(@PathVariable("applicationId") Long applicationId) {
        return success(projectFinanceService.getCostByApplicationId(applicationId));
    }
}