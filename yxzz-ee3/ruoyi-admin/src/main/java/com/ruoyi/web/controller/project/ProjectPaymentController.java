package com.ruoyi.web.controller.project;



import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectPaymentInfo;
import com.ruoyi.dev.service.project.IProjectPaymentInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 项目回款条件Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/payment")
public class ProjectPaymentController extends BaseController {
    
    @Autowired
    private IProjectPaymentInfoService projectPaymentInfoService;

    /**
     * 获取项目回款条件信息
     */
    @RequiresPermissions("project:payment:info")
    @GetMapping("/info/{applicationId}")
    public AjaxResult getInfo(@PathVariable("applicationId") Long applicationId) {
        return success(projectPaymentInfoService.getPaymentInfoByApplicationId(applicationId));
    }

    /**
     * 保存项目回款条件信息
     */
    @RequiresPermissions("project:payment:save")
    @Log(title = "项目回款条件", businessType = BusinessType.UPDATE)
    @PostMapping("/save")
    public AjaxResult save(@RequestBody ProjectPaymentInfo paymentInfo) {
        return success(projectPaymentInfoService.saveOrUpdatePaymentInfo(paymentInfo));
    }
}