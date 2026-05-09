package com.ruoyi.web.controller.dev;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.dev.domain.dto.BatchCreateCaseRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.TestCase;
import com.ruoyi.dev.service.ITestCaseService;

/**
 * 测试用例管理Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/test-cases")
public class TestCaseController extends BaseController
{
    @Autowired
    private ITestCaseService testCaseService;

    /**
     * 获取测试用例列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:testcase:list')")
    @GetMapping("/list")
    public TableDataInfo list(TestCase testCase)
    {
        startPage();
        List<TestCase> list = testCaseService.page(testCase);
        return getDataTable(list);
    }

    /**
     * 获取测试用例详情
     */
    // @PreAuthorize("@ss.hasPermi('dev:testcase:query')")
    @GetMapping("/detail")
    public AjaxResult getInfo(@RequestParam Long id)
    {
        try {
            TestCase testCase = testCaseService.selectTestCaseById(id);
            if (testCase == null) {
                return error("测试用例不存在");
            }
            return success(testCase);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 新增测试用例
     */
    // @PreAuthorize("@ss.hasPermi('dev:testcase:add')")
    @Log(title = "测试用例管理", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult add(@RequestBody TestCase testCase)
    {
        try {
            Long id = testCaseService.insertTestCase(testCase);
            return AjaxResult.success("创建成功", id);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 新增测试用例
     */
    // @PreAuthorize("@ss.hasPermi('dev:testcase:add')")
    @Log(title = "测试用例管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch-create")
    public AjaxResult batchAdd(@RequestBody BatchCreateCaseRequest request)
    {
        try {
            testCaseService.batchAdd(request);
            return AjaxResult.success("创建成功");
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 修改测试用例
     */
    // @PreAuthorize("@ss.hasPermi('dev:testcase:edit')")
    @Log(title = "测试用例管理", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult edit(@RequestBody TestCase testCase)
    {
        try {
            int result = testCaseService.updateTestCase(testCase);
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
     * 删除测试用例
     */
    // @PreAuthorize("@ss.hasPermi('dev:testcase:remove')")
    @Log(title = "测试用例管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete")
    public AjaxResult remove(@RequestParam Long id)
    {
        try {
            return toAjax(testCaseService.deleteTestCaseById(id));
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 批量删除测试用例
     */
    // @PreAuthorize("@ss.hasPermi('dev:testcase:remove')")
    @Log(title = "测试用例管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/batch-delete")
    public AjaxResult removeBatch(@RequestParam String ids)
    {
        try {
            if (StringUtils.isEmpty(ids)) {
                return error("删除ID列表不能为空");
            }
            
            String[] idArray = ids.split(",");
            Long[] longIds = new Long[idArray.length];
            for (int i = 0; i < idArray.length; i++) {
                longIds[i] = Long.parseLong(idArray[i].trim());
            }
            
            int result = testCaseService.deleteTestCaseByIds(longIds);
            
            Map<String, Object> data = new HashMap<>();
            data.put("totalCount", longIds.length);
            data.put("successCount", result);
            data.put("failCount", longIds.length - result);
            data.put("failDetails", Arrays.asList());
            
            return AjaxResult.success("批量删除成功", data);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 批量导入测试用例
     */
    // @PreAuthorize("@ss.hasPermi('dev:testcase:import')")
    @Log(title = "测试用例管理", businessType = BusinessType.IMPORT)
    @PostMapping("/batch-import")
    public AjaxResult batchImport(@RequestBody Map<String, Object> request)
    {
        try {
            Long targetMenuId = Long.valueOf(String.valueOf(request.get("targetMenuId")));
            String importType = String.valueOf(request.get("importType"));
            String fileData = String.valueOf(request.get("fileData"));
            String overwriteMode = String.valueOf(request.getOrDefault("overwriteMode", "skip"));
            
            Map<String, Object> result = testCaseService.batchImportTestCases(
                targetMenuId, importType, fileData, overwriteMode);
            
            return AjaxResult.success("导入成功", result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 导出测试用例
     */
    // @PreAuthorize("@ss.hasPermi('dev:testcase:export')")
    @Log(title = "测试用例管理", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(@RequestParam(required = false) String ids,
                            @RequestParam(required = false) Long menuId,
                            @RequestParam String exportFormat,
                            @RequestParam(defaultValue = "true") Boolean includeTestSteps)
    {
        try {
            Map<String, Object> result = testCaseService.exportTestCases(
                ids, menuId, exportFormat, includeTestSteps);
            
            return AjaxResult.success("导出成功", result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 检查功能点名称是否重复
     */
    @GetMapping("/check-duplicate")
    public AjaxResult checkDuplicate(@RequestParam String functionPoints,
                                   @RequestParam Long menuId,
                                   @RequestParam(required = false) Long excludeId)
    {
        try {
            boolean isDuplicate = testCaseService.checkFunctionPointsDuplicate(
                functionPoints, menuId, excludeId);
            
            Map<String, Object> data = new HashMap<>();
            data.put("isDuplicate", isDuplicate);
            
            return success(data);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }
}
