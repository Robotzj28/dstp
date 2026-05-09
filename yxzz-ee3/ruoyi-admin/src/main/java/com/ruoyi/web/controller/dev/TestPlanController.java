package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;

import com.ruoyi.system.domain.request.BindTestCaseRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.TestPlan;
import com.ruoyi.dev.domain.TestCase;
import com.ruoyi.dev.service.ITestPlanService;

/**
 * 测试计划管理Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/test-plans")
public class TestPlanController extends BaseController
{
    @Autowired
    private ITestPlanService testPlanService;

    /**
     * 获取测试计划列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:list')")
    @GetMapping("/list")
    public TableDataInfo list(TestPlan testPlan)
    {
        startPage();
        List<TestPlan> list = testPlanService.page(testPlan);
        return getDataTable(list);
    }

    /**
     * 获取测试计划详情
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:query')")
    @GetMapping("/detail")
    public AjaxResult getInfo(@RequestParam Long id)
    {
        try {
            TestPlan testPlan = testPlanService.selectTestPlanDetailById(id);
            if (testPlan == null) {
                return error("测试计划不存在");
            }
            return success(testPlan);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 新增测试计划
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:add')")
    @Log(title = "测试计划管理", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult add(@RequestBody TestPlan testPlan)
    {
        try {
            Long id = testPlanService.insertTestPlan(testPlan);
            return AjaxResult.success("创建成功", id);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 修改测试计划
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:edit')")
    @Log(title = "测试计划管理", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult edit(@RequestBody TestPlan testPlan)
    {
        try {
            int result = testPlanService.updateTestPlan(testPlan);
            if (result > 0) {
                return AjaxResult.success("更新成功");
            } else {
                return error("更新失败");
            }
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 删除测试计划
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:remove')")
    @Log(title = "测试计划管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete")
    public AjaxResult remove(@RequestParam Long id)
    {
        try {
            int result = testPlanService.deleteTestPlanById(id);
            if (result > 0) {
                return success("删除成功");
            } else {
                return error("删除失败，测试计划不存在");
            }
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 批量删除测试计划
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:remove')")
    @Log(title = "测试计划管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/batch-delete")
    public AjaxResult removeBatch(@RequestParam String ids)
    {
        try {
            if (StringUtils.isEmpty(ids)) {
                return error("请选择要删除的测试计划");
            }
            
            String[] idArray = ids.split(",");
            Long[] idList = new Long[idArray.length];
            for (int i = 0; i < idArray.length; i++) {
                idList[i] = Long.parseLong(idArray[i].trim());
            }
            
            Map<String, Object> result = testPlanService.deleteTestPlanByIds(idList);
            return AjaxResult.success("批量删除完成", result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 关联测试用例
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:edit')")
    @Log(title = "测试计划管理", businessType = BusinessType.UPDATE)
    @PostMapping("/bind-test-cases")
    public AjaxResult bindTestCases(@RequestBody BindTestCaseRequest bindTestCaseRequest)
    {
        Long testPlanId = bindTestCaseRequest.getTestPlanId();
        List<Long> testCaseIdList = bindTestCaseRequest.getTestCaseIds();
        Boolean replaceMode = bindTestCaseRequest.getReplaceMode();
        Map<String, Object> result = testPlanService.bindTestCases(testPlanId, testCaseIdList, replaceMode);
        return AjaxResult.success("关联成功", result);
    }

    /**
     * 取消关联测试用例
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:edit')")
    @Log(title = "测试计划管理", businessType = BusinessType.UPDATE)
    @DeleteMapping("/unbind-test-cases")
    public AjaxResult unbindTestCases(@RequestParam Long testPlanId, @RequestParam String testCaseIds)
    {
        try {
            if (StringUtils.isEmpty(testCaseIds)) {
                return error("请选择要取消关联的测试用例");
            }
            
            String[] idArray = testCaseIds.split(",");
            Long[] idList = new Long[idArray.length];
            for (int i = 0; i < idArray.length; i++) {
                idList[i] = Long.parseLong(idArray[i].trim());
            }
            
            Map<String, Object> result = testPlanService.unbindTestCases(testPlanId, idList);
            return AjaxResult.success("取消关联成功", result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 获取可关联测试用例
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:query')")
    @GetMapping("/available-test-cases")
    public TableDataInfo getAvailableTestCases(@RequestParam Long projectId,
                                              @RequestParam(required = false) Long testPlanId,
                                              TestCase testCase)
    {
        startPage();
        List<TestCase> list = testPlanService.selectAvailableTestCases(projectId, testPlanId, testCase);
        return getDataTable(list);
    }

    /**
     * 导出测试计划
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:export')")
    @Log(title = "测试计划管理", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(@RequestParam(required = false) String ids,
                           @RequestParam(required = false) Long projectId,
                           @RequestParam String exportFormat,
                           @RequestParam(required = false, defaultValue = "true") Boolean includeTestCases,
                           @RequestParam(required = false, defaultValue = "true") Boolean includeStatistics)
    {
        try {
            Map<String, Object> result = testPlanService.exportTestPlans(ids, projectId, exportFormat, 
                includeTestCases, includeStatistics);
            return AjaxResult.success("导出成功", result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 生成测试报告
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:report')")
    @Log(title = "测试计划管理", businessType = BusinessType.EXPORT)
    @PostMapping("/generate-report")
    public AjaxResult generateReport(@RequestBody Map<String, Object> params)
    {
        try {
            Long testPlanId = Long.valueOf(params.get("testPlanId").toString());
            String reportType = params.get("reportType").toString();
            String exportFormat = params.get("exportFormat").toString();
            
            Boolean includeCharts = params.get("includeCharts") != null ? 
                Boolean.valueOf(params.get("includeCharts").toString()) : true;
                
            String[] customSections = null;
            if (params.get("customSections") != null) {
                @SuppressWarnings("unchecked")
                List<String> sectionList = (List<String>) params.get("customSections");
                customSections = sectionList.toArray(new String[0]);
            }
            
            Map<String, Object> result = testPlanService.generateReport(testPlanId, reportType, exportFormat,
                includeCharts, customSections);
            return AjaxResult.success("报告生成成功", result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 获取测试计划统计信息
     */
    // @PreAuthorize("@ss.hasPermi('dev:testplan:query')")
    @GetMapping("/statistics")
    public AjaxResult getStatistics(@RequestParam Long testPlanId)
    {
        try {
            Map<String, Object> statistics = testPlanService.getTestPlanStatistics(testPlanId);
            return AjaxResult.success("查询成功", statistics);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }
}
