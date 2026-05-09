package com.ruoyi.dev.service.impl;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Date;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.Repository;
import com.ruoyi.dev.domain.vo.GitUserVo;
import com.ruoyi.dev.service.IGitLabService;
import com.ruoyi.dev.service.IRepositoryService;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.common.core.domain.entity.SysUser;

import org.gitlab4j.api.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.dev.mapper.GitRepositoryMemberMapper;
import com.ruoyi.dev.domain.GitRepositoryMember;
import com.ruoyi.dev.service.IGitRepositoryMemberService;

/**
 * Git仓库成员Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-21
 */
@Service
public class GitRepositoryMemberServiceImpl implements IGitRepositoryMemberService 
{
    @Autowired
    private GitRepositoryMemberMapper gitRepositoryMemberMapper;

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private IRepositoryService repositoryService;

    @Autowired
    private IGitLabService gitLabService;




    /**
     * 查询Git仓库成员
     * 
     * @param id Git仓库成员主键
     * @return Git仓库成员
     */
    @Override
    public GitRepositoryMember selectGitRepositoryMemberById(Long id)
    {
        return gitRepositoryMemberMapper.selectGitRepositoryMemberById(id);
    }

    /**
     * 查询Git仓库成员列表
     * 
     * @param gitRepositoryMember Git仓库成员
     * @return Git仓库成员
     */
    @Override
    public List<GitRepositoryMember> selectGitRepositoryMemberList(GitRepositoryMember gitRepositoryMember)
    {
        return gitRepositoryMemberMapper.selectGitRepositoryMemberList(gitRepositoryMember);
    }

    /**
     * 根据仓库ID和用户ID查询成员
     * 
     * @param repositoryId 仓库ID
     * @param userId 用户ID
     * @return Git仓库成员
     */
    @Override
    public GitRepositoryMember selectGitRepositoryMemberByRepoAndUser(String repositoryId, Long userId)
    {
        return gitRepositoryMemberMapper.selectGitRepositoryMemberByRepoAndUser(repositoryId, userId);
    }

    /**
     * 根据仓库ID查询成员列表
     * 
     * @param repositoryId 仓库ID
     * @return Git仓库成员集合
     */
    @Override
    public List<GitRepositoryMember> selectGitRepositoryMembersByRepoId(String repositoryId)
    {
        return gitRepositoryMemberMapper.selectGitRepositoryMembersByRepoId(repositoryId);
    }

    /**
     * 根据用户ID查询仓库成员列表
     * 
     * @param userId 用户ID
     * @return Git仓库成员集合
     */
    @Override
    public List<GitRepositoryMember> selectGitRepositoryMembersByUserId(Long userId)
    {
        return gitRepositoryMemberMapper.selectGitRepositoryMembersByUserId(userId);
    }

    /**
     * 新增Git仓库成员
     * 
     * @param gitRepositoryMember Git仓库成员
     * @return 结果
     */
    @Override
    public int insertGitRepositoryMember(GitRepositoryMember gitRepositoryMember)
    {
        gitRepositoryMember.setCreateTime(DateUtils.getNowDate());
        gitRepositoryMember.setCreateBy(SecurityUtils.getUsername());
        gitRepositoryMember.setJoinedAt(DateUtils.getNowDate());
        gitRepositoryMember.setDelFlag("0");
        if (StringUtils.isEmpty(gitRepositoryMember.getStatus())) {
            gitRepositoryMember.setStatus("active");
        }
        return gitRepositoryMemberMapper.insertGitRepositoryMember(gitRepositoryMember);
    }

    /**
     * 修改Git仓库成员
     * 
     * @param gitRepositoryMember Git仓库成员
     * @return 结果
     */
    @Override
    public int updateGitRepositoryMember(GitRepositoryMember gitRepositoryMember)
    {
        Repository repository = repositoryService.selectRepositoryById(gitRepositoryMember.getRepositoryId());
        if (repository == null) {
            throw new RuntimeException("仓库信息不存在");
        }
        if (StringUtils.isNotNull(gitRepositoryMember.getGitUserId()) && StringUtils.isNotNull(repository.getGitProjectId())) {
            gitLabService.initClient(repository.getGitServerUrl(), repository.getUserName(), repository.getPassword());
            //修改项目成员并授权
            GitUserVo gitUserVo = new GitUserVo();
            gitUserVo.setProjectId(String.valueOf(repository.getGitProjectId()));
            gitUserVo.setUserId(gitRepositoryMember.getGitUserId());
            gitUserVo.setAccessLevel(gitRepositoryMember.getAccessLevel());
            gitUserVo.setExpiresAt(gitRepositoryMember.getExpiresAt());
            this.gitLabService.updateGitProjectMember(gitUserVo);
            //关闭连接
            this.gitLabService.closeGitClient();
        }
        gitRepositoryMember.setUpdateTime(DateUtils.getNowDate());
        gitRepositoryMember.setUpdateBy(SecurityUtils.getUsername());
        return gitRepositoryMemberMapper.updateGitRepositoryMember(gitRepositoryMember);
    }

    /**
     * 批量删除Git仓库成员
     * 
     * @param ids 需要删除的Git仓库成员主键
     * @return 结果
     */
    @Override
    public int deleteGitRepositoryMemberByIds(Long[] ids)
    {
        return gitRepositoryMemberMapper.deleteGitRepositoryMemberByIds(ids);
    }

    /**
     * 删除Git仓库成员信息
     * 
     * @param id Git仓库成员主键
     * @return 结果
     */
    @Override
    public int deleteGitRepositoryMemberById(Long id)
    {
        GitRepositoryMember gitRepositoryMember = gitRepositoryMemberMapper.selectGitRepositoryMemberById(id);
        if (StringUtils.isNull(gitRepositoryMember)) {
            throw new RuntimeException("仓库用户信息不存在");
        }
        Repository repository = repositoryService.selectRepositoryById(gitRepositoryMember.getRepositoryId());
        if (StringUtils.isNull(repository)) {
            throw new RuntimeException("仓库信息不存在");
        }
       /* Member member = gitLabService.getMember(repository.getProjectId(), gitRepositoryMember.getGitUserId());
        System.out.println(member);*/
        if (StringUtils.isNotNull(repository.getGitProjectId()) && StringUtils.isNotNull(gitRepositoryMember.getGitUserId())) {
            gitLabService.initClient(repository.getGitServerUrl(), repository.getUserName(), repository.getPassword());
            GitUserVo gitUserVo = new GitUserVo();
            gitUserVo.setProjectId(String.valueOf(repository.getGitProjectId()));
            gitUserVo.setUserId(gitRepositoryMember.getGitUserId());
            this.gitLabService.deleteGitProjectMember(gitUserVo);
            this.gitLabService.closeGitClient();
        }
        return gitRepositoryMemberMapper.deleteGitRepositoryMemberById(id);
    }

    /**
     * 添加仓库成员（通过手机号）
     * 
     * @return 结果
     */
    @Override
    public int addMemberByPhone(GitRepositoryMember gitRepositoryMember)
    {
        // 根据手机号查询用户
        SysUser sysUser = sysUserMapper.getUserByPhone(gitRepositoryMember.getPhonenumber());
        if (sysUser == null) {
            throw new RuntimeException("手机号对应的用户不存在");
        }
        if (sysUser.getEmail() == null) {
            throw new RuntimeException("该用户的邮箱信息未维护");
        }
        // 检查用户是否已经是仓库成员
        GitRepositoryMember existingMember = gitRepositoryMemberMapper.selectGitRepositoryMemberByRepoAndUser(gitRepositoryMember.getRepositoryId(), sysUser.getUserId());
        if (existingMember != null) {
            throw new RuntimeException("用户已经是该仓库的成员");
        }
        Repository repository = repositoryService.selectRepositoryById(gitRepositoryMember.getRepositoryId());
        if (repository == null) {
            throw new RuntimeException("仓库信息不存在");
        }

        gitLabService.initClient(repository.getGitServerUrl(), repository.getUserName(), repository.getPassword());
        //查询是否已存在git account
        User gituser = this.gitLabService.getGitUserInfo(sysUser.getPhonenumber());
        if (gituser == null) {
            throw new ServiceException("当前用户未注册Git账号");
            /*GitUserVo gitUserVo = new GitUserVo();
            gitUserVo.setUserName(sysUser.getPhonenumber());
            gitUserVo.setEmail(sysUser.getEmail());
            gitUserVo.setName(sysUser.getNickName());
            gitUserVo.setPassword("12345678");//默认密码
            gitUserVo.setUserId(sysUser.getUserId());
            RyUser ryUser = this.gitLabService.addGitUser(gitUserVo);
            gitUserId = ryUser.getId();*/
        }
        Long gitUserId = gituser.getId();
        //添加项目成员并授权
        GitUserVo gitUserVo = new GitUserVo();
        gitUserVo.setProjectId(String.valueOf(repository.getGitProjectId()));
        gitUserVo.setUserId(gitUserId);
        gitUserVo.setAccessLevel(gitRepositoryMember.getAccessLevel());// DEVELOPER 开发角色
        gitUserVo.setExpiresAt(gitRepositoryMember.getExpiresAt());
        this.gitLabService.addGitProjectMember(gitUserVo);
        //关闭连接
        this.gitLabService.closeGitClient();

        // 创建新成员记录
        gitRepositoryMember.setUserId(sysUser.getUserId());
        gitRepositoryMember.setGitUserId(gitUserId);
        gitRepositoryMember.setUserName(sysUser.getUserName());
        gitRepositoryMember.setStatus("active");
        gitRepositoryMember.setInvitedBy(SecurityUtils.getUserId());
        int result = insertGitRepositoryMember(gitRepositoryMember);
        return result;
    }

    /**
     * 批量添加成员
     * 
     * @param repositoryId 仓库ID
     * @param members 成员列表
     * @param sendNotification 是否发送通知
     * @return 批量操作结果
     */
    @Override
    @Transactional
    public Object batchAddMembers(String repositoryId, List<GitRepositoryMember> members, boolean sendNotification)
    {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> results = new ArrayList<>();
        int successCount = 0;
        int failedCount = 0;

        for (GitRepositoryMember member : members) {
            Map<String, Object> itemResult = new HashMap<>();
            itemResult.put("userId", member.getUserId());
            
            try {
                // 检查用户是否已存在
                GitRepositoryMember existingMember = gitRepositoryMemberMapper.selectGitRepositoryMemberByRepoAndUser(repositoryId, member.getUserId());
                if (existingMember != null) {
                    itemResult.put("status", "failed");
                    itemResult.put("reason", "用户已存在");
                    failedCount++;
                } else {
                    member.setRepositoryId(repositoryId);
                    member.setInvitedBy(SecurityUtils.getUserId());
                    insertGitRepositoryMember(member);
                    itemResult.put("status", "success");
                    itemResult.put("id", member.getId());
                    successCount++;
                }
            } catch (Exception e) {
                itemResult.put("status", "failed");
                itemResult.put("reason", e.getMessage());
                failedCount++;
            }
            
            results.add(itemResult);
        }

        result.put("total", members.size());
        result.put("success", successCount);
        result.put("failed", failedCount);
        result.put("results", results);

        return result;
    }

    /**
     * 批量更新成员权限
     *
     * @param members 成员列表
     * @return 批量操作结果
     */
    @Override
    @Transactional
    public Object batchUpdateMembers(List<GitRepositoryMember> members)
    {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> results = new ArrayList<>();
        int successCount = 0;
        int failedCount = 0;

        for (GitRepositoryMember member : members) {
            Map<String, Object> itemResult = new HashMap<>();
            itemResult.put("id", member.getId());

            try {
                updateGitRepositoryMember(member);
                itemResult.put("status", "success");
                successCount++;
            } catch (Exception e) {
                itemResult.put("status", "failed");
                itemResult.put("reason", e.getMessage());
                failedCount++;
            }

            results.add(itemResult);
        }

        result.put("total", members.size());
        result.put("success", successCount);
        result.put("failed", failedCount);
        result.put("results", results);

        return result;
    }

    /**
     * 批量移除成员
     * 
     * @param ids 成员ID列表
     * @param reason 移除原因
     * @return 批量操作结果
     */
    @Override
    @Transactional
    public Object batchRemoveMembers(Long[] ids, String reason)
    {
        Map<String, Object> result = new HashMap<>();
        int successCount = 0;
        int failedCount = 0;

        for (Long id : ids) {
            try {
                // 检查是否可以移除该成员
                GitRepositoryMember member = gitRepositoryMemberMapper.selectGitRepositoryMemberById(id);
                if (member != null) {
                    // TODO: 检查权限级别，不能移除权限级别更高的成员
                    deleteGitRepositoryMemberById(id);
                    successCount++;
                } else {
                    failedCount++;
                }
            } catch (Exception e) {
                failedCount++;
            }
        }

        result.put("total", ids.length);
        result.put("success", successCount);
        result.put("failed", failedCount);
        result.put("removedAt", DateUtils.getNowDate());

        return result;
    }

    /**
     * 检查用户对仓库的权限
     * 
     * @param userId 用户ID
     * @param repositoryId 仓库ID
     * @param requiredLevel 所需权限级别
     * @return 是否有权限
     */
    @Override
    public boolean checkUserPermission(Long userId, String repositoryId, Integer requiredLevel)
    {
        GitRepositoryMember member = gitRepositoryMemberMapper.selectGitRepositoryMemberByRepoAndUser(repositoryId, userId);
        if (member == null || !"active".equals(member.getStatus())) {
            return false;
        }
        
        // 检查权限过期时间
        if (member.getExpiresAt() != null && member.getExpiresAt().before(new Date())) {
            return false;
        }
        
        return member.getAccessLevel() >= requiredLevel;
    }

    /**
     * 获取用户在仓库中的权限级别
     * 
     * @param userId 用户ID
     * @param repositoryId 仓库ID
     * @return 权限级别
     */
    @Override
    public Integer getUserAccessLevel(Long userId, String repositoryId)
    {
        GitRepositoryMember member = gitRepositoryMemberMapper.selectGitRepositoryMemberByRepoAndUser(repositoryId, userId);
        return member != null ? member.getAccessLevel() : null;
    }

    /**
     * 统计仓库成员数量
     * 
     * @param repositoryId 仓库ID
     * @param accessLevel 权限级别（可选）
     * @return 成员数量
     */
    @Override
    public int countMembersByRepoAndLevel(String repositoryId, Integer accessLevel)
    {
        return gitRepositoryMemberMapper.countMembersByRepoAndLevel(repositoryId, accessLevel);
    }

    /**
     * 更新成员最后活动时间
     * 
     * @param id 成员ID
     * @return 结果
     */
    @Override
    public int updateLastActivityTime(Long id)
    {
        return gitRepositoryMemberMapper.updateLastActivityTime(id);
    }

    /**
     * 验证权限级别是否有效
     * 
     * @param accessLevel 权限级别
     * @return 是否有效
     */
    private boolean isValidAccessLevel(Integer accessLevel)
    {
        return accessLevel != null && (accessLevel == 10 || accessLevel == 20 || accessLevel == 30 || accessLevel == 40 || accessLevel == 50);
    }
}
