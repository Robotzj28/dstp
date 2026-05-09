package com.ruoyi.system.domain;

import java.util.Date;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户关注关系对象 user_follows
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public class UserFollows extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 关注ID */
    private Long id;

    /** 关注者ID */
    @Excel(name = "关注者ID")
    private Long followerId;

    /** 被关注者ID */
    @Excel(name = "被关注者ID")
    private Long followingId;

    /** 关注时间 */
    @Excel(name = "关注时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date followTime;

    /** 关注状态 */
    @Excel(name = "关注状态")
    private String status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setFollowerId(Long followerId) 
    {
        this.followerId = followerId;
    }

    public Long getFollowerId() 
    {
        return followerId;
    }
    public void setFollowingId(Long followingId) 
    {
        this.followingId = followingId;
    }

    public Long getFollowingId() 
    {
        return followingId;
    }
    public void setFollowTime(Date followTime) 
    {
        this.followTime = followTime;
    }

    public Date getFollowTime() 
    {
        return followTime;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("followerId", getFollowerId())
            .append("followingId", getFollowingId())
            .append("followTime", getFollowTime())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .toString();
    }
}
