package com.ruoyi.web.controller.project;


import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.dev.domain.EmployeeSalary;
import com.ruoyi.dev.service.project.IEmployeeSalaryService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import java.util.List;
import java.util.Map;

/**
 * 人员工资表Controller
 * 
 * @author yxzz
 */
@RestController
@RequestMapping("/employee-salary")
public class EmployeeSalaryController extends BaseController {
    @Autowired
    private IEmployeeSalaryService employeeSalaryService;

    /**
     * 获取人员工资列表
     */
    @GetMapping("/list")
    public TableDataInfo list(EmployeeSalary employeeSalary) {
        startPage();
        List<EmployeeSalary> list = employeeSalaryService.selectEmployeeSalaryList(employeeSalary);
        return getDataTable(list);
    }
    
    /**
     * 导出人员工资列表
     */
    @RequiresPermissions("tool:employee-salary:export")
    @PostMapping("/export")
    public void export(HttpServletResponse response, EmployeeSalary employeeSalary) {
        List<EmployeeSalary> list = employeeSalaryService.selectEmployeeSalaryList(employeeSalary);
        ExcelUtil<EmployeeSalary> util = new ExcelUtil<>(EmployeeSalary.class);
        util.exportExcel(response, list, "人员工资数据");
    }
    
    /**
     * 获取导入模板
     */
    @RequiresPermissions("tool:employee-salary:import")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<EmployeeSalary> util = new ExcelUtil<>(EmployeeSalary.class);
        util.importTemplateExcel(response, "人员工资数据");
    }
    
    /**
     * 导入数据
     */
    @RequiresPermissions("tool:employee-salary:import")
    @PostMapping("/importData")
    public AjaxResult importData(@RequestParam("file") MultipartFile file) throws Exception {
        ExcelUtil<EmployeeSalary> util = new ExcelUtil<>(EmployeeSalary.class);
        List<EmployeeSalary> salaryList = util.importExcel(file.getInputStream());
        Map<String, Object> resultMap = employeeSalaryService.importSalary(salaryList);

        // 从Map中获取失败数量
        int failCount = (int) resultMap.getOrDefault("failCount", 0);
        String message = (String) resultMap.get("msg");

        // 如果失败数量大于0，则抛出异常
        if (failCount > 0) {
            throw new RuntimeException(message);
        }

        return AjaxResult.success(message);
    }

    /**
     * 查询人员工资详情
     */
    @RequiresPermissions("tool:employee-salary:query")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(employeeSalaryService.selectEmployeeSalaryById(id));
    }

    /**
     * 新增人员工资
     */
    @RequiresPermissions("tool:employee-salary:add")
    @PostMapping
    public AjaxResult add(@RequestBody EmployeeSalary employeeSalary) {
        employeeSalaryService.insertEmployeeSalary(employeeSalary);
        return AjaxResult.success()
                .put("id", employeeSalary.getId());
    }

    /**
     * 修改人员工资
     */
    @RequiresPermissions("tool:employee-salary:edit")
    @PutMapping
    public AjaxResult edit(@RequestBody EmployeeSalary employeeSalary) {
        return toAjax(employeeSalaryService.updateEmployeeSalary(employeeSalary));
    }

    /**
     * 删除人员工资
     */
    @RequiresPermissions("tool:employee-salary:remove")
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(employeeSalaryService.deleteEmployeeSalaryByIds(ids));
    }
}