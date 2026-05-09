package com.ruoyi.dev.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 仓库信息对象 repository
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public class Repository extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private String id;

    /** 数据创建时间 */
    @Excel(name = "数据创建时间")
    private Long createTimeMillis;

    /** 数据修改时间 */
    @Excel(name = "数据修改时间")
    private Long modifyTimeMillis;

    /** 仓库名称 */
    @Excel(name = "仓库名称")
    private String name;

    /** 仓库地址 */
    @Excel(name = "仓库地址")
    private String gitUrl;

    /** 仓库类型{0: GIT, 1: SVN} */
    @Excel(name = "仓库类型", readConverterExp = "0=GIT,1=SVN")
    private Integer repoType;

    /** 拉取代码的协议{0: http, 1: ssh} */
    @Excel(name = "拉取协议", readConverterExp = "0=http,1=ssh")
    private Integer protocol;

    /** 登录用户 */
    @Excel(name = "登录用户")
    private String userName;

    /** 登录密码 */
    private String password;

    /** SSH RSA 公钥 */
    private String rsaPub;

    /** SSH RSA 私钥 */
    private String rsaPrv;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifyUser;

    /** 所属工作空间 */
    @Excel(name = "所属工作空间")
    private String workspaceId;

    /** 排序值 */
    @Excel(name = "排序值")
    private Float sortValue;

    /** 仓库超时连接 */
    @Excel(name = "超时连接")
    private Integer timeout;

    /** 创建人 */
    @Excel(name = "创建人")
    private String createUser;

    /** 分组 */
    @Excel(name = "分组")
    private String group;

    /** 项目ID */
    @Excel(name = "项目ID")
    private Long projectId;

    /** 项目名称 */
    private String projectName;


    /** Git服务器地址 */
    @Excel(name = "Git服务器地址")
    private String gitServerUrl;

    /** Git项目ID */
    @Excel(name = "Git项目ID")
    private Long gitProjectId;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setCreateTimeMillis(Long createTimeMillis) 
    {
        this.createTimeMillis = createTimeMillis;
    }

    public Long getCreateTimeMillis() 
    {
        return createTimeMillis;
    }

    public void setModifyTimeMillis(Long modifyTimeMillis) 
    {
        this.modifyTimeMillis = modifyTimeMillis;
    }

    public Long getModifyTimeMillis() 
    {
        return modifyTimeMillis;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setGitUrl(String gitUrl) 
    {
        this.gitUrl = gitUrl;
    }

    public String getGitUrl() 
    {
        return gitUrl;
    }

    public void setRepoType(Integer repoType) 
    {
        this.repoType = repoType;
    }

    public Integer getRepoType() 
    {
        return repoType;
    }

    public void setProtocol(Integer protocol) 
    {
        this.protocol = protocol;
    }

    public Integer getProtocol() 
    {
        return protocol;
    }

    public void setUserName(String userName) 
    {
        this.userName = userName;
    }

    public String getUserName() 
    {
        return userName;
    }

    public void setPassword(String password) 
    {
        this.password = password;
    }

    public String getPassword() 
    {
        return password;
    }

    public void setRsaPub(String rsaPub) 
    {
        this.rsaPub = rsaPub;
    }

    public String getRsaPub() 
    {
        return rsaPub;
    }

    public void setRsaPrv(String rsaPrv) 
    {
        this.rsaPrv = rsaPrv;
    }

    public String getRsaPrv() 
    {
        return rsaPrv;
    }

    public void setModifyUser(String modifyUser) 
    {
        this.modifyUser = modifyUser;
    }

    public String getModifyUser() 
    {
        return modifyUser;
    }

    public void setWorkspaceId(String workspaceId) 
    {
        this.workspaceId = workspaceId;
    }

    public String getWorkspaceId() 
    {
        return workspaceId;
    }

    public void setSortValue(Float sortValue) 
    {
        this.sortValue = sortValue;
    }

    public Float getSortValue() 
    {
        return sortValue;
    }

    public void setTimeout(Integer timeout) 
    {
        this.timeout = timeout;
    }

    public Integer getTimeout() 
    {
        return timeout;
    }

    public void setCreateUser(String createUser) 
    {
        this.createUser = createUser;
    }

    public String getCreateUser() 
    {
        return createUser;
    }

    public void setGroup(String group) 
    {
        this.group = group;
    }

    public String getGroup() 
    {
        return group;
    }

    public void setProjectId(Long projectId) 
    {
        this.projectId = projectId;
    }

    public Long getProjectId() 
    {
        return projectId;
    }

    public void setGitServerUrl(String gitServerUrl) 
    {
        this.gitServerUrl = gitServerUrl;
    }

    public String getGitServerUrl() 
    {
        return gitServerUrl;
    }

    public void setGitProjectId(Long gitProjectId) 
    {
        this.gitProjectId = gitProjectId;
    }

    public Long getGitProjectId() 
    {
        return gitProjectId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("createTimeMillis", getCreateTimeMillis())
            .append("modifyTimeMillis", getModifyTimeMillis())
            .append("name", getName())
            .append("gitUrl", getGitUrl())
            .append("repoType", getRepoType())
            .append("protocol", getProtocol())
            .append("userName", getUserName())
            .append("password", getPassword())
            .append("rsaPub", getRsaPub())
            .append("rsaPrv", getRsaPrv())
            .append("modifyUser", getModifyUser())
            .append("workspaceId", getWorkspaceId())
            .append("sortValue", getSortValue())
            .append("timeout", getTimeout())
            .append("createUser", getCreateUser())
            .append("group", getGroup())
            .append("projectId", getProjectId())
            .append("gitServerUrl", getGitServerUrl())
            .append("gitProjectId", getGitProjectId())
            .toString();
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
}
