package com.ruoyi.dev.service;

import java.util.List;
import com.ruoyi.dev.domain.ProjectMember;

/**
 * 项目成员Service接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface IProjectMemberService 
{
    /**
     * 查询项目成员
     *
     * @param id 项目成员主键
     * @return 项目成员
     */
    public ProjectMember selectProjectMemberById(Long id);

    /**
     * 查询项目成员列表
     *
     * @param projectMember 项目成员
     * @return 项目成员集合
     */
    public List<ProjectMember> selectProjectMemberList(ProjectMember projectMember);

    /**
     * 根据项目ID查询成员列表
     *
     * @param projectId 项目ID
     * @return 成员列表
     */
    public List<ProjectMember> selectMembersByProjectId(Long projectId);

    /**
     * 根据项目ID和用户ID查询成员
     *
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 项目成员
     */
    public ProjectMember selectMemberByProjectIdAndUserId(Long projectId, Long userId);

    /**
     * 根据项目ID和角色查询成员列表
     *
     * @param projectId 项目ID
     * @param role 角色
     * @return 成员列表
     */
    public List<ProjectMember> selectMembersByProjectIdAndRole(Long projectId, String role);

    /**
     * 新增项目成员
     *
     * @param projectMember 项目成员
     * @return 结果
     */
    public int insertProjectMember(ProjectMember projectMember);

    /**
     * 修改项目成员
     *
     * @param projectMember 项目成员
     * @return 结果
     */
    public int updateProjectMember(ProjectMember projectMember);

    /**
     * 更新成员角色
     *
     * @param projectId 项目ID
     * @param userId 用户ID
     * @param role 新角色
     * @return 结果
     */
    public int updateMemberRole(Long projectId, Long userId, String role);

    /**
     * 批量删除项目成员
     *
     * @param ids 需要删除的项目成员主键集合
     * @return 结果
     */
    public int deleteProjectMemberByIds(Long[] ids);

    /**
     * 删除项目成员信息
     *
     * @param id 项目成员主键
     * @return 结果
     */
    public int deleteProjectMemberById(Long id);

    /**
     * 根据项目ID和用户ID删除成员
     *
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteByProjectIdAndUserId(Long projectId, Long userId);

    /**
     * 批量添加项目成员
     *
     * @param members 成员列表
     * @return 结果
     */
    public int batchInsertProjectMember(List<ProjectMember> members);

    /**
     * 统计项目成员数量
     *
     * @param projectId 项目ID
     * @return 成员数量
     */
    public int countMembersByProjectId(Long projectId);

    /**
     * 检查用户是否为项目成员
     *
     * @param projectId 项目ID
     * @param userId 用户ID
     * @return 是否为成员
     */
    public boolean isMember(Long projectId, Long userId);

    /**
     * 检查用户是否有指定权限
     *
     * @param projectId 项目ID
     * @param userId 用户ID
     * @param permission 权限
     * @return 是否有权限
     */
    public boolean hasPermission(Long projectId, Long userId, String permission);
} 