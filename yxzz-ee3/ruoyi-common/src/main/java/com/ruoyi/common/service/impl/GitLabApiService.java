package com.ruoyi.common.service.impl;


import cn.hutool.core.codec.Base64;
import cn.hutool.core.io.FileTypeUtil;
import cn.hutool.core.io.FileUtil;
import com.ruoyi.common.config.GitLabApiConfig;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.vo.RyProject;
import com.ruoyi.common.vo.RyUser;
import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.core.Response;
import org.gitlab4j.api.*;
import org.gitlab4j.api.models.*;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * @Author: keynes
 * @CreateTime: 2024-03-27  14:05
 * @Description: GitLab交互实现类
 **/
public class GitLabApiService {

    private GitLabApi gitLabApi;
    private ProjectApi projectApi;

    public GitLabApiService(GitLabApiConfig config){
        //若未配置则不加载，错误使用时会报错
        if(StringUtils.isBlank(config.getServer())){
            return;
        }
        if(StringUtils.isNotBlank(config.getAccessToken())){
            this.gitLabApi = new GitLabApi(config.getServer(),config.getAccessToken());
        }else {
            try {
                this.gitLabApi = GitLabApi.oauth2Login(config.getServer(),config.getLoginname(),config.getPassword());
            } catch (GitLabApiException e) {
                throw new RuntimeException(e);
            }
        }
    }


    public void initClient(String server,String loginName, String password){
        try {
            this.gitLabApi = GitLabApi.oauth2Login(server,loginName,password);
        } catch (GitLabApiException e) {
            throw new RuntimeException(e);
        }
    }

    public void initClient(String server,String accessToken){
        this.gitLabApi = new GitLabApi(server,accessToken);
    }

    public void closeClient(){
        this.gitLabApi.close();
    }

    /**
     * 连通性测试
     * @param server
     * @param loginName
     * @param password
     * @return
     */
    public boolean testConnect(String server,String loginName, String password){
        try {
            GitLabApi.oauth2Login(server,loginName,password);
        } catch (GitLabApiException e) {

            return false;
        }
        return true;
    }


    /**
     * 创建git项目
     * @param rjProject
     * @throws GitLabApiException
     */
    public RyProject createProject(RyProject rjProject) throws GitLabApiException {
        Project project = new Project();
        project.setName(rjProject.getName());
        project.setDescription(rjProject.getDescription());
        project.setPublic(rjProject.getPublic());
        project.setPath(rjProject.getPath());
        Project pj = this.gitLabApi.getProjectApi().createProject(project);
        BeanUtils.copyBeanProp(rjProject,pj);
        return rjProject;
    }

    /**
     * 创建git项目
     * @param rjProject
     * @throws GitLabApiException
     */
    public RyProject createProjectByTemp(RyProject rjProject) throws GitLabApiException {
        Project newProject = gitLabApi.getProjectApi().createProjectFromTemplate(
                24,
                rjProject.getName(), // 新项目的名称
                24,
                "BootTemp",
                Visibility.PUBLIC // 项目可见性
        );
        BeanUtils.copyBeanProp(rjProject,newProject);
        return rjProject;
    }

    /**
     * 删除项目
     * @param projectId git上项目的ID
     * @throws GitLabApiException
     */
    public void deleteProject(String projectId) throws GitLabApiException {
        this.gitLabApi.getProjectApi().deleteProject(projectId);
    }

    /**
     * 查询有权限的项目
     * @return
     * @throws GitLabApiException
     */
    public List<RyProject> queryProjects()throws GitLabApiException{
        List<Project> list = this.gitLabApi.getProjectApi().getProjects();
        List<RyProject> ryList = new ArrayList<>();
        for(Project project : list){
            ryList.add(new RyProject(project.getName(),project.getDescription(),project.getPublic(),project.getId(),project.getCreatorId(),project.getPath()));
        }
        return ryList;
    }

    /**
     * 查询有权限的项目
     * @return
     * @throws GitLabApiException
     */
    public Boolean projectIsExist(Long projectId)throws GitLabApiException{
        Project project = this.gitLabApi.getProjectApi().getProject(projectId);
        if (project == null) {
            return false;
        }
        return true;
    }

    /**
     * 添加项目成员并授权
     * @param projectId git 项目ID
     * @param userId git 帐号ID
     * @param accessLevel GUEST(10), REPORTER(20), DEVELOPER(30)
     */
    public void addProjectMember(String projectId,Long userId,Integer accessLevel)throws GitLabApiException{
        this.gitLabApi.getProjectApi().addMember(projectId,userId,accessLevel);
    }

    /**
     * 添加项目成员并授权
     * @param projectId git 项目ID
     * @param userId git 帐号ID
     * @param accessLevel GUEST(10), REPORTER(20), DEVELOPER(30)
     */
    public void updateProjectMember(String projectId,Long userId,Integer accessLevel,Date date)throws GitLabApiException{
        this.gitLabApi.getProjectApi().addMember(projectId,userId,accessLevel,date);
    }

    public void updateProjectMember(String projectId,Long userId,Integer accessLevel)throws GitLabApiException{
        this.gitLabApi.getProjectApi().addMember(projectId,userId,accessLevel);
    }

    /**
     * 添加项目成员并授权
     * @param projectId git 项目ID
     * @param userId git 帐号ID
     * @param accessLevel GUEST(10), REPORTER(20), DEVELOPER(30)
     */
    public void addProjectMember(String projectId, Long userId, Integer accessLevel, Date date)throws GitLabApiException{
        this.gitLabApi.getProjectApi().addMember(projectId,userId,accessLevel,date);
    }

    /**
     * 删除项目成员
     * @param projectId
     * @param userId
     */
    public void removeProjectMember(String projectId,Long userId) throws GitLabApiException {
        this.gitLabApi.getProjectApi().removeMember(projectId,userId);
    }

    /**
     * 创建git帐户
     * @param ryUser 配置 邮箱，用户名，帐户名
     * @param password 密码
     * @return
     * @throws GitLabApiException
     */
    public RyUser createGitUser(RyUser ryUser, String password) throws GitLabApiException {
        User userConfig = new User()
                .withEmail(ryUser.getEmail())
                .withName(ryUser.getName())
                .withUsername(ryUser.getUsername());
        User user = this.gitLabApi.getUserApi().createUser(userConfig, password, false);
        BeanUtils.copyBeanProp(ryUser,user);
        return ryUser;
    }

    /**
     * 删除git帐号
     * @param userId 帐号ID
     * @throws GitLabApiException
     */
    public void removeGitUser(String userId) throws GitLabApiException {
        this.gitLabApi.getUserApi().deleteUser(userId);
    }

    /**
     * 查询git帐号
     * @param username 帐号
     * @throws GitLabApiException
     */
    public User getGitUserInfo(String username) throws GitLabApiException {
        return this.gitLabApi.getUserApi().getUser(username);
    }

    public User getUserByEmail(String email) throws GitLabApiException {
        return this.gitLabApi.getUserApi().getUserByEmail(email);
    }



    /**
     * 下载指定项目sha代码
     * @param projectId
     * @param sha
     * @return
     * @throws GitLabApiException
     */
    public File downloadGitCode(String projectId,String sha) throws GitLabApiException {
        RepositoryArchiveParams repositoryArchiveParams = new RepositoryArchiveParams().withSha(sha);
        return this.gitLabApi.getRepositoryApi().getRepositoryArchive(projectId,repositoryArchiveParams,new File(System.getProperty("java.io.tmpdir")));
    }

    /**
     * 上传项目代码到git
     * @param projectId
     * @param rootFile
     * @throws GitLabApiException
     */
    public void pushCodeToGit(String projectId, File rootFile) throws GitLabApiException {
        CommitPayload payload = new CommitPayload();
        payload.setActions(getCommitActionsList(rootFile));
        payload.setBranch("master");
        payload.setCommitMessage("init code");
        gitLabApi.getCommitsApi().createCommit(projectId, payload);
    }

    private List<CommitAction> getCommitActionsList(File rootFile) {
        System.out.println(rootFile.getName());
        List<CommitAction> list = new ArrayList<>();
        List<File> files = FileUtil.loopFiles(rootFile);
        for (File file : files
             ) {
            if (file.length() > 0) { // 提交的内容不能是空文件
                CommitAction commitAction = new CommitAction();
                String path = file.getAbsolutePath();
                String filePath = path.substring(path.indexOf(rootFile.getName())).replaceAll("\\\\", "/");
                filePath = filePath.replaceFirst(rootFile.getName() + "/", "");
                String type = FileTypeUtil.getType(file);
                commitAction.setAction(CommitAction.Action.CREATE);
                commitAction.setFilePath(filePath);
                if ("txt".equalsIgnoreCase(type)) {
                    String content = FileUtil.readString(file, "UTF-8");
                    commitAction.setContent(content);
                    commitAction.setEncoding(Constants.Encoding.TEXT);
                } else {
                    commitAction.setContent(Base64.encode(file));
                    commitAction.setEncoding(Constants.Encoding.BASE64);
                }
                list.add(commitAction);
            }
        }
        return list;
    }
    
    /**
     * 获取相对路径
     * @param rootFile 根目录
     * @param file 目标文件
     * @return 相对路径
     */
    private String getRelativePath(File rootFile, File file) {
        String rootPath = rootFile.getAbsolutePath();
        String filePath = file.getAbsolutePath();
        
        // 确保文件路径以根路径开头
        if (!filePath.startsWith(rootPath)) {
            throw new IllegalArgumentException("文件不在根目录下: " + filePath);
        }
        
        // 计算相对路径
        String relativePath = filePath.substring(rootPath.length());
        
        // 标准化路径分隔符
        relativePath = relativePath.replaceAll("\\\\", "/");
        
        // 移除开头的路径分隔符
        if (relativePath.startsWith("/")) {
            relativePath = relativePath.substring(1);
        }
        
        return relativePath;
    }
    
    /**
     * 判断是否为文本文件
     * @param file 文件
     * @return 是否为文本文件
     */
    private boolean isTextFile(File file) {
        String fileName = file.getName().toLowerCase();
        String[] textExtensions = {".txt", ".java", ".xml", ".properties", ".yml", ".yaml", 
                                 ".json", ".js", ".css", ".html", ".md", ".sql", ".sh", ".bat"};
        
        for (String ext : textExtensions) {
            if (fileName.endsWith(ext)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * 测试方法：打印目录结构
     * @param rootFile 根目录
     */
    public void printDirectoryStructure(File rootFile) {
        System.out.println("=== 目录结构分析 ===");
        System.out.println("根目录: " + rootFile.getAbsolutePath());
        System.out.println("根目录是否存在: " + rootFile.exists());
        System.out.println("根目录是否为目录: " + rootFile.isDirectory());
        
        if (rootFile.exists() && rootFile.isDirectory()) {
            printDirectoryRecursively(rootFile, rootFile, 0);
        }
        
        System.out.println("=== 文件收集测试 ===");
        List<CommitAction> actions = getCommitActionsList(rootFile);
        System.out.println("收集到的文件数量: " + actions.size());
        
        // 打印前10个文件的路径
        System.out.println("前10个文件路径:");
        for (int i = 0; i < Math.min(10, actions.size()); i++) {
            System.out.println("  " + (i + 1) + ". " + actions.get(i).getFilePath());
        }
    }
    
    /**
     * 递归打印目录结构
     * @param rootFile 根目录
     * @param currentFile 当前文件/目录
     * @param depth 深度
     */
    private void printDirectoryRecursively(File rootFile, File currentFile, int depth) {
        String indent = "  ".repeat(depth);
        
        if (currentFile.isDirectory()) {
            System.out.println(indent + "[目录] " + currentFile.getName());
            File[] children = currentFile.listFiles();
            if (children != null) {
                for (File child : children) {
                    printDirectoryRecursively(rootFile, child, depth + 1);
                }
            }
        } else {
            System.out.println(indent + "[文件] " + currentFile.getName() + " (" + currentFile.length() + " bytes)");
        }
    }

    /**
     * 提交单个文件
     * @param projectId
     * @param fileContent
     * @param filePath
     * @param action
     * @param branch
     * @param commitMsg
     * @throws GitLabApiException
     */
    public void pushCodeToGit(Long projectId, String fileContent, String filePath, CommitAction.Action action, String branch, String commitMsg)throws GitLabApiException {
        List<CommitAction> list = new ArrayList<>();
        CommitAction commitAction = new CommitAction();
        commitAction.setAction(action);
        commitAction.setFilePath(filePath);
        commitAction.setContent(fileContent);
        commitAction.setEncoding(Constants.Encoding.TEXT);
        list.add(commitAction);

        CommitPayload payload = new CommitPayload();
        payload.setActions(list);
        payload.setBranch(branch);
        payload.setCommitMessage(commitMsg);
        this.gitLabApi.getCommitsApi().createCommit(projectId, payload);
    }

    /**
     * 提交多个文件
     * @param projectId
     * @param branch
     * @param commitMsg
     * @throws GitLabApiException
     */
    public void pushCodeToGit(Long projectId,String branch,List<CommitAction> list, String commitMsg)throws GitLabApiException {
        CommitPayload payload = new CommitPayload();
        payload.setActions(list);
        payload.setBranch(branch);
        payload.setCommitMessage(commitMsg);
        this.gitLabApi.getCommitsApi().createCommit(projectId, payload);
    }

    /**
     * 获取项目分支提交记录
     * @param projectId
     * @param branch
     * @return
     * @throws GitLabApiException
     */
    public List<Commit> queryBranchCommits(Long projectId,String branch)throws GitLabApiException{
        return this.gitLabApi.getCommitsApi().getCommits(projectId,branch,null);
    }

    /**
     * 查询项目分支信息
     * @param projectId
     * @return
     * @throws GitLabApiException
     */
    public List<Branch> queryBranchs(Long projectId)throws GitLabApiException{
        return this.gitLabApi.getRepositoryApi().getBranches(projectId);
    }

    public boolean branchExists(Long gitProjectId, String branchName) {
        try {
            // 获取仓库的分支列表
            List<Branch> branches = getRepositoryApi().getBranches(gitProjectId);
            // 遍历分支列表，检查是否有匹配的分支名
            return branches.stream().anyMatch(branch -> branch.getName().equals(branchName));
        } catch (GitLabApiException e) {
            return false; // 如果查询失败，默认返回 false
        }
    }


    public void createBranch(Long gitProjectId, String branchName, String baseBranchName) throws GitLabApiException {
        try {
            // 从 baseBranchName（如 "main"）分支创建新分支
            getRepositoryApi().createBranch(gitProjectId, branchName, baseBranchName);
        } catch (GitLabApiException e) {
            throw new GitLabApiException("创建分支失败", e.getHttpStatus()); // 抛出异常，让调用方可以捕获
        }
    }

    public void createFile(Long gitProjectId, RepositoryFile repositoryFile, String branchName, String commitMessage) throws GitLabApiException {
        try {
            // 使用 RepositoryFileApi 创建文件
            getRepositoryFileApi().createFile(
                    gitProjectId,            // 项目 ID
                    repositoryFile,          // 文件实例
                    branchName,              // 使用的分支
                    commitMessage            // 提交信息
            );
        } catch (GitLabApiException e) {
            throw new GitLabApiException("文件上传失败", e.getHttpStatus()); // 抛出异常，让调用方可以捕获
        }
    }
    // 获取 RepositoryApi 实例
    private RepositoryApi getRepositoryApi() {
        return this.gitLabApi.getRepositoryApi(); // 假设 gitLabApi 是已经注入的 GitLab API 客户端
    }

    // 获取 RepositoryFileApi 实例
    private RepositoryFileApi getRepositoryFileApi() {
        return gitLabApi.getRepositoryFileApi(); // 假设 gitLabApi 是已经注入的 GitLab API 客户端
    }

    public Member getMember(Long projectId, Long userId) {
        try {
            return getProjectApi().getMember(projectId,userId,false); // 假设 gitLabApi 是已经注入的 GitLab API 客户端
        } catch (GitLabApiException e) {
            e.printStackTrace();
        }
        return null;
    }

    public ProjectApi getProjectApi() {
        if (this.projectApi == null) {
            synchronized(this) {
                if (this.projectApi == null) {
                    this.projectApi = new ProjectApi(gitLabApi);
                }
            }
        }

        return this.projectApi;
    }

}
