package com.ruoyi.dev.service.impl;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Objects;
import java.util.Collections;
import java.util.stream.Collectors;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.ChineseCharacterUtil;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.common.vo.RyProject;
import com.ruoyi.common.vo.RyUser;
import com.ruoyi.dev.domain.vo.GitUserVo;
import com.ruoyi.dev.service.IGitLabService;
import com.ruoyi.system.service.ISysUserService;
import org.gitlab4j.api.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.dev.mapper.RepositoryMapper;
import com.ruoyi.dev.domain.Repository;
import com.ruoyi.dev.service.IRepositoryService;
import com.ruoyi.dev.service.IProjectService;
import com.ruoyi.dev.domain.Project;

/**
 * 仓库信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
@Service
public class RepositoryServiceImpl implements IRepositoryService 
{
    @Autowired
    private RepositoryMapper repositoryMapper;

    @Autowired
    private IGitLabService gitLabService;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private IProjectService projectService;

    /**
     * 查询仓库信息
     * 
     * @param id 仓库信息主键
     * @return 仓库信息
     */
    @Override
    public Repository selectRepositoryById(String id)
    {
        return repositoryMapper.selectRepositoryById(id);
    }

    /**
     * 查询仓库信息列表
     * 
     * @param repository 仓库信息
     * @return 仓库信息
     */
    @Override
    public List<Repository> selectRepositoryList(Repository repository)
    {
        String userName = SecurityUtils.getUsername();
        repository.setCreateUser(userName);
        List<Repository> repositories = repositoryMapper.selectRepositoryList(repository);
        if (StringUtils.isEmpty(repositories)) {
            return repositories;
        }

        // 查询我创建的项目列表，并映射项目ID到项目名称
        Long userId = SecurityUtils.getUserId();
        List<Project> myProjects = projectService.selectMyCreatedProjects(userId, null, null);
        Map<Long, String> projectNameMap = (myProjects == null ? Collections.<Project>emptyList() : myProjects)
                .stream()
                .filter(Objects::nonNull)
                .filter(p -> p.getId() != null)
                .collect(Collectors.toMap(
                        Project::getId,
                        Project::getName,
                        (first, second) -> first,
                        HashMap::new
                ));
        // 遍历repositories，通过项目ID设置项目名称
        for (Repository repoItem : repositories) {
            if (repoItem != null && repoItem.getProjectId() != null) {
                String pname = projectNameMap.get(repoItem.getProjectId());
                if (pname != null) {
                    repoItem.setProjectName(pname);
                }
            }
        }
        return repositories;
    }

    /**
     * 新增仓库信息
     * 
     * @param repository 仓库信息
     * @return 结果
     */
    @Override
    public int insertRepository(Repository repository)
    {
        Long userId = SecurityUtils.getUserId();
        SysUser sysUser = userService.selectUserById(userId);
        if (StringUtils.isNull(sysUser)) {
            throw new ServiceException("当前登录人信息不存在");
        }
        // 生成ID
        repository.setId(IdUtils.fastSimpleUUID());
        // 设置创建时间
        repository.setCreateTimeMillis(System.currentTimeMillis());
        repository.setRepoType(0);
        repository.setProtocol(0);
        repository.setWorkspaceId("DEFAULT");
        if (StringUtils.isNull(repository.getTimeout())) {
            repository.setTimeout(10);
        }
        repository.setCreateUser(SecurityUtils.getUsername());
        // 设置修改时间
        repository.setModifyTimeMillis(System.currentTimeMillis());
        try{
            gitLabService.initClient(repository.getGitServerUrl(), repository.getUserName(), repository.getPassword());
        }catch (Exception e) {
            e.printStackTrace();
            throw new ServiceException("Git连接失败");
        }finally {
            this.gitLabService.closeGitClient();
        }
        try{
            RyProject pj = new RyProject();
            String name = repository.getName();
            // 清理项目名称，移除特殊字符，确保符合GitLab规范
            String sanitizedName = ChineseCharacterUtil.sanitizeProjectName(name);
            pj.setName(sanitizedName);
            pj.setDescription(name);

            // 清理项目路径，转换为小写，用连字符替换空格和特殊字符
            String sanitizedPath = ChineseCharacterUtil.sanitizeProjectPath(name);
            pj.setPath(sanitizedPath);
            pj.setPublic(false);//私有项目
            RyProject ryProject = this.gitLabService.addGitProject(pj);
            repository.setGitProjectId(ryProject.getId());//设置仓库项目ID
            repository.setGitUrl(pj.getHttpUrlToRepo());//设置项目仓库url
        }catch (Exception e) {
            e.printStackTrace();
            throw new ServiceException("仓库已存在相同的项目名");
        }finally {
            this.gitLabService.closeGitClient();
        }
        //新增仓库的时候将初始化当前登录人的git账号
       /* User gituser = this.gitLabService.getGitUserInfo(repository.getUserName());
        if (gituser == null) {
            throw new ServiceException("当前用户未注册Git账号");
            GitUserVo gitUserVo = new GitUserVo();
            gitUserVo.setUserName(repository.getUserName());
            gitUserVo.setEmail(sysUser.getEmail());
            gitUserVo.setName(sysUser.getNickName());
            gitUserVo.setPassword(repository.getPassword());//默认密码
            gitUserVo.setUserId(sysUser.getUserId());
            this.gitLabService.addGitUser(gitUserVo);
        }else {
            //校验这个账号密码
            boolean b = gitLabService.testConnect(repository.getGitServerUrl(), repository.getUserName(), repository.getPassword());
            if (!b) {
                throw new ServiceException("密码错误");
            }
        }
        this.gitLabService.closeGitClient();*/
        return repositoryMapper.insertRepository(repository);
    }

    /**
     * 修改仓库信息
     * 
     * @param repository 仓库信息
     * @return 结果
     */
    @Override
    public int updateRepository(Repository repository)
    {
        Long userId = SecurityUtils.getUserId();
        SysUser sysUser = userService.selectUserById(userId);
        if (StringUtils.isNull(sysUser)) {
            throw new ServiceException("当前登录人信息不存在");
        }
        // 生成ID
        if (StringUtils.isEmpty(repository.getId())) {
            repository.setId(IdUtils.fastSimpleUUID());
        }
        repository.setRepoType(0);
        repository.setProtocol(0);
        repository.setWorkspaceId("DEFAULT");
        if (StringUtils.isNull(repository.getTimeout())) {
            repository.setTimeout(10);
        }
        // 设置修改时间
        repository.setModifyTimeMillis(System.currentTimeMillis());
        try{
            gitLabService.initClient(repository.getGitServerUrl(), repository.getUserName(), repository.getPassword());
        }catch (Exception e) {
            e.printStackTrace();
            throw new ServiceException("Git连接失败");
        }finally {
            this.gitLabService.closeGitClient();
        }
        //新增仓库的时候将初始化当前登录人的git账号
       /* User gituser = this.gitLabService.getGitUserInfo(repository.getUserName());
        if (gituser == null) {
            throw new ServiceException("当前账号未注册Git账号");
            GitUserVo gitUserVo = new GitUserVo();
            gitUserVo.setUserName(repository.getUserName());
            gitUserVo.setEmail(sysUser.getEmail());
            gitUserVo.setName(sysUser.getNickName());
            gitUserVo.setPassword(repository.getPassword());//默认密码
            gitUserVo.setUserId(sysUser.getUserId());
            this.gitLabService.addGitUser(gitUserVo);
        }else {
            //校验这个账号密码
            boolean b = gitLabService.testConnect(repository.getGitServerUrl(), repository.getUserName(), repository.getPassword());
            if (!b) {
                throw new ServiceException("密码错误");
            }
        }*/
        // 设置修改时间
        repository.setModifyTimeMillis(System.currentTimeMillis());
        return repositoryMapper.updateRepository(repository);
    }

    /**
     * 批量删除仓库信息
     * 
     * @param ids 需要删除的仓库信息主键
     * @return 结果
     */
    @Override
    public int deleteRepositoryByIds(String[] ids)
    {
        return repositoryMapper.deleteRepositoryByIds(ids);
    }

    /**
     * 删除仓库信息信息
     * 
     * @param id 仓库信息主键
     * @return 结果
     */
    @Override
    public int deleteRepositoryById(String id)
    {
        Repository repository = repositoryMapper.selectRepositoryById(id);
        if (StringUtils.isNull(repository)) {
            return 0;
        }
        
        boolean shouldDeleteFromDb = false;
        
        if (StringUtils.isNotNull(repository.getGitProjectId())) {
            try {
                gitLabService.initClient(repository.getGitServerUrl(), repository.getUserName(), repository.getPassword());
                //先判断当前git仓库是否已经被删除了
                Boolean aBoolean = gitLabService.projectIsExist(repository.getGitProjectId());
                if (aBoolean) {
                    gitLabService.deleteGitProject(repository.getGitProjectId().toString());
                    shouldDeleteFromDb = true;
                }
            } catch (Exception e) {
                // 捕获异常，检查是否为404 Project Not Found异常
                String errorMsg = e.getMessage();
                System.out.println("删除Git仓库时发生异常: " + errorMsg);
                
                // 只有在出现404 Project Not Found异常时才删除数据库记录
                if (errorMsg != null && errorMsg.contains("Project Not Found")) {
                    System.out.println("检测到404 Project Not Found异常，将删除数据库记录");
                    shouldDeleteFromDb = true;
                } else {
                    // 其他类型的异常，不删除数据库记录
                    System.out.println("非404异常，不删除数据库记录");
                    shouldDeleteFromDb = false;
                }
            } finally {
                // 确保关闭GitLab客户端连接
                try {
                    gitLabService.closeGitClient();
                } catch (Exception ex) {
                    // 忽略关闭连接时的异常
                }
            }
        } else {
            // 如果没有GitProjectId，也应该删除数据库记录
            shouldDeleteFromDb = true;
        }
        
        // 只有在应该删除的情况下才执行数据库记录的删除
        if (shouldDeleteFromDb) {
            return repositoryMapper.deleteRepositoryById(id);
        } else {
            return 0;
        }
    }

    /**
     * 根据仓库名称查询仓库信息
     * 
     * @param name 仓库名称
     * @return 仓库信息
     */
    @Override
    public Repository selectRepositoryByName(String name)
    {
        return repositoryMapper.selectRepositoryByName(name);
    }

    /**
     * 根据Git地址查询仓库信息
     * 
     * @param gitUrl Git地址
     * @return 仓库信息
     */
    @Override
    public Repository selectRepositoryByGitUrl(String gitUrl)
    {
        return repositoryMapper.selectRepositoryByGitUrl(gitUrl);
    }

    /**
     * 根据工作空间ID查询仓库列表
     * 
     * @param workspaceId 工作空间ID
     * @return 仓库信息集合
     */
    @Override
    public List<Repository> selectRepositoryListByWorkspaceId(String workspaceId)
    {
        return repositoryMapper.selectRepositoryListByWorkspaceId(workspaceId);
    }

    /**
     * 检查仓库名称是否唯一
     * 
     * @param repository 仓库信息
     * @return 结果
     */
    @Override
    public String checkRepositoryNameUnique(Repository repository)
    {
        String id = StringUtils.isNull(repository.getId()) ? "-1" : repository.getId();
        Repository info = repositoryMapper.selectRepositoryByName(repository.getName());
        if (StringUtils.isNotNull(info) && !info.getId().equals(id))
        {
            return "1";
        }
        return "0";
    }

    /**
     * 检查Git地址是否唯一
     * 
     * @param repository 仓库信息
     * @return 结果
     */
    @Override
    public String checkRepositoryGitUrlUnique(Repository repository)
    {
        String id = StringUtils.isNull(repository.getId()) ? "-1" : repository.getId();
        Repository info = repositoryMapper.selectRepositoryByGitUrl(repository.getGitUrl());
        if (StringUtils.isNotNull(info) && !info.getId().equals(id))
        {
            return "1";
        }
        return "0";
    }

    /**
     * 根据分组查询仓库列表
     * 
     * @param group 分组名称
     * @return 仓库信息集合
     */
    @Override
    public List<Repository> selectRepositoryListByGroup(String group)
    {
        return repositoryMapper.selectRepositoryListByGroup(group);
    }

    /**
     * 根据项目ID查询仓库列表
     * 
     * @param projectId 项目ID
     * @return 仓库信息集合
     */
    @Override
    public List<Repository> selectRepositoryListByProjectId(Long projectId)
    {
        return repositoryMapper.selectRepositoryListByProjectId(projectId);
    }
}
