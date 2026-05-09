package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectGitRepository;
import com.ruoyi.dev.service.IProjectGitRepositoryService;

import com.ruoyi.common.core.page.TableDataInfo;

/**
 * Git仓库管理Controller
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
@RestController
@RequestMapping("/api/project/git")
public class ProjectGitRepositoryController extends BaseController
{
    @Autowired
    private IProjectGitRepositoryService projectGitRepositoryService;

    /**
     * 查询Git仓库管理列表
     */

    @GetMapping("/repositories")
    public TableDataInfo list(ProjectGitRepository projectGitRepository)
    {
        startPage();
        List<ProjectGitRepository> list = projectGitRepositoryService.selectProjectGitRepositoryList(projectGitRepository);
        return getDataTable(list);
    }

    /**
     * 导出Git仓库管理列表
     */

    @Log(title = "Git仓库管理", businessType = BusinessType.EXPORT)
    @PostMapping("/repositories/export")
    public AjaxResult export(ProjectGitRepository projectGitRepository)
    {
        List<ProjectGitRepository> list = projectGitRepositoryService.selectProjectGitRepositoryList(projectGitRepository);
        return success("导出成功").put("data", list);
    }

    /**
     * 获取Git仓库管理详细信息
     */

    @GetMapping("/repositories/detail")
    public AjaxResult getInfo(@RequestParam Long id, @RequestParam Long projectId)
    {
        Map<String, Object> result = projectGitRepositoryService.detail(id, projectId);
        if ((Integer) result.get("code") == 200) {
            return success(result.get("data"));
        } else {
            return error((String) result.get("msg"));
        }
    }

    /**
     * 新增Git仓库管理
     */

    @Log(title = "Git仓库管理", businessType = BusinessType.INSERT)
    @PostMapping("/repositories")
    public AjaxResult add(@RequestBody Map<String, Object> request)
    {
        Map<String, Object> result = projectGitRepositoryService.create(request);
        if ((Integer) result.get("code") == 200) {
            return success((String) result.get("msg")).put("data", result.get("data"));
        } else {
            return error((String) result.get("msg"));
        }
    }

    /**
     * 修改Git仓库管理
     */

    @Log(title = "Git仓库管理", businessType = BusinessType.UPDATE)
    @PutMapping("/repositories")
    public AjaxResult edit(@RequestBody Map<String, Object> request)
    {
        Map<String, Object> result = projectGitRepositoryService.update(request);
        if ((Integer) result.get("code") == 200) {
            return success((String) result.get("msg")).put("data", result.get("data"));
        } else {
            return error((String) result.get("msg"));
        }
    }

    /**
     * 删除Git仓库管理
     */

    @Log(title = "Git仓库管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/repositories")
    public AjaxResult remove(@RequestParam Long id, @RequestParam Long projectId)
    {
        Map<String, Object> result = projectGitRepositoryService.remove(id, projectId);
        if ((Integer) result.get("code") == 200) {
            return success((String) result.get("msg")).put("data", result.get("data"));
        } else {
            return error((String) result.get("msg"));
        }
    }

    /**
     * 批量删除Git仓库管理
     */

    @Log(title = "Git仓库管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/repositories/batch")
    public AjaxResult removeBatch(@RequestBody Long[] ids)
    {
        return toAjax(projectGitRepositoryService.deleteProjectGitRepositoryByIds(ids));
    }

    /**
     * 获取Git仓库统计信息
     */

    @GetMapping("/repositories/statistics")
    public AjaxResult getStatistics(@RequestParam Long projectId)
    {
        Map<String, Object> result = projectGitRepositoryService.getStatistics(projectId);
        if ((Integer) result.get("code") == 200) {
            return success(result.get("data"));
        } else {
            return error((String) result.get("msg"));
        }
    }

    /**
     * 验证Git地址格式
     */

    @PostMapping("/repositories/validate")
    public AjaxResult validateGitUrl(@RequestBody Map<String, Object> request)
    {
        String gitUrl = (String) request.get("gitUrl");
        Map<String, Object> result = projectGitRepositoryService.validateGitUrl(gitUrl);
        
        if (Boolean.TRUE.equals(result.get("valid"))) {
            return success(result.get("message"));
        } else {
            return error((String) result.get("message"));
        }
    }

    /**
     * 检查Git地址是否重复
     */

    @PostMapping("/repositories/check-duplicate")
    public AjaxResult checkDuplicate(@RequestBody Map<String, Object> request)
    {
        Long projectId = toLong(request.get("projectId"));
        String gitUrl = (String) request.get("gitUrl");
        Long excludeId = toLong(request.get("excludeId"));
        
        if (projectId == null || gitUrl == null || gitUrl.trim().isEmpty()) {
            return error("参数不完整");
        }
        
        boolean exists = projectGitRepositoryService.checkGitUrlExists(projectId, gitUrl.trim(), excludeId);
        
        return success("检查完成").put("exists", exists);
    }

    // 工具方法
    private static Long toLong(Object v) { 
        return v == null ? null : (v instanceof Number ? ((Number) v).longValue() : parseLong(String.valueOf(v))); 
    }
    
    private static Long parseLong(String s) { 
        try { 
            return Long.parseLong(s); 
        } catch (Exception e) { 
            return null; 
        } 
    }
}
