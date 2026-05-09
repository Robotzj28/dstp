package com.ruoyi.dev.service;


import com.ruoyi.common.vo.RyProject;
import com.ruoyi.common.vo.RyUser;
import com.ruoyi.dev.domain.vo.GitPushVo;
import com.ruoyi.dev.domain.vo.GitUserVo;
import org.gitlab4j.api.models.*;

import java.io.File;
import java.util.List;

public interface IGitLabService {

    List<RyProject> queryGitProjectList();

    RyProject addGitProject(RyProject project);

    RyProject addGitProjectByTemp(RyProject project);

    void deleteGitProject(String projectId);

    Boolean projectIsExist(Long projectId);

    void addGitProjectMember(GitUserVo userVo);

    public void updateGitProjectMember(GitUserVo userVo);

    public Member getMember(Long projectId, Long userId);

    void deleteGitProjectMember(GitUserVo userVo);

    RyUser addGitUser(GitUserVo userVo);

    void deleteGitUser(String userId);

    User getGitUserInfo(String username);

    User getUserByEmail(String email);

    void pushCodeToGit(String projectId,String codeRootFilePath);

    void pushFileToGit(GitPushVo pushVo);

    void pushCodeToGit(Long projectId,String branch,List<CommitAction> list, String commitMsg);

    List<Commit> queryBranchCommits(Long projectId, String branch);

    List<Branch> queryBranchs(Long projectId);

    boolean testConnect(String server,String loginName, String password);

    void setGitSourceClient(String server,String loginname,String password);

    public void initClient(String server,String accessToken);

    public void initClient(String server,String userName, String password);

    void closeGitClient();



}
