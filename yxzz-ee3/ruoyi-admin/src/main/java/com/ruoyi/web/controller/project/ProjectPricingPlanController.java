package com.ruoyi.web.controller.project;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;

import com.ruoyi.dev.domain.ProjectPricingPlan;
import com.ruoyi.dev.service.project.IProjectPricingPlanService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 项目报价计划Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/pricing-plan")
public class ProjectPricingPlanController extends BaseController {
    
    private static final Logger logger = LoggerFactory.getLogger(ProjectPricingPlanController.class);
    
    @Autowired
    private IProjectPricingPlanService projectPricingPlanService;
    

    /**
     * 根据立项申请ID获取项目报价计划列表
     */
    @RequiresPermissions("project:pricing:list")
    @GetMapping("/list-by-application/{applicationId}")
    public AjaxResult listByApplicationId(@PathVariable("applicationId") Long applicationId) {
        List<ProjectPricingPlan> list = projectPricingPlanService.getPricingPlansByApplicationId(applicationId);
        return success(list);
    }

    /**
     * 批量修改项目报价计划
     */
    @RequiresPermissions("project:pricing:edit")
    @Log(title = "批量修改项目报价计划", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult batchUpdate(@RequestBody List<ProjectPricingPlan> pricingPlans) {
        return toAjax(projectPricingPlanService.batchUpdatePricingPlan(pricingPlans));
    }
    
    /**
     * 导出项目报价计划
     */
    @RequiresPermissions("project:pricing:export")
    @Log(title = "项目报价计划", businessType = BusinessType.EXPORT)
    @GetMapping("/export/{applicationId}")
    // TODO zj 11 导出功能完善（待联调确认）
    public void export(HttpServletResponse response, @PathVariable("applicationId") Long applicationId) {
        try {
            // 验证参数
            if (applicationId == null || applicationId <= 0) {
                logger.error("导出项目报价计划失败：立项申请ID无效");
                return;
            }
            
            // 获取数据
            List<ProjectPricingPlan> list = projectPricingPlanService.getPricingPlansByApplicationId(applicationId);
            
            // 如果没有数据，记录日志并返回
            if (list == null || list.isEmpty()) {
                logger.info("导出项目报价计划：未找到对应数据");
                return;
            }
            
            // 执行导出
            ExcelUtil<ProjectPricingPlan> util = new ExcelUtil<ProjectPricingPlan>(ProjectPricingPlan.class);
            util.exportExcel(response, list, "项目报价计划数据");
            
        } catch (Exception e) {
            logger.error("导出项目报价计划失败", e);
        }
    }
}