package com.ruoyi.dev.domain;

import java.util.Date;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 文章浏览记录对象 article_views
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public class ArticleView extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 浏览ID */
    private Long id;

    /** 文章ID */
    @Excel(name = "文章ID")
    private String articleId;

    /** 用户ID（匿名用户为NULL） */
    @Excel(name = "用户ID")
    private Long userId;

    /** IP地址 */
    @Excel(name = "IP地址")
    private String ipAddress;

    /** 用户代理 */
    private String userAgent;

    /** 浏览时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "浏览时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date viewTime;

    /** 阅读时长(秒) */
    @Excel(name = "阅读时长")
    private Integer readDuration;

    /** 是否为独立访问（1-是 0-否） */
    @Excel(name = "是否为独立访问", readConverterExp = "1=是,0=否")
    private Integer isUnique;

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

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setIpAddress(String ipAddress) 
    {
        this.ipAddress = ipAddress;
    }

    public String getIpAddress() 
    {
        return ipAddress;
    }

    public void setUserAgent(String userAgent) 
    {
        this.userAgent = userAgent;
    }

    public String getUserAgent() 
    {
        return userAgent;
    }

    public void setViewTime(Date viewTime) 
    {
        this.viewTime = viewTime;
    }

    public Date getViewTime() 
    {
        return viewTime;
    }

    public void setReadDuration(Integer readDuration) 
    {
        this.readDuration = readDuration;
    }

    public Integer getReadDuration() 
    {
        return readDuration;
    }

    public void setIsUnique(Integer isUnique) 
    {
        this.isUnique = isUnique;
    }

    public Integer getIsUnique() 
    {
        return isUnique;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("articleId", getArticleId())
            .append("userId", getUserId())
            .append("ipAddress", getIpAddress())
            .append("userAgent", getUserAgent())
            .append("viewTime", getViewTime())
            .append("readDuration", getReadDuration())
            .append("isUnique", getIsUnique())
            .append("createTime", getCreateTime())
            .toString();
    }
}
