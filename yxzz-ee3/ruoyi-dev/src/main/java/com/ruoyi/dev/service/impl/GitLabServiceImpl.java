package com.ruoyi.dev.service.impl;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.service.impl.GitLabApiService;
import com.ruoyi.common.vo.RyProject;
import com.ruoyi.common.vo.RyUser;
import com.ruoyi.dev.domain.vo.GitPushVo;
import com.ruoyi.dev.domain.vo.GitUserVo;
import com.ruoyi.dev.service.IGitLabService;
import org.gitlab4j.api.GitLabApi;
import org.gitlab4j.api.GitLabApiException;
import org.gitlab4j.api.models.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.io.File;
import java.util.List;

/**
 * @Author: keynes
 * @CreateTime: 2024-03-27  16:33
 * @Description: TODO
 **/
@Service
@Transactional(rollbackFor = Exception.class)
public class GitLabServiceImpl implements IGitLabService {

    @Autowired
    private GitLabApiService gitLabApiService;

    @Override
    public List<RyProject> queryGitProjectList() {
        try {
            return this.gitLabApiService.queryProjects();
        } catch (GitLabApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public RyProject addGitProject(RyProject project) {
        try {
            return this.gitLabApiService.createProject(project);
        } catch (GitLabApiException e) {
            e.printStackTrace();
            throw new ServiceException("仓库已存在相同的项目名");
        }
    }

    @Override
    public RyProject addGitProjectByTemp(RyProject project) {
        try {
            return this.gitLabApiService.createProjectByTemp(project);
        } catch (GitLabApiException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteGitProject(String projectId) {
        try {
            this.gitLabApiService.deleteProject(projectId);
        } catch (GitLabApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Boolean projectIsExist(Long projectId) {
        try {
            return this.gitLabApiService.projectIsExist(projectId);
        } catch (GitLabApiException e) {
            e.printStackTrace();
        }
        return true;
    }

    @Override
    public void addGitProjectMember(GitUserVo userVo) {
        try {
            if (userVo.getExpiresAt() == null) {
                this.gitLabApiService.addProjectMember(userVo.getProjectId(),userVo.getUserId(),userVo.getAccessLevel());
            }else {
                this.gitLabApiService.addProjectMember(userVo.getProjectId(),userVo.getUserId(),userVo.getAccessLevel(),userVo.getExpiresAt());
            }

        } catch (GitLabApiException e) {
            e.printStackTrace();
            throw new ServiceException("仓库或者用户不存在");
        }
    }

    @Override
    public Member getMember(Long projectId,Long userId) {
        try {
            Member member = this.gitLabApiService.getMember(projectId, userId);
            return member;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServiceException("仓库或者用户不存在");
        }
    }

    @Override
    public void updateGitProjectMember(GitUserVo userVo) {
        try {
            if (userVo.getExpiresAt() == null) {
                this.gitLabApiService.updateProjectMember(userVo.getProjectId(),userVo.getUserId(),userVo.getAccessLevel());
            }else {
                this.gitLabApiService.updateProjectMember(userVo.getProjectId(),userVo.getUserId(),userVo.getAccessLevel(),userVo.getExpiresAt());
            }
        } catch (GitLabApiException e) {
            throw new ServiceException("仓库或者用户不存在");
        }
    }

    @Override
    public void deleteGitProjectMember(GitUserVo userVo) {
        try {
            this.gitLabApiService.removeProjectMember(userVo.getProjectId(),userVo.getUserId());
        } catch (GitLabApiException e) {
            throw new ServiceException("仓库或者用户不存在");
        }
    }

    @Override
    public RyUser addGitUser(GitUserVo userVo) {
        try {
            RyUser ryUser = new RyUser();
            ryUser.setName(userVo.getName());
            ryUser.setEmail(userVo.getEmail());
            ryUser.setUsername(userVo.getUserName());
            return this.gitLabApiService.createGitUser(ryUser,userVo.getPassword());
        } catch (GitLabApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteGitUser(String userId) {
        try {
            this.gitLabApiService.removeGitUser(userId);
        } catch (GitLabApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public User getGitUserInfo(String username) {
        try {
            return this.gitLabApiService.getGitUserInfo(username);
        } catch (GitLabApiException e) {
            throw new RuntimeException(e);
        }
    }

    public User getUserByEmail(String email) {
        try {
            return this.gitLabApiService.getUserByEmail(email);
        } catch (GitLabApiException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }



    @Override
    public void pushCodeToGit(String projectId, String codeRootFilePath) {
        try {
            this.gitLabApiService.pushCodeToGit(projectId,new File(codeRootFilePath));
        } catch (GitLabApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void pushFileToGit(GitPushVo pushVo) {
        try {
            this.gitLabApiService.pushCodeToGit(pushVo.getProjectId(),
                    pushVo.getFileContent(),
                    pushVo.getFilePath(),
                    pushVo.getAction() == 0 ? CommitAction.Action.CREATE : CommitAction.Action.UPDATE,
                    pushVo.getBranch(),
                    pushVo.getCommitMsg());
        } catch (GitLabApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void pushCodeToGit(Long projectId, String branch, List<CommitAction> list, String commitMsg) {
        try {
            this.gitLabApiService.pushCodeToGit(projectId,branch,list,commitMsg);
        } catch (GitLabApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Commit> queryBranchCommits(Long projectId, String branch) {
        try {
            return this.gitLabApiService.queryBranchCommits(projectId,branch);
        } catch (GitLabApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Branch> queryBranchs(Long projectId) {
        try {
            return this.gitLabApiService.queryBranchs(projectId);
        } catch (GitLabApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean testConnect(String server, String loginName, String password) {
        return this.gitLabApiService.testConnect(server,loginName,password);
    }

    @Override
    public void setGitSourceClient(String server, String loginname, String password) {
        this.gitLabApiService.initClient(server,loginname,password);
    }

    public void initClient(String server, String loginname, String password) {
        this.gitLabApiService.initClient(server,loginname,password);
    }

    @Override
    public void initClient(String server,String accessToken){
        this.gitLabApiService.initClient(server, accessToken);
    }

    @Override
    public void closeGitClient() {
        this.gitLabApiService.closeClient();
    }




}
