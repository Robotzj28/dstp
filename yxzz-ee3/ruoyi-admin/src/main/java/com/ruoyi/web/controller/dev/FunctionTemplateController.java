package com.ruoyi.web.controller.dev;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.FunctionTemplate;
import com.ruoyi.dev.service.IFunctionTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 功能模板Controller
 * 根据API文档实现功能模板的查询和应用
 */
@RestController
@RequestMapping("/api/function-templates")
public class FunctionTemplateController extends BaseController {

    @Autowired
    private IFunctionTemplateService templateService;

    /**
     * 获取模板列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:function:template:list')")
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam Map<String, Object> query) {
        startPage();
        List<FunctionTemplate> list = templateService.list(query);
        return getDataTable(list);
    }

    /**
     * 应用模板
     */
    // @PreAuthorize("@ss.hasPermi('dev:function:template:apply')")
    @Log(title = "功能模板应用", businessType = BusinessType.OTHER)
    @PostMapping("/apply")
    public AjaxResult apply(@RequestBody Map<String, Object> request) {
        return AjaxResult.success(templateService.apply(request));
    }
}
