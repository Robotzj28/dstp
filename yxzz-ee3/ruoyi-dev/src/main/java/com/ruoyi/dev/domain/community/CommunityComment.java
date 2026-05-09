package com.ruoyi.dev.domain.community;

import java.util.Date;

/**
 * 社区评论实体
 */
public class CommunityComment {
    private Long id;
    private Long articleId;
    private Long userId;
    private String content;
    /** 父评论ID（为空表示顶级评论） */
    private Long parentId;
    /** 根评论ID（层级第一条，用于聚合） */
    private Long rootId;
    /** 评论状态：active/hidden */
    private String status;
    private Date createTime;
    private Date updateTime;
    /** 展示用作者信息（联表填充） */
    private String authorName;
    private String authorAvatar;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getArticleId() { return articleId; }
    public void setArticleId(Long articleId) { this.articleId = articleId; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Long getParentId() { return parentId; }
    public void setParentId(Long parentId) { this.parentId = parentId; }
    public Long getRootId() { return rootId; }
    public void setRootId(Long rootId) { this.rootId = rootId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
    public String getAuthorAvatar() { return authorAvatar; }
    public void setAuthorAvatar(String authorAvatar) { this.authorAvatar = authorAvatar; }
}