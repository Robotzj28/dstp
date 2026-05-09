package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.GitRepositoryMember;
import org.apache.ibatis.annotations.Param;

/**
 * Git仓库成员Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-21
 */
public interface GitRepositoryMemberMapper 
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
    public GitRepositoryMember selectGitRepositoryMemberByRepoAndUser(@Param("repositoryId") String repositoryId, @Param("userId") Long userId);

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
     * 统计仓库成员数量
     * 
     * @param repositoryId 仓库ID
     * @param accessLevel 权限级别
     * @return 成员数量
     */
    public int countMembersByRepoAndLevel(@Param("repositoryId") String repositoryId, @Param("accessLevel") Integer accessLevel);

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
     * 删除Git仓库成员
     * 
     * @param id Git仓库成员主键
     * @return 结果
     */
    public int deleteGitRepositoryMemberById(Long id);

    /**
     * 批量删除Git仓库成员
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGitRepositoryMemberByIds(Long[] ids);

    /**
     * 批量插入Git仓库成员
     * 
     * @param members Git仓库成员列表
     * @return 结果
     */
    public int batchInsertGitRepositoryMembers(List<GitRepositoryMember> members);

    /**
     * 批量更新Git仓库成员
     * 
     * @param members Git仓库成员列表
     * @return 结果
     */
    public int batchUpdateGitRepositoryMembers(List<GitRepositoryMember> members);

    /**
     * 更新成员最后活动时间
     * 
     * @param id 成员ID
     * @return 结果
     */
    public int updateLastActivityTime(Long id);
}
