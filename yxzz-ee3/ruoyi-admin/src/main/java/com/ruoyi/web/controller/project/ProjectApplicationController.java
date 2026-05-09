package com.ruoyi.web.controller.project;


import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.dev.domain.ProjectApplication;
import com.ruoyi.dev.domain.ProjectBenefitAnalysis;
import com.ruoyi.dev.domain.dto.AssessmentCompletionDTO;
import com.ruoyi.dev.domain.dto.BenefitAnalysisUpdateDTO;
import com.ruoyi.dev.enums.ContractApplicationStatus;
import com.ruoyi.dev.enums.ContractRegistrationStatus;
import com.ruoyi.dev.enums.ProjectStage;
import com.ruoyi.dev.service.project.IProjectApplicationService;
import com.ruoyi.dev.service.project.IProjectBenefitAnalysisService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 立项申请管理Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/application")
public class ProjectApplicationController extends BaseController {
    
    @Autowired
    private IProjectApplicationService projectApplicationService;
    
    @Autowired
    private IProjectBenefitAnalysisService projectBenefitAnalysisService;
    

    /**
     * 获取立项申请列表
     * 
     * @param projectApplication 查询条件
     * @param stageStr 阶段参数：application(立项申请)、assessment(需求评估)、review(项目评审)、
     *              contractApplication(合同申请)、contractReview(合同评审)、contractRegistration(合同登记)
     * @param stageValue 阶段数值：1(立项申请)、2(需求评估)、3(项目评审)、4(合同申请)、5(合同评审)、6(合同登记)、
     *                   7(执行计划)、8(人力资源配置)、9(启动评审)
     *                   传入某个阶段数值将会查询该阶段及其之后所有阶段的数据
     * @return 分页数据
     */
    @RequiresPermissions("project:application:list")
    @GetMapping("/list")
    public TableDataInfo list(@ModelAttribute ProjectApplication projectApplication,
                              @RequestParam(required = false) String stageStr,
                              @RequestParam(required = false) Integer stageValue)
    {
        startPage();
        
        // 如果指定了数值阶段，则设置查询参数
        if (stageValue != null) {
            Map<String, Object> params = projectApplication.getParams() != null ?
                                       projectApplication.getParams() : new HashMap<>();
            params.put("minStage", stageValue); // 设置为最小阶段值，SQL中使用>=操作符
            projectApplication.setParams(params);
        }
        // 如果指定了旧版阶段参数，使用带阶段过滤的方法（兼容旧版）
        else if (stageStr != null && !stageStr.isEmpty()) {
            // 根据阶段设置查询条件
            Map<String, Object> params = projectApplication.getParams() != null ?
                                        projectApplication.getParams() : new HashMap<>();
                                        
            if ("application".equals(stageStr)) {
                // 立项申请阶段
                params.put("minStage", ProjectStage.PROJECT_APPLICATION.getCode());
            } else if ("assessment".equals(stageStr)) {
                // 需求评估阶段
                params.put("minStage", ProjectStage.REQUIREMENTS_ASSESSMENT.getCode());
            } else if ("review".equals(stageStr)) {
                // 项目评审阶段
                params.put("minStage", ProjectStage.PROJECT_REVIEW.getCode());
            } else if ("contractApplication".equals(stageStr)) {
                // 合同申请阶段
                params.put("minStage", ProjectStage.CONTRACT_APPLICATION.getCode());
            } else if ("contractReview".equals(stageStr)) {
                // 合同评审阶段
                params.put("minStage", ProjectStage.CONTRACT_REVIEW.getCode());
            } else if ("contractRegistration".equals(stageStr)) {
                // 合同登记阶段
                params.put("minStage", ProjectStage.CONTRACT_REGISTRATION.getCode());
            } else if ("executionPlan".equals(stageStr)) {
                // 执行计划阶段
                params.put("minStage", ProjectStage.EXECUTION_PLAN.getCode());
            } else if ("resourceAllocation".equals(stageStr)) {
                // 人力资源配置阶段
                params.put("minStage", ProjectStage.RESOURCE_ALLOCATION.getCode());
            } else if ("launchReview".equals(stageStr)) {
                // 启动评审阶段
                params.put("minStage", ProjectStage.LAUNCH_REVIEW.getCode());
            }
            
            projectApplication.setParams(params);
        }
        
        // 查询列表
        List<ProjectApplication> list = projectApplicationService.listApplications(projectApplication);
        return getDataTable(list);
    }

    /**
     * 导出立项申请列表
     */
    @RequiresPermissions("project:application:export")
    @Log(title = "立项申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProjectApplication projectApplication) {
        List<ProjectApplication> list = projectApplicationService.listApplications(projectApplication);
        ExcelUtil<ProjectApplication> util = new ExcelUtil<>(ProjectApplication.class);
        util.exportExcel(response, list, "立项申请数据");
    }

    /**
     * 获取立项申请详细信息
     */
    @RequiresPermissions("project:application:query")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(projectApplicationService.getApplicationById(id));
    }

    /**
     * 新增/修改立项申请
     */
    @RequiresPermissions("project:application:add")
    @Log(title = "立项申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProjectApplication projectApplication) {
        Long id = null;
        boolean result = false;
        
        if (projectApplication.getId() != null) {
            // 修改
            result = projectApplicationService.updateApplication(projectApplication);
            id = projectApplication.getId();
        } else {
            // 新增
            id = projectApplicationService.insertApplication(projectApplication);
            result = (id != null);
        }
        
        if (result) {
            Map<String, Object> data = new HashMap<>();
            data.put("id", id);
            return success(data);
        } else {
            return error("操作失败");
        }
    }

    /**
     * 删除立项申请
     */
    @RequiresPermissions("project:application:remove")
    @Log(title = "立项申请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult remove(@PathVariable Long id) {
        return toAjax(projectApplicationService.deleteApplication(id));
    }

    /**
     * 提交立项申请
     */
    @RequiresPermissions("project:application:submit")
    @Log(title = "立项申请", businessType = BusinessType.UPDATE)
    @PostMapping("/submit/{id}")
    public AjaxResult submit(@PathVariable("id") Long id) {
        return toAjax(projectApplicationService.submitApplication(id));
    }

    /**
     * 完成评估
     */
    @RequiresPermissions("project:application:assess")
    @Log(title = "立项申请", businessType = BusinessType.UPDATE)
    @PostMapping("/complete-assessment/{id}")
    public AjaxResult completeAssessment(@PathVariable("id") Long id, @RequestBody AssessmentCompletionDTO assessmentDTO) {
        return toAjax(projectApplicationService.completeAssessment(id, assessmentDTO));
    }

    /**
     * 更新收益成本分析信息
     */
    @RequiresPermissions("project:application:edit")
    @Log(title = "收益成本分析", businessType = BusinessType.UPDATE)
    @PostMapping("/update-benefit-analysis/{id}")
    public AjaxResult updateBenefitAnalysis(@PathVariable("id") Long id, @RequestBody BenefitAnalysisUpdateDTO benefitAnalysisDTO) {
        return toAjax(projectApplicationService.updateBenefitAnalysis(id, benefitAnalysisDTO));
    }

    /**
     * 获取收益成本分析信息
     */
    @RequiresPermissions("project:application:query")
    @GetMapping("/benefit-analysis/{applicationId}")
    public AjaxResult getBenefitAnalysis(@PathVariable("applicationId") Long applicationId) {
        ProjectBenefitAnalysis benefitAnalysis = projectBenefitAnalysisService.getBenefitAnalysisByApplicationId(applicationId);
        return success(benefitAnalysis);
    }
    
    /**
     * 保存合同申请草稿
     */
    @RequiresPermissions("project:contract:edit")
    @Log(title = "合同申请", businessType = BusinessType.UPDATE)
    @PostMapping("/contract/save-draft/{id}")
    public AjaxResult saveContractDraft(@PathVariable("id") Long id) {
        ProjectApplication application = projectApplicationService.getApplicationById(id);
        if (application == null) {
            return error("立项申请不存在");
        }
        
        application.setContractApplicationStatus(ContractApplicationStatus.DRAFT.getCode());
        boolean result = projectApplicationService.updateApplication(application);
        
        if (result) {
            Map<String, Object> data = new HashMap<>();
            data.put("applicationId", id);
            data.put("contractApplicationStatus", ContractApplicationStatus.DRAFT.getCode());
            return success(data);
        } else {
            return error("保存合同申请草稿失败");
        }
    }
    
    /**
     * 提交合同申请
     */
    @RequiresPermissions("project:contract:submit")
    @Log(title = "合同申请", businessType = BusinessType.UPDATE)
    @PostMapping("/contract/submit/{id}")
    public AjaxResult submitContractApplication(@PathVariable("id") Long id) {
        ProjectApplication application = projectApplicationService.getApplicationById(id);
        if (application == null) {
            return error("立项申请不存在");
        }

        // TODO zj 5 合同申请提交后，合同评审列表中该条数据的状态应该是待评审，现在显示的是评审通过，字段对不上
        application.setContractApplicationStatus(ContractApplicationStatus.SUBMITTED.getCode());
        application.setStage(ProjectStage.CONTRACT_REVIEW.getCode());//合同评审
        boolean result = projectApplicationService.updateApplication(application);
        
        if (result) {
            Map<String, Object> data = new HashMap<>();
            data.put("applicationId", id);
            data.put("contractApplicationStatus", ContractApplicationStatus.SUBMITTED.getCode());
            return success(data);
        } else {
            return error("提交合同申请失败");
        }
    }
    
    /**
     * 更新合同登记状态
     */
    @RequiresPermissions("project:contract:register")
    @Log(title = "合同登记", businessType = BusinessType.UPDATE)
    @PostMapping("/contract/register/{id}")
    public AjaxResult registerContract(@PathVariable("id") Long id) {
        ProjectApplication application = projectApplicationService.getApplicationById(id);
        if (application == null) {
            return error("立项申请不存在");
        }
        
        application.setContractRegistrationStatus(ContractRegistrationStatus.REGISTERED.getCode());
        application.setStage(ProjectStage.EXECUTION_PLAN.getCode());//执行计划页面需要查询
        boolean result = projectApplicationService.updateApplication(application);
        
        if (result) {
            Map<String, Object> data = new HashMap<>();
            data.put("applicationId", id);
            data.put("contractRegistrationStatus", ContractRegistrationStatus.REGISTERED.getCode());
            return success(data);
        } else {
            return error("更新合同登记状态失败");
        }
    }
}