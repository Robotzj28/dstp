package com.ruoyi.web.controller.project;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;



import com.ruoyi.dev.domain.ProjectContractInfo;
import com.ruoyi.dev.service.project.IProjectContractInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 项目合同信息Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/contract")
public class ProjectContractController extends BaseController {
    
    @Autowired
    private IProjectContractInfoService projectContractInfoService;

    /**
     * 获取项目合同信息
     */
    @RequiresPermissions("project:contract:info")
    @GetMapping("/info/{applicationId}")
    public AjaxResult getInfo(@PathVariable("applicationId") Long applicationId) {
        return success(projectContractInfoService.getContractInfoByApplicationId(applicationId));
    }

    /**
     * 保存项目合同信息
     */
    @RequiresPermissions("project:contract:save")
    @Log(title = "项目合同信息", businessType = BusinessType.UPDATE)
    @PostMapping("/save")
    public AjaxResult save(@RequestBody ProjectContractInfo contractInfo) {
        return success(projectContractInfoService.saveOrUpdateContractInfo(contractInfo));
    }
    
    /**
     * 获取合同模板列表
     */
    @RequiresPermissions("project:contract:templates")
    @GetMapping("/templates")
    public AjaxResult getTemplates() {
        return success(projectContractInfoService.getContractTemplates());
    }
    
    /**
     * 删除合同文件关联
     */
    @RequiresPermissions("project:contract:file:delete")
    @Log(title = "合同文件", businessType = BusinessType.DELETE)
    @DeleteMapping("/file/{fileId}")
    public AjaxResult deleteFile(@PathVariable("fileId") String fileId) {
        return toAjax(projectContractInfoService.deleteContractFile(fileId));
    }
}