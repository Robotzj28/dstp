package com.ruoyi.dev.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import jakarta.validation.constraints.Size;

/**
 * 文章草稿对象 article_drafts
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public class ArticleDraft extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 草稿ID */
    private String id;

    /** 关联文章ID（正式文章的草稿） */
    @Excel(name = "关联文章ID")
    private String articleId;

    /** 文章标题 */
    @Excel(name = "文章标题")
    @Size(max = 200, message = "文章标题不能超过200个字符")
    private String title;

    /** 文章内容 */
    private String content;

    /** 文章摘要 */
    @Excel(name = "文章摘要")
    @Size(max = 500, message = "文章摘要不能超过500个字符")
    private String summary;

    /** 封面图片URL */
    private String cover;

    /** 文章分类 */
    @Excel(name = "文章分类")
    private String category;

    /** 可见性设置 */
    @Excel(name = "可见性设置")
    private String visibility;

    /** 评论设置 */
    @Excel(name = "评论设置")
    private String commentSetting;

    /** 作者ID */
    @Excel(name = "作者ID")
    private String authorId;

    /** 作者姓名 */
    @Excel(name = "作者姓名")
    private String authorName;

    /** 是否自动保存 */
    @Excel(name = "是否自动保存", readConverterExp = "0=否,1=是")
    private Boolean autoSave;

    /** 删除标志（0代表存在 1代表删除） */
    private String delFlag;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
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

    public void setAutoSave(Boolean autoSave) 
    {
        this.autoSave = autoSave;
    }

    public Boolean getAutoSave() 
    {
        return autoSave;
    }

    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("articleId", getArticleId())
            .append("title", getTitle())
            .append("content", getContent())
            .append("summary", getSummary())
            .append("cover", getCover())
            .append("category", getCategory())
            .append("visibility", getVisibility())
            .append("commentSetting", getCommentSetting())
            .append("authorId", getAuthorId())
            .append("authorName", getAuthorName())
            .append("autoSave", getAutoSave())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
