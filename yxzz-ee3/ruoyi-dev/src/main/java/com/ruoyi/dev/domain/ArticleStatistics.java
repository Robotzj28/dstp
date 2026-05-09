package com.ruoyi.dev.domain;

import java.math.BigDecimal;
import java.util.Date;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import jakarta.validation.constraints.NotBlank;

/**
 * 文章统计对象 article_statistics
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public class ArticleStatistics extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 统计ID */
    private Long id;

    /** 文章ID */
    @Excel(name = "文章ID")
    @NotBlank(message = "文章ID不能为空")
    private String articleId;

    /** 统计日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "统计日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date statDate;

    /** 当日阅读量 */
    @Excel(name = "当日阅读量")
    private Long views;

    /** 当日独立访客 */
    @Excel(name = "当日独立访客")
    private Long uniqueViews;

    /** 当日点赞数 */
    @Excel(name = "当日点赞数")
    private Long likes;

    /** 当日评论数 */
    @Excel(name = "当日评论数")
    private Long comments;

    /** 当日分享数 */
    @Excel(name = "当日分享数")
    private Long shares;

    /** 平均阅读时长（秒） */
    @Excel(name = "平均阅读时长")
    private Long avgReadTime;

    /** 跳出率（%） */
    @Excel(name = "跳出率")
    private BigDecimal bounceRate;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setArticleId(String articleId) 
    {
        this.articleId = articleId;
    }

    public String getArticleId() 
    {
        return articleId;
    }

    public void setStatDate(Date statDate) 
    {
        this.statDate = statDate;
    }

    public Date getStatDate() 
    {
        return statDate;
    }

    public void setViews(Long views) 
    {
        this.views = views;
    }

    public Long getViews() 
    {
        return views;
    }

    public void setUniqueViews(Long uniqueViews) 
    {
        this.uniqueViews = uniqueViews;
    }

    public Long getUniqueViews() 
    {
        return uniqueViews;
    }

    public void setLikes(Long likes) 
    {
        this.likes = likes;
    }

    public Long getLikes() 
    {
        return likes;
    }

    public void setComments(Long comments) 
    {
        this.comments = comments;
    }

    public Long getComments() 
    {
        return comments;
    }

    public void setShares(Long shares) 
    {
        this.shares = shares;
    }

    public Long getShares() 
    {
        return shares;
    }

    public void setAvgReadTime(Long avgReadTime) 
    {
        this.avgReadTime = avgReadTime;
    }

    public Long getAvgReadTime() 
    {
        return avgReadTime;
    }

    public void setBounceRate(BigDecimal bounceRate) 
    {
        this.bounceRate = bounceRate;
    }

    public BigDecimal getBounceRate() 
    {
        return bounceRate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("articleId", getArticleId())
            .append("statDate", getStatDate())
            .append("views", getViews())
            .append("uniqueViews", getUniqueViews())
            .append("likes", getLikes())
            .append("comments", getComments())
            .append("shares", getShares())
            .append("avgReadTime", getAvgReadTime())
            .append("bounceRate", getBounceRate())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
