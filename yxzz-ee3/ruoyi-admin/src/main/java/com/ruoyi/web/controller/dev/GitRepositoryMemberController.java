package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.GitRepositoryMember;
import com.ruoyi.dev.service.IGitRepositoryMemberService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * Git仓库成员Controller
 * 
 * @author ruoyi
 * @date 2024-01-21
 */
@RestController
@RequestMapping("/api/git-members")
public class GitRepositoryMemberController extends BaseController
{
    @Autowired
    private IGitRepositoryMemberService gitRepositoryMemberService;

    /**
     * 查询Git仓库成员列表
     */
    @GetMapping("/list")
    public TableDataInfo list(GitRepositoryMember gitRepositoryMember)
    {
        startPage();
        List<GitRepositoryMember> list = gitRepositoryMemberService.selectGitRepositoryMemberList(gitRepositoryMember);
        return getDataTable(list);
    }

    /**
     * 导出Git仓库成员列表
     */
    @Log(title = "Git仓库成员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GitRepositoryMember gitRepositoryMember)
    {
        List<GitRepositoryMember> list = gitRepositoryMemberService.selectGitRepositoryMemberList(gitRepositoryMember);
        ExcelUtil<GitRepositoryMember> util = new ExcelUtil<GitRepositoryMember>(GitRepositoryMember.class);
        util.exportExcel(response, list, "Git仓库成员数据");
    }

    /**
     * 获取Git仓库成员详细信息
     */
    @GetMapping("/detail")
    public AjaxResult getInfo(@RequestParam Long id)
    {
        GitRepositoryMember member = gitRepositoryMemberService.selectGitRepositoryMemberById(id);
        return AjaxResult.success(member);
    }

    /**
     * 新增Git仓库成员
     */
    @Log(title = "Git仓库成员", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public AjaxResult add(@RequestBody GitRepositoryMember gitRepositoryMember)
    {
        try {
            int result = gitRepositoryMemberService.addMemberByPhone(gitRepositoryMember);
            return toAjax(result);
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 修改Git仓库成员
     */
    // @PreAuthorize("@ss.hasPermi('dev:member:edit')")
    @Log(title = "Git仓库成员", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult edit(@RequestBody GitRepositoryMember gitRepositoryMember)
    {
        // 获取原成员信息
        GitRepositoryMember originalMember = gitRepositoryMemberService.selectGitRepositoryMemberById(gitRepositoryMember.getId());
        if (originalMember == null) {
            return AjaxResult.error("成员不存在");
        }
        return toAjax(gitRepositoryMemberService.updateGitRepositoryMember(gitRepositoryMember));
    }

    /**
     * 删除Git仓库成员
     */
    // @PreAuthorize("@ss.hasPermi('dev:member:remove')")
    @Log(title = "Git仓库成员", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestParam Long id)
    {
        return toAjax(gitRepositoryMemberService.deleteGitRepositoryMemberById(id));
    }

    /**
     * 批量移除成员
     */
    // @PreAuthorize("@ss.hasPermi('dev:member:remove')")
    @Log(title = "批量移除Git仓库成员", businessType = BusinessType.DELETE)
    @DeleteMapping("/batch-remove")
    public AjaxResult batchRemove(@RequestBody Map<String, Object> params)
    {
        @SuppressWarnings("unchecked")
        List<Integer> idList = (List<Integer>) params.get("ids");
        String reason = (String) params.get("reason");

        if (idList == null || idList.isEmpty()) {
            return AjaxResult.error("成员ID列表不能为空");
        }

        Long[] ids = idList.stream().map(Long::valueOf).toArray(Long[]::new);
        Object result = gitRepositoryMemberService.batchRemoveMembers(ids, reason);
        return AjaxResult.success("批量移除完成", result);
    }

    /**
     * 获取用户仓库列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:member:list')")
    @GetMapping("/user-repositories")
    public AjaxResult getUserRepositories(@RequestParam(required = false) Long userId,
                                         @RequestParam(required = false) Integer accessLevel,
                                         @RequestParam(required = false) String status)
    {
        // 如果未指定userId，则使用当前用户ID
        if (userId == null) {
            userId = SecurityUtils.getUserId();
        }

        List<GitRepositoryMember> members = gitRepositoryMemberService.selectGitRepositoryMembersByUserId(userId);
        
        // 过滤条件
        if (accessLevel != null) {
            members = members.stream()
                    .filter(member -> member.getAccessLevel() >= accessLevel)
                    .collect(java.util.stream.Collectors.toList());
        }
        
        if (StringUtils.isNotEmpty(status)) {
            members = members.stream()
                    .filter(member -> status.equals(member.getStatus()))
                    .collect(java.util.stream.Collectors.toList());
        }

        // 为每个成员添加权限级别名称
        for (GitRepositoryMember member : members) {
            member.setAccessLevelName(getAccessLevelName(member.getAccessLevel()));
        }

        return AjaxResult.success(members);
    }

    /**
     * 获取权限级别名称
     */
    private String getAccessLevelName(Integer accessLevel) {
        if (accessLevel == null) return "未知";
        switch (accessLevel) {
            case 10: return "Guest";
            case 20: return "Reporter";
            case 30: return "Developer";
            case 40: return "Maintainer";
            case 50: return "Owner";
            default: return "未知";
        }
    }
}
