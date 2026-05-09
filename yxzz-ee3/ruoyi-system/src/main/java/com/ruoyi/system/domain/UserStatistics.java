package com.ruoyi.system.domain;


import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户统计对象 user_statistics
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public class UserStatistics extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 统计ID */
    private Long id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 粉丝数 */
    @Excel(name = "粉丝数")
    private Integer followersCount;

    /** 关注数 */
    @Excel(name = "关注数")
    private Integer followingCount;

    /** 文章数 */
    @Excel(name = "文章数")
    private Integer articlesCount;

    /** 获赞数 */
    @Excel(name = "获赞数")
    private Integer likesCount;

    /** 浏览量 */
    @Excel(name = "浏览量")
    private Integer viewsCount;

    /** 收藏数 */
    @Excel(name = "收藏数")
    private Integer collectionsCount;

    /** 评论数 */
    @Excel(name = "评论数")
    private Integer commentsCount;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }
    public void setFollowersCount(Integer followersCount) 
    {
        this.followersCount = followersCount;
    }

    public Integer getFollowersCount() 
    {
        return followersCount;
    }
    public void setFollowingCount(Integer followingCount) 
    {
        this.followingCount = followingCount;
    }

    public Integer getFollowingCount() 
    {
        return followingCount;
    }
    public void setArticlesCount(Integer articlesCount) 
    {
        this.articlesCount = articlesCount;
    }

    public Integer getArticlesCount() 
    {
        return articlesCount;
    }
    public void setLikesCount(Integer likesCount) 
    {
        this.likesCount = likesCount;
    }

    public Integer getLikesCount() 
    {
        return likesCount;
    }
    public void setViewsCount(Integer viewsCount) 
    {
        this.viewsCount = viewsCount;
    }

    public Integer getViewsCount() 
    {
        return viewsCount;
    }
    public void setCollectionsCount(Integer collectionsCount) 
    {
        this.collectionsCount = collectionsCount;
    }

    public Integer getCollectionsCount() 
    {
        return collectionsCount;
    }
    public void setCommentsCount(Integer commentsCount) 
    {
        this.commentsCount = commentsCount;
    }

    public Integer getCommentsCount() 
    {
        return commentsCount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("followersCount", getFollowersCount())
            .append("followingCount", getFollowingCount())
            .append("articlesCount", getArticlesCount())
            .append("likesCount", getLikesCount())
            .append("viewsCount", getViewsCount())
            .append("collectionsCount", getCollectionsCount())
            .append("commentsCount", getCommentsCount())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
