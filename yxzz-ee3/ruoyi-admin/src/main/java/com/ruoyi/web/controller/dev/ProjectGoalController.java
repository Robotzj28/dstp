package com.ruoyi.web.controller.dev;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectGoal;
import com.ruoyi.dev.service.IProjectGoalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * 项目目标管理Controller
 * 
 * 提供项目目标的创建、修改、查询接口
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/project-goals")
public class ProjectGoalController extends BaseController {

    @Autowired
    private IProjectGoalService projectGoalService;

    /**
     * 新增项目目标
     */
    // @PreAuthorize("@ss.hasPermi('dev:projectGoal:add')")
    @Log(title = "项目目标管理", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody ProjectGoal projectGoal) {
        try {
            Long projectGoalId = projectGoalService.insertProjectGoal(projectGoal);
            
            Map<String, Object> data = new HashMap<>();
            data.put("id", projectGoalId);
            data.put("projectId", projectGoal.getProjectId());
            
            return AjaxResult.success("创建成功", data);
        } catch (Exception e) {
            logger.error("创建项目目标失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 修改项目目标
     */
    // @PreAuthorize("@ss.hasPermi('dev:projectGoal:edit')")
    @Log(title = "项目目标管理", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody ProjectGoal projectGoal) {
        try {
            projectGoalService.updateProjectGoal(projectGoal);
            return AjaxResult.success();
        } catch (Exception e) {
            logger.error("更新项目目标失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 查询项目目标详情
     */
    // @PreAuthorize("@ss.hasPermi('dev:projectGoal:query')")
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam Long projectId) {
        try {
            ProjectGoal projectGoal = projectGoalService.selectProjectGoalDetailByProjectId(projectId);
            
            if (projectGoal != null) {
                return AjaxResult.success("查询成功", projectGoal);
            } else {
                return AjaxResult.success("查询成功", null);
            }
        } catch (Exception e) {
            logger.error("查询项目目标失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 分页查询项目目标列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:projectGoal:list')")
    @GetMapping("/page")
    public TableDataInfo page(@RequestParam Map<String, Object> query) {
        try {
            startPage();
            List<ProjectGoal> list = projectGoalService.page(query);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("分页查询项目目标失败", e);
            return getDataTable(new java.util.ArrayList<>());
        }
    }

    /**
     * 删除项目目标
     */
    // @PreAuthorize("@ss.hasPermi('dev:projectGoal:remove')")
    @Log(title = "项目目标管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete")
    public AjaxResult delete(@RequestParam Long id) {
        try {
            int result = projectGoalService.deleteProjectGoalById(id);
            
            if (result > 0) {
                return AjaxResult.success("删除成功");
            } else {
                return error("删除失败");
            }
        } catch (Exception e) {
            logger.error("删除项目目标失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 批量删除项目目标
     */
    // @PreAuthorize("@ss.hasPermi('dev:projectGoal:remove')")
    @Log(title = "项目目标管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/batch-delete")
    public AjaxResult batchDelete(@RequestBody Long[] ids) {
        try {
            int result = projectGoalService.deleteProjectGoalByIds(ids);
            
            if (result > 0) {
                return AjaxResult.success("批量删除成功");
            } else {
                return error("批量删除失败");
            }
        } catch (Exception e) {
            logger.error("批量删除项目目标失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 检查项目目标是否存在
     */
    // @PreAuthorize("@ss.hasPermi('dev:projectGoal:query')")
    @GetMapping("/check-exists")
    public AjaxResult checkExists(@RequestParam Long projectId, 
                                  @RequestParam(required = false) Long excludeId) {
        try {
            boolean exists = projectGoalService.checkProjectGoalExists(projectId, excludeId);
            
            Map<String, Object> data = new HashMap<>();
            data.put("exists", exists);
            data.put("projectId", projectId);
            
            return AjaxResult.success(exists ? "项目目标已存在" : "项目目标不存在", data);
        } catch (Exception e) {
            logger.error("检查项目目标存在性失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 验证项目ID有效性
     */
    // @PreAuthorize("@ss.hasPermi('dev:projectGoal:query')")
    @GetMapping("/validate-project")
    public AjaxResult validateProject(@RequestParam Long projectId) {
        try {
            boolean valid = projectGoalService.validateProjectId(projectId);
            
            Map<String, Object> data = new HashMap<>();
            data.put("valid", valid);
            data.put("projectId", projectId);
            
            return AjaxResult.success(valid ? "项目ID有效" : "项目ID无效", data);
        } catch (Exception e) {
            logger.error("验证项目ID失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 统计项目目标数量
     */
    // @PreAuthorize("@ss.hasPermi('dev:projectGoal:query')")
    @GetMapping("/count")
    public AjaxResult count(@RequestParam Map<String, Object> query) {
        try {
            long count = projectGoalService.countProjectGoals(query);
            
            Map<String, Object> data = new HashMap<>();
            data.put("count", count);
            
            return AjaxResult.success("统计成功", data);
        } catch (Exception e) {
            logger.error("统计项目目标数量失败", e);
            return error(e.getMessage());
        }
    }
}
