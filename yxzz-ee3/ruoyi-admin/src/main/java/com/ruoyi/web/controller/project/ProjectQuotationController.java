package com.ruoyi.web.controller.project;


import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectQuotation;
import com.ruoyi.dev.service.project.IProjectQuotationService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



/**
 * 项目报价单Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/quotation")
public class ProjectQuotationController extends BaseController {
    
    @Autowired
    private IProjectQuotationService projectQuotationService;

    /**
     * 获取项目报价单列表
     */
    @RequiresPermissions("project:quotation:list")
    @GetMapping("/list/{applicationId}")
    public AjaxResult getList(@PathVariable("applicationId") Long applicationId) {
        return success(projectQuotationService.getQuotationListByApplicationId(applicationId));
    }
    
    /**
     * 获取项目报价单详情
     */
    @RequiresPermissions("project:quotation:query")
    @GetMapping("/{quotationId}")
    public AjaxResult getInfo(@PathVariable("quotationId") Long quotationId) {
        return success(projectQuotationService.getQuotationById(quotationId));
    }
    
    /**
     * 创建报价单
     */
    @RequiresPermissions("project:quotation:add")
    @Log(title = "项目报价单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProjectQuotation quotation) {
        return success(projectQuotationService.createQuotation(quotation));
    }
    
    /**
     * 更新报价单
     */
    @RequiresPermissions("project:quotation:edit")
    @Log(title = "项目报价单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult update(@RequestBody ProjectQuotation quotation) {
        return success(projectQuotationService.updateQuotation(quotation));
    }
    
    /**
     * 导出报价单
     */
    @RequiresPermissions("project:quotation:export")
    @GetMapping("/export/{id}")
    public void export(HttpServletResponse response, @PathVariable("id") Long id,
                       @RequestParam(value = "format", defaultValue = "excel") String format) {
        projectQuotationService.exportQuotation(response, id, format);
    }
}