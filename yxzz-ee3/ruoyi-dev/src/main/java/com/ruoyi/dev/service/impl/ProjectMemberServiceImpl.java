package com.ruoyi.dev.service.impl;

import java.util.List;
import java.util.Date;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.mapper.ProjectMemberMapper;
import com.ruoyi.dev.mapper.ProjectStatisticsMapper;
import com.ruoyi.dev.domain.ProjectMember;
import com.ruoyi.dev.service.IProjectMemberService;

/**
 * 项目成员Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
@Service
public class ProjectMemberServiceImpl implements IProjectMemberService 
{
    @Autowired
    private ProjectMemberMapper projectMemberMapper;

    @Autowired
    private ProjectStatisticsMapper projectStatisticsMapper;

    /**
     * 查询项目成员
     *
     * @param id 项目成员主键
     * @return 项目成员
     */
    @Override
    public ProjectMember selectProjectMemberById(Long id)
    {
        return projectMemberMapper.selectProjectMemberById(id);
    }

    /**
     * 查询项目成员列表
     *
     * @param projectMember 项目成员
     * @return 项目成员
     */
    @Override
    public List<ProjectMember> selectProjectMemberList(ProjectMember projectMember)
    {
        return projectMemberMapper.selectProjectMemberList(projectMember);
    }

    /**
     * 根据项目ID查询成员列表
     *
     * @param projectId 项目ID
     * @return 成员列表
     */
    @Override
    public List<ProjectMember> selectMembersByProjectId(Long projectId)
    {
        return projectMemberMapper.selectMembersByProjectId(projectId);
    }

    /**
     * 根据项目ID和用户ID查询成员
     *
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 项目成员
     */
    @Override
    public ProjectMember selectMemberByProjectIdAndUserId(Long projectId, Long userId)
    {
        return projectMemberMapper.selectMemberByProjectIdAndUserId(projectId, userId);
    }

    /**
     * 根据项目ID和角色查询成员列表
     *
     * @param projectId 项目ID
     * @param role 角色
     * @return 成员列表
     */
    @Override
    public List<ProjectMember> selectMembersByProjectIdAndRole(Long projectId, String role)
    {
        return projectMemberMapper.selectMembersByProjectIdAndRole(projectId, role);
    }

    /**
     * 新增项目成员
     *
     * @param projectMember 项目成员
     * @return 结果
     */
    @Override
    @Transactional
    public int insertProjectMember(ProjectMember projectMember)
    {
        // 检查是否已经是成员
        ProjectMember existMember = projectMemberMapper.selectMemberByProjectIdAndUserId(
            projectMember.getProjectId(), projectMember.getUserId());
        if (existMember != null) {
            return 0; // 已经是成员
        }
        
        projectMember.setJoinedTime(new Date());
        projectMember.setCreateBy(SecurityUtils.getNickName());
        projectMember.setCreateTime(DateUtils.getNowDate());
        
        // 设置默认权限
        if (projectMember.getPermissions() == null) {
            setDefaultPermissions(projectMember);
        }
        
        int result = projectMemberMapper.insertProjectMember(projectMember);
        
        if (result > 0) {
            // 更新项目成员数量统计
            projectStatisticsMapper.incrementMemberCount(projectMember.getProjectId(), 1);
        }
        
        return result;
    }

    /**
     * 修改项目成员
     *
     * @param projectMember 项目成员
     * @return 结果
     */
    @Override
    public int updateProjectMember(ProjectMember projectMember)
    {
        projectMember.setUpdateBy(SecurityUtils.getNickName());
        projectMember.setUpdateTime(DateUtils.getNowDate());
        return projectMemberMapper.updateProjectMember(projectMember);
    }

    /**
     * 更新成员角色
     *
     * @param projectId 项目ID
     * @param userId 用户ID
     * @param role 新角色
     * @return 结果
     */
    @Override
    @Transactional
    public int updateMemberRole(Long projectId, Long userId, String role)
    {
        ProjectMember member = projectMemberMapper.selectMemberByProjectIdAndUserId(projectId, userId);
        if (member == null) {
            return 0;
        }
        
        member.setRole(role);
        member.setUpdateTime(new Date());
        
        // 根据新角色设置权限
        setDefaultPermissions(member);
        
        return projectMemberMapper.updateProjectMember(member);
    }

    /**
     * 批量删除项目成员
     *
     * @param ids 需要删除的项目成员主键集合
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteProjectMemberByIds(Long[] ids)
    {
        // 统计每个项目减少的成员数
        Map<Long, Integer> projectMemberCounts = new java.util.HashMap<>();
        
        for (Long id : ids) {
            ProjectMember member = projectMemberMapper.selectProjectMemberById(id);
            if (member != null) {
                projectMemberCounts.merge(member.getProjectId(), 1, Integer::sum);
            }
        }
        
        int result = projectMemberMapper.deleteProjectMemberByIds(ids);
        
        // 更新项目成员数量统计
        for (Map.Entry<Long, Integer> entry : projectMemberCounts.entrySet()) {
            projectStatisticsMapper.decrementMemberCount(entry.getKey(), entry.getValue());
        }
        
        return result;
    }

    /**
     * 删除项目成员信息
     *
     * @param id 项目成员主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteProjectMemberById(Long id)
    {
        ProjectMember member = projectMemberMapper.selectProjectMemberById(id);
        if (member == null) {
            return 0;
        }
        
        int result = projectMemberMapper.deleteProjectMemberById(id);
        
        if (result > 0) {
            // 更新项目成员数量统计
            projectStatisticsMapper.decrementMemberCount(member.getProjectId(), 1);
        }
        
        return result;
    }

    /**
     * 根据项目ID和用户ID删除成员
     *
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteByProjectIdAndUserId(Long projectId, Long userId)
    {
        int result = projectMemberMapper.deleteByProjectIdAndUserId(projectId, userId);
        
        if (result > 0) {
            // 更新项目成员数量统计
            projectStatisticsMapper.decrementMemberCount(projectId, 1);
        }
        
        return result;
    }

    /**
     * 批量添加项目成员
     *
     * @param members 成员列表
     * @return 结果
     */
    @Override
    @Transactional
    public int batchInsertProjectMember(List<ProjectMember> members)
    {
        int result = 0;
        Map<Long, Integer> projectMemberCounts = new java.util.HashMap<>();
        
        for (ProjectMember member : members) {
            // 检查是否已经是成员
            ProjectMember existMember = projectMemberMapper.selectMemberByProjectIdAndUserId(
                member.getProjectId(), member.getUserId());
            if (existMember == null) {
                member.setJoinedTime(new Date());
                member.setCreateTime(new Date());
                
                // 设置默认权限
                if (member.getPermissions() == null) {
                    setDefaultPermissions(member);
                }
                
                int inserted = projectMemberMapper.insertProjectMember(member);
                if (inserted > 0) {
                    result += inserted;
                    projectMemberCounts.merge(member.getProjectId(), 1, Integer::sum);
                }
            }
        }
        
        // 更新项目成员数量统计
        for (Map.Entry<Long, Integer> entry : projectMemberCounts.entrySet()) {
            projectStatisticsMapper.incrementMemberCount(entry.getKey(), entry.getValue());
        }
        
        return result;
    }

    /**
     * 统计项目成员数量
     *
     * @param projectId 项目ID
     * @return 成员数量
     */
    @Override
    public int countMembersByProjectId(Long projectId)
    {
        return projectMemberMapper.countMembersByProjectId(projectId);
    }

    /**
     * 检查用户是否为项目成员
     *
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 是否为成员
     */
    @Override
    public boolean isMember(Long projectId, Long userId)
    {
        ProjectMember member = projectMemberMapper.selectMemberByProjectIdAndUserId(projectId, userId);
        return member != null;
    }

    /**
     * 检查用户是否有指定权限
     *
     * @param projectId 项目ID
     * @param userId 用户ID
     * @param permission 权限
     * @return 是否有权限
     */
    @Override
    public boolean hasPermission(Long projectId, Long userId, String permission)
    {
        ProjectMember member = projectMemberMapper.selectMemberByProjectIdAndUserId(projectId, userId);
        if (member == null) {
            return false;
        }
        
        // 项目所有者拥有所有权限
        if ("owner".equals(member.getRole())) {
            return true;
        }
        
        // 检查具体权限
        if (member.getPermissions() != null) {
            // 检查权限Map中是否包含指定权限
            return Boolean.TRUE.equals(member.getPermissions().get(permission));
        }
        
        // 根据角色判断默认权限
        return hasDefaultPermission(member.getRole(), permission);
    }

    /**
     * 设置默认权限
     *
     * @param member 项目成员
     */
    private void setDefaultPermissions(ProjectMember member)
    {
        String role = member.getRole();
        Map<String, Object> permissions = new java.util.HashMap<>();
        
        switch (role) {
            case "owner":
                permissions.put("read", true);
                permissions.put("write", true);
                permissions.put("delete", true);
                permissions.put("manage", true);
                permissions.put("invite", true);
                break;
            case "admin":
                permissions.put("read", true);
                permissions.put("write", true);
                permissions.put("delete", true);
                permissions.put("invite", true);
                permissions.put("manage", false);
                break;
            case "developer":
                permissions.put("read", true);
                permissions.put("write", true);
                permissions.put("delete", false);
                permissions.put("manage", false);
                permissions.put("invite", false);
                break;
            case "viewer":
                permissions.put("read", true);
                permissions.put("write", false);
                permissions.put("delete", false);
                permissions.put("manage", false);
                permissions.put("invite", false);
                break;
            default:
                permissions.put("read", true);
                permissions.put("write", false);
                permissions.put("delete", false);
                permissions.put("manage", false);
                permissions.put("invite", false);
                break;
        }
        
        member.setPermissions(permissions);
    }

    /**
     * 检查角色默认权限
     *
     * @param role 角色
     * @param permission 权限
     * @return 是否有权限
     */
    private boolean hasDefaultPermission(String role, String permission)
    {
        switch (role) {
            case "owner":
                return true; // 所有者拥有所有权限
            case "admin":
                return !"manage".equals(permission); // 管理员除了manage权限外都有
            case "developer":
                return "read".equals(permission) || "write".equals(permission);
            case "viewer":
                return "read".equals(permission);
            default:
                return false;
        }
    }
} 