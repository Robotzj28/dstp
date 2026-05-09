package com.ruoyi.web.controller.dev;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.TestReport;
import com.ruoyi.dev.service.ITestReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/test-reports")
public class TestReportController extends BaseController {

    @Autowired
    private ITestReportService testReportService;

    /** 列表查询 */
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam Map<String, Object> query) {
        startPage();
        List<TestReport> list = testReportService.list(query);
        return getDataTable(list);
    }

    /** 详情 */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("id") Long id) {
        TestReport report = testReportService.detail(id);
        return AjaxResult.success("查询成功", report);
    }

    /** 新增 */
    @Log(title = "测试报告", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody TestReport body) {
        Long id = testReportService.create(body);
        Map<String, Object> data = new HashMap<>();
        data.put("id", id);
        return AjaxResult.success("创建成功", data);
    }

    /** 修改 */
    @Log(title = "测试报告", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody TestReport body) {
        testReportService.update(body);
        Map<String, Object> data = new HashMap<>();
        data.put("id", body.getId());
        return AjaxResult.success("更新成功", data);
    }

    /** 删除 */
    @Log(title = "测试报告", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete")
    public AjaxResult delete(@RequestParam("id") Long id) {
        return toAjax(testReportService.remove(id));
    }

    /** 批量删除 */
    @Log(title = "测试报告", businessType = BusinessType.DELETE)
    @DeleteMapping("/batch-delete")
    public AjaxResult batchDelete(@RequestParam("ids") String ids) {
        if (ids == null || ids.trim().isEmpty()) {
            return AjaxResult.error("ids不能为空");
        }
        String[] parts = ids.split(",");
        List<Long> idList = new ArrayList<>();
        for (String p : parts) {
            try {
                idList.add(Long.parseLong(p.trim()));
            } catch (NumberFormatException ignored) {}
        }
        Long[] arr = idList.toArray(new Long[0]);
        int affected = testReportService.removeByIds(arr);
        Map<String, Object> data = new HashMap<>();
        data.put("totalCount", arr.length);
        data.put("successCount", affected);
        data.put("failCount", Math.max(0, arr.length - affected));
        data.put("failDetails", Collections.emptyList());
        return AjaxResult.success("批量删除成功", data);
    }
}