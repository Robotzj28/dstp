package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 分组成员关系对象 user_group_members
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public class UserGroupMember extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 关系ID */
    private Long id;

    /** 分组ID */
    @Excel(name = "分组ID")
    private Long groupId;

    /** 成员用户ID */
    @Excel(name = "成员用户ID")
    private Long memberUserId;

    /** 添加时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "添加时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date addTime;

    /** 成员用户信息（关联查询时使用） */
    private String memberUserName;
    
    /** 成员昵称（关联查询时使用） */
    private String memberNickName;
    
    /** 成员头像（关联查询时使用） */
    private String memberAvatar;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    
    public void setGroupId(Long groupId) 
    {
        this.groupId = groupId;
    }

    public Long getGroupId() 
    {
        return groupId;
    }
    
    public void setMemberUserId(Long memberUserId) 
    {
        this.memberUserId = memberUserId;
    }

    public Long getMemberUserId() 
    {
        return memberUserId;
    }
    
    public void setAddTime(Date addTime) 
    {
        this.addTime = addTime;
    }

    public Date getAddTime() 
    {
        return addTime;
    }

    public String getMemberUserName() {
        return memberUserName;
    }

    public void setMemberUserName(String memberUserName) {
        this.memberUserName = memberUserName;
    }

    public String getMemberNickName() {
        return memberNickName;
    }

    public void setMemberNickName(String memberNickName) {
        this.memberNickName = memberNickName;
    }

    public String getMemberAvatar() {
        return memberAvatar;
    }

    public void setMemberAvatar(String memberAvatar) {
        this.memberAvatar = memberAvatar;
    }

    @Override
    public String toString() {
        return "UserGroupMember{" +
                "id=" + id +
                ", groupId=" + groupId +
                ", memberUserId=" + memberUserId +
                ", addTime=" + addTime +
                ", memberUserName='" + memberUserName + '\'' +
                ", memberNickName='" + memberNickName + '\'' +
                ", memberAvatar='" + memberAvatar + '\'' +
                '}';
    }
}
