package com.ruoyi.dev.domain.community;

import java.util.Date;
import java.util.List;

/**
 * 社区文章实体
 */
public class CommunityArticle {
    private Long id;
    private Long userId;
    private String title;
    private String summary;
    private String contentHtml;
    private String coverImage;
    private String category;
    private List<String> tags;
    private String visibility; // public/private/link
    private String commentSetting; // all/followers/none
    private String status; // draft/published
    private String authorName;
    private String authorAvatar;
    private Date publishTime;
    private Date updateTime;
    private Long views;
    private Long likes;
    private Long comments;
    private Long collections;
    // 交互状态（当前登录用户）
    private Integer isLiked;       // 1 表示已点赞，0/NULL 表示未点赞
    private Integer isFavorited;   // 1 表示已收藏，0/NULL 表示未收藏

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public String getContentHtml() { return contentHtml; }
    public void setContentHtml(String contentHtml) { this.contentHtml = contentHtml; }
    public String getCoverImage() { return coverImage; }
    public void setCoverImage(String coverImage) { this.coverImage = coverImage; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
    public String getVisibility() { return visibility; }
    public void setVisibility(String visibility) { this.visibility = visibility; }
    public String getCommentSetting() { return commentSetting; }
    public void setCommentSetting(String commentSetting) { this.commentSetting = commentSetting; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
    public String getAuthorAvatar() { return authorAvatar; }
    public void setAuthorAvatar(String authorAvatar) { this.authorAvatar = authorAvatar; }
    public Date getPublishTime() { return publishTime; }
    public void setPublishTime(Date publishTime) { this.publishTime = publishTime; }
    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
    public Long getViews() { return views; }
    public void setViews(Long views) { this.views = views; }
    public Long getLikes() { return likes; }
    public void setLikes(Long likes) { this.likes = likes; }
    public Long getComments() { return comments; }
    public void setComments(Long comments) { this.comments = comments; }
    public Long getCollections() { return collections; }
    public void setCollections(Long collections) { this.collections = collections; }
    public Integer getIsLiked() { return isLiked; }
    public void setIsLiked(Integer isLiked) { this.isLiked = isLiked; }
    public Integer getIsFavorited() { return isFavorited; }
    public void setIsFavorited(Integer isFavorited) { this.isFavorited = isFavorited; }
}