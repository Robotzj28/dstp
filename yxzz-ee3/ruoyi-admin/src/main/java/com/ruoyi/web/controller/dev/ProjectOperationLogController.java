package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectOperationLog;
import com.ruoyi.dev.service.IProjectOperationLogService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 项目操作日志Controller
 *
 * 提供项目操作日志的列表、详情、记录日志、统计、按类型/操作人查询、最近/时间范围、数量统计等接口
 */
@RestController
@RequestMapping("/api/project-operation-logs")
public class ProjectOperationLogController extends BaseController
{
    @Autowired
    private IProjectOperationLogService projectOperationLogService;

    /**
     * 查询项目操作日志列表
     */

    @GetMapping("/by/projectId")
    public TableDataInfo list(@RequestParam("projectId") Long projectId, ProjectOperationLog projectOperationLog)
    {
        startPage();
        projectOperationLog.setProjectId(projectId);
        List<ProjectOperationLog> list = projectOperationLogService.selectProjectOperationLogList(projectOperationLog);
        return getDataTable(list);
    }

    /**
     * 获取操作日志详细信息
     */

    @GetMapping("/info")
    public AjaxResult getInfo(@RequestParam("id") Long id)
    {
        return success(projectOperationLogService.selectProjectOperationLogById(id));
    }

    /**
     * 记录操作日志
     */
    @PostMapping("")
    public AjaxResult add(@RequestBody ProjectOperationLog projectOperationLog)
    {
        return toAjax(projectOperationLogService.insertProjectOperationLog(projectOperationLog));
    }

    /**
     * 获取操作统计数据
     */

    @GetMapping("/stats")
    public AjaxResult getStats(@RequestParam("projectId") Long projectId)
    {
        List<Map<String, Object>> stats = projectOperationLogService.getOperationStats(projectId);
        return success(stats);
    }

    /**
     * 根据操作类型查询日志
     */

    @GetMapping("/by/operation-type")
    public TableDataInfo getByType(@RequestParam("projectId") Long projectId, @RequestParam("operationType") String operationType)
    {
        startPage();
        List<ProjectOperationLog> list = projectOperationLogService.selectLogsByOperationType(projectId, operationType);
        return getDataTable(list);
    }

    /**
     * 根据操作人查询日志
     */

    @GetMapping("/by/operator")
    public TableDataInfo getByOperator(@RequestParam("projectId") Long projectId, @RequestParam("operatorId") Long operatorId)
    {
        startPage();
        List<ProjectOperationLog> list = projectOperationLogService.selectLogsByOperatorId(operatorId);
        return getDataTable(list);
    }

    /**
     * 获取最近操作日志
     */

    @GetMapping("/recent")
    public AjaxResult getRecent(@RequestParam("projectId") Long projectId, @RequestParam(value = "limit", defaultValue = "10") int limit)
    {
        List<ProjectOperationLog> list = projectOperationLogService.selectRecentLogs(projectId, limit);
        return success(list);
    }

    /**
     * 根据时间范围查询日志
     */

    @GetMapping("/range")
    public TableDataInfo getByTimeRange(@RequestParam("projectId") Long projectId, 
                                       @RequestParam("startTime") String startTime,
                                       @RequestParam("endTime") String endTime)
    {
        startPage();
        List<ProjectOperationLog> list = projectOperationLogService.selectLogsByTimeRange(projectId, startTime, endTime);
        return getDataTable(list);
    }

    /**
     * 统计日志数量
     */

    @GetMapping("/count")
    public AjaxResult getCount(@RequestParam("projectId") Long projectId)
    {
        int count = projectOperationLogService.countLogsByProjectId(projectId);
        return success(count);
    }

    /**
     * 根据操作类型统计日志数量
     */

    @GetMapping("/count/by/operation-type")
    public AjaxResult getCountByType(@RequestParam("projectId") Long projectId, @RequestParam("operationType") String operationType)
    {
        int count = projectOperationLogService.countLogsByOperationType(projectId, operationType);
        return success(count);
    }
} 