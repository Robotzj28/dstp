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
import com.ruoyi.dev.domain.ProjectMember;
import com.ruoyi.dev.service.IProjectMemberService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 项目成员Controller
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
@RestController
@RequestMapping("/api/project-members")
public class ProjectMemberController extends BaseController
{
    @Autowired
    private IProjectMemberService projectMemberService;

    /**
     * 查询项目成员列表
     */

    @GetMapping("/by/projectId")
    public TableDataInfo list(@RequestParam("projectId") Long projectId)
    {
        startPage();
        List<ProjectMember> list = projectMemberService.selectMembersByProjectId(projectId);
        return getDataTable(list);
    }

    /**
     * 获取成员详细信息
     */

    @GetMapping("/info")
    public AjaxResult getInfo(@RequestParam("projectId") Long projectId, @RequestParam("userId") Long userId)
    {
        ProjectMember member = projectMemberService.selectMemberByProjectIdAndUserId(projectId, userId);
        return success(member);
    }

    /**
     * 添加项目成员
     */

    @Log(title = "添加成员", businessType = BusinessType.INSERT)
    @PostMapping("")
    public AjaxResult add(@RequestBody ProjectMember projectMember)
    {
        return toAjax(projectMemberService.insertProjectMember(projectMember));
    }

    /**
     * 更新成员角色
     */

    @Log(title = "更新成员角色", businessType = BusinessType.UPDATE)
    @PutMapping("/role")
    public AjaxResult edit(@RequestParam("projectId") Long projectId, @RequestParam("userId") Long userId, @RequestBody Map<String, Object> params)
    {
        String role = (String) params.get("role");
        return toAjax(projectMemberService.updateMemberRole(projectId, userId, role));
    }

    /**
     * 移除项目成员
     */

    @Log(title = "移除成员", businessType = BusinessType.DELETE)
    @DeleteMapping("")
    public AjaxResult remove(@RequestParam("projectId") Long projectId, @RequestParam("userId") Long userId)
    {
        return toAjax(projectMemberService.deleteByProjectIdAndUserId(projectId, userId));
    }

    /**
     * 获取成员权限
     */

    @GetMapping("/permissions")
    public AjaxResult getPermissions(@RequestParam("projectId") Long projectId, @RequestParam("userId") Long userId)
    {
        ProjectMember member = projectMemberService.selectMemberByProjectIdAndUserId(projectId, userId);
        if (member != null) {
            return success(member.getPermissions());
        }
        return error("成员不存在");
    }

    /**
     * 批量添加成员
     */

    @Log(title = "批量添加成员", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult batchAdd(@RequestParam("projectId") Long projectId, @RequestBody List<ProjectMember> members)
    {
        for (ProjectMember member : members) {
            member.setProjectId(projectId);
        }
        return toAjax(projectMemberService.batchInsertProjectMember(members));
    }

    /**
     * 根据角色查询成员
     */

    @GetMapping("/by/role")
    public TableDataInfo getByRole(@RequestParam("projectId") Long projectId, @RequestParam("role") String role)
    {
        startPage();
        List<ProjectMember> list = projectMemberService.selectMembersByProjectIdAndRole(projectId, role);
        return getDataTable(list);
    }

    /**
     * 统计成员数量
     */

    @GetMapping("/count")
    public AjaxResult getCount(@RequestParam("projectId") Long projectId)
    {
        int count = projectMemberService.countMembersByProjectId(projectId);
        return success(count);
    }
} 