package com.ruoyi.dev.domain;

import java.util.Date;
import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 文章管理对象 articles
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public class Article extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 文章ID */
    private String id;

    /** 文章标题 */
    @Excel(name = "文章标题")
    @NotBlank(message = "文章标题不能为空")
    @Size(max = 200, message = "文章标题不能超过200个字符")
    private String title;

    /** 文章内容（富文本HTML） */
    @NotBlank(message = "文章内容不能为空")
    private String content;

    /** 文章摘要 */
    @Excel(name = "文章摘要")
    @Size(max = 500, message = "文章摘要不能超过500个字符")
    private String summary;

    /** 封面图片URL */
    private String cover;

    /** 文章分类(tech/design/product/career/life) */
    @Excel(name = "文章分类", readConverterExp = "tech=技术,design=设计,product=产品,career=职场,life=生活")
    @NotBlank(message = "文章分类不能为空")
    private String category;

    /** 文章状态(draft/published/reviewing/unpublished) */
    @Excel(name = "文章状态", readConverterExp = "draft=草稿,published=已发布,reviewing=审核中,unpublished=已下架")
    private String status;

    /** 可见性(public/private/link) */
    @Excel(name = "可见性", readConverterExp = "public=公开,private=私密,link=仅链接访问")
    private String visibility;

    /** 评论设置(all/followers/none) */
    @Excel(name = "评论设置", readConverterExp = "all=所有人,followers=关注者,none=关闭评论")
    private String commentSetting;

    /** 作者ID */
    @Excel(name = "作者ID")
    private String authorId;

    /** 作者姓名 */
    @Excel(name = "作者姓名")
    private String authorName;

    /** 阅读量 */
    @Excel(name = "阅读量")
    private Long views;

    /** 点赞数 */
    @Excel(name = "点赞数")
    private Long likes;

    /** 评论数 */
    @Excel(name = "评论数")
    private Long comments;

    /** 分享数 */
    @Excel(name = "分享数")
    private Long shares;

    /** 发布时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "发布时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date publishTime;

    /** 删除标志（0代表存在 1代表删除） */
    private String delFlag;

    /** 文章标签列表 */
    private List<String> tags;

    /** 是否为草稿 */
    private Boolean isDraft;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    public void setSummary(String summary) 
    {
        this.summary = summary;
    }

    public String getSummary() 
    {
        return summary;
    }

    public void setCover(String cover) 
    {
        this.cover = cover;
    }

    public String getCover() 
    {
        return cover;
    }

    public void setCategory(String category) 
    {
        this.category = category;
    }

    public String getCategory() 
    {
        return category;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setVisibility(String visibility) 
    {
        this.visibility = visibility;
    }

    public String getVisibility() 
    {
        return visibility;
    }

    public void setCommentSetting(String commentSetting) 
    {
        this.commentSetting = commentSetting;
    }

    public String getCommentSetting() 
    {
        return commentSetting;
    }

    public void setAuthorId(String authorId) 
    {
        this.authorId = authorId;
    }

    public String getAuthorId() 
    {
        return authorId;
    }

    public void setAuthorName(String authorName) 
    {
        this.authorName = authorName;
    }

    public String getAuthorName() 
    {
        return authorName;
    }

    public void setViews(Long views) 
    {
        this.views = views;
    }

    public Long getViews() 
    {
        return views;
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

    public void setPublishTime(Date publishTime) 
    {
        this.publishTime = publishTime;
    }

    public Date getPublishTime() 
    {
        return publishTime;
    }

    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    public void setTags(List<String> tags) 
    {
        this.tags = tags;
    }

    public List<String> getTags() 
    {
        return tags;
    }

    public void setIsDraft(Boolean isDraft) 
    {
        this.isDraft = isDraft;
    }

    public Boolean getIsDraft() 
    {
        return isDraft;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("title", getTitle())
            .append("content", getContent())
            .append("summary", getSummary())
            .append("cover", getCover())
            .append("category", getCategory())
            .append("status", getStatus())
            .append("visibility", getVisibility())
            .append("commentSetting", getCommentSetting())
            .append("authorId", getAuthorId())
            .append("authorName", getAuthorName())
            .append("views", getViews())
            .append("likes", getLikes())
            .append("comments", getComments())
            .append("shares", getShares())
            .append("publishTime", getPublishTime())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
