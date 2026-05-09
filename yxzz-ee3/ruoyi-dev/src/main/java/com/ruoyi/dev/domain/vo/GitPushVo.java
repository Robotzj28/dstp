package com.ruoyi.dev.domain.vo;


/**
 * @Author: keynes
 * @CreateTime: 2024-08-06  11:32
 * @Description: TODO
 **/
public class GitPushVo {

    private Long projectId;
    private String fileContent;//文件内容
    private String filePath;//文件相对路径
    private Integer action; // 0 新增 1 修改
    private String branch; //分支
    private String commitMsg;//提交说明

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getFileContent() {
        return fileContent;
    }

    public void setFileContent(String fileContent) {
        this.fileContent = fileContent;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public Integer getAction() {
        return action;
    }

    public void setAction(Integer action) {
        this.action = action;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getCommitMsg() {
        return commitMsg;
    }

    public void setCommitMsg(String commitMsg) {
        this.commitMsg = commitMsg;
    }
}
