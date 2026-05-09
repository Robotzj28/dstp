package com.ruoyi.dev.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * Git仓库成员对象 git_repository_members
 * 
 * @author ruoyi
 * @date 2024-01-21
 */
public class GitRepositoryMember extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 仓库ID */
    @Excel(name = "仓库ID")
    private String repositoryId;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 用户ID */
    @Excel(name = "git用户ID")
    private Long gitUserId;

    /** 用户名 */
    @Excel(name = "用户名")
    private String userName;

    /** 用户名 */
    @Excel(name = "手机号")
    private String phonenumber;

    /** 邮箱地址 */
    @Excel(name = "邮箱地址")
    private String email;

    /** 权限级别：50=Owner, 40=Maintainer, 30=Developer, 20=Reporter, 10=Guest */
    @Excel(name = "权限级别", readConverterExp = "50=Owner,40=Maintainer,30=Developer,20=Reporter,10=Guest")
    private Integer accessLevel;

    /** 权限级别名称 */
    private String accessLevelName;

    /** 成员状态：active=活跃, blocked=被阻止, pending=待审批 */
    @Excel(name = "成员状态", readConverterExp = "active=活跃,blocked=被阻止,pending=待审批")
    private String status;

    /** 权限过期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "权限过期时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date expiresAt;

    /** 邀请人用户ID */
    @Excel(name = "邀请人用户ID")
    private Long invitedBy;

    /** 邀请人姓名 */
    private String invitedByName;

    /** 加入时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "加入时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date joinedAt;

    /** 最后活动时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最后活动时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date lastActivityAt;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 仓库名称 */
    private String repositoryName;

    /** 仓库地址 */
    private String repositoryUrl;

    /** Git访问密码 */
    private String gitPassword;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    
    public void setRepositoryId(String repositoryId) 
    {
        this.repositoryId = repositoryId;
    }

    public String getRepositoryId() 
    {
        return repositoryId;
    }
    
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }
    
    public void setUserName(String userName)
    {
        this.userName = userName;
    }

    public String getUserName()
    {
        return userName;
    }
    
    public void setEmail(String email) 
    {
        this.email = email;
    }

    public String getEmail() 
    {
        return email;
    }


    public void setAccessLevelName(String accessLevelName) 
    {
        this.accessLevelName = accessLevelName;
    }

    public String getAccessLevelName() 
    {
        return accessLevelName;
    }
    
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    
    public void setExpiresAt(Date expiresAt) 
    {
        this.expiresAt = expiresAt;
    }

    public Date getExpiresAt() 
    {
        return expiresAt;
    }
    
    public void setInvitedBy(Long invitedBy) 
    {
        this.invitedBy = invitedBy;
    }

    public Long getInvitedBy() 
    {
        return invitedBy;
    }

    public void setInvitedByName(String invitedByName) 
    {
        this.invitedByName = invitedByName;
    }

    public String getInvitedByName() 
    {
        return invitedByName;
    }
    
    public void setJoinedAt(Date joinedAt) 
    {
        this.joinedAt = joinedAt;
    }

    public Date getJoinedAt() 
    {
        return joinedAt;
    }
    
    public void setLastActivityAt(Date lastActivityAt) 
    {
        this.lastActivityAt = lastActivityAt;
    }

    public Date getLastActivityAt() 
    {
        return lastActivityAt;
    }

    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    public void setRepositoryName(String repositoryName) 
    {
        this.repositoryName = repositoryName;
    }

    public String getRepositoryName() 
    {
        return repositoryName;
    }

    public void setRepositoryUrl(String repositoryUrl) 
    {
        this.repositoryUrl = repositoryUrl;
    }

    public String getRepositoryUrl() 
    {
        return repositoryUrl;
    }

    public void setGitPassword(String gitPassword) 
    {
        this.gitPassword = gitPassword;
    }

    public String getGitPassword() 
    {
        return gitPassword;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("repositoryId", getRepositoryId())
            .append("userId", getUserId())
            .append("username", getUserName())
            .append("email", getEmail())
            .append("accessLevel", getAccessLevel())
            .append("accessLevelName", getAccessLevelName())
            .append("status", getStatus())
            .append("expiresAt", getExpiresAt())
            .append("invitedBy", getInvitedBy())
            .append("invitedByName", getInvitedByName())
            .append("joinedAt", getJoinedAt())
            .append("lastActivityAt", getLastActivityAt())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .toString();
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public Long getGitUserId() {
        return gitUserId;
    }

    public void setGitUserId(Long gitUserId) {
        this.gitUserId = gitUserId;
    }

    public Integer getAccessLevel() {
        return accessLevel;
    }

    public void setAccessLevel(Integer accessLevel) {
        this.accessLevel = accessLevel;
    }
}
