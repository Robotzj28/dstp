package com.ruoyi.dev.service;

import java.util.List;
import com.ruoyi.dev.domain.GitRepositoryMember;

/**
 * Git仓库成员Service接口
 * 
 * @author ruoyi
 * @date 2024-01-21
 */
public interface IGitRepositoryMemberService 
{
    /**
     * 查询Git仓库成员
     * 
     * @param id Git仓库成员主键
     * @return Git仓库成员
     */
    public GitRepositoryMember selectGitRepositoryMemberById(Long id);

    /**
     * 查询Git仓库成员列表
     * 
     * @param gitRepositoryMember Git仓库成员
     * @return Git仓库成员集合
     */
    public List<GitRepositoryMember> selectGitRepositoryMemberList(GitRepositoryMember gitRepositoryMember);

    /**
     * 根据仓库ID和用户ID查询成员
     * 
     * @param repositoryId 仓库ID
     * @param userId 用户ID
     * @return Git仓库成员
     */
    public GitRepositoryMember selectGitRepositoryMemberByRepoAndUser(String repositoryId, Long userId);

    /**
     * 根据仓库ID查询成员列表
     * 
     * @param repositoryId 仓库ID
     * @return Git仓库成员集合
     */
    public List<GitRepositoryMember> selectGitRepositoryMembersByRepoId(String repositoryId);

    /**
     * 根据用户ID查询仓库成员列表
     * 
     * @param userId 用户ID
     * @return Git仓库成员集合
     */
    public List<GitRepositoryMember> selectGitRepositoryMembersByUserId(Long userId);

    /**
     * 新增Git仓库成员
     * 
     * @param gitRepositoryMember Git仓库成员
     * @return 结果
     */
    public int insertGitRepositoryMember(GitRepositoryMember gitRepositoryMember);

    /**
     * 修改Git仓库成员
     * 
     * @param gitRepositoryMember Git仓库成员
     * @return 结果
     */
    public int updateGitRepositoryMember(GitRepositoryMember gitRepositoryMember);

    /**
     * 批量删除Git仓库成员
     * 
     * @param ids 需要删除的Git仓库成员主键集合
     * @return 结果
     */
    public int deleteGitRepositoryMemberByIds(Long[] ids);

    /**
     * 删除Git仓库成员信息
     * 
     * @param id Git仓库成员主键
     * @return 结果
     */
    public int deleteGitRepositoryMemberById(Long id);

    /**
     * 添加仓库成员（通过手机号）
     * 
     * @param repositoryId 仓库ID
     * @param phoneNumber 手机号码
     * @param password Git访问密码
     * @param accessLevel 权限级别
     * @param expiresAt 过期时间
     * @param sendNotification 是否发送通知
     * @return 结果
     */
    public int addMemberByPhone(GitRepositoryMember gitRepositoryMember);

    /**
     * 批量添加成员
     * 
     * @param repositoryId 仓库ID
     * @param members 成员列表
     * @param sendNotification 是否发送通知
     * @return 批量操作结果
     */
    public Object batchAddMembers(String repositoryId, List<GitRepositoryMember> members, boolean sendNotification);

    /**
     * 批量更新成员权限
     * 
     * @param members 成员列表
     * @return 批量操作结果
     */
    public Object batchUpdateMembers(List<GitRepositoryMember> members);

    /**
     * 批量移除成员
     * 
     * @param ids 成员ID列表
     * @param reason 移除原因
     * @return 批量操作结果
     */
    public Object batchRemoveMembers(Long[] ids, String reason);

    /**
     * 检查用户对仓库的权限
     * 
     * @param userId 用户ID
     * @param repositoryId 仓库ID
     * @param requiredLevel 所需权限级别
     * @return 是否有权限
     */
    public boolean checkUserPermission(Long userId, String repositoryId, Integer requiredLevel);

    /**
     * 获取用户在仓库中的权限级别
     * 
     * @param userId 用户ID
     * @param repositoryId 仓库ID
     * @return 权限级别
     */
    public Integer getUserAccessLevel(Long userId, String repositoryId);

    /**
     * 统计仓库成员数量
     * 
     * @param repositoryId 仓库ID
     * @param accessLevel 权限级别（可选）
     * @return 成员数量
     */
    public int countMembersByRepoAndLevel(String repositoryId, Integer accessLevel);

    /**
     * 更新成员最后活动时间
     * 
     * @param id 成员ID
     * @return 结果
     */
    public int updateLastActivityTime(Long id);
}
