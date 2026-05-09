package com.ruoyi.system.domain;

import com.ruoyi.common.core.domain.BaseEntity;

public class CommunityStats extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long id;
    private Integer views;
    private Integer likes;
    private Integer comments;
    private Integer collections;
    private Integer dailyViews;
    private Integer dailyLikes;
    private Integer dailyComments;
    private Integer dailyCollections;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getViews() {
        return views;
    }

    public void setViews(Integer views) {
        this.views = views;
    }

    public Integer getLikes() {
        return likes;
    }

    public void setLikes(Integer likes) {
        this.likes = likes;
    }

    public Integer getComments() {
        return comments;
    }

    public void setComments(Integer comments) {
        this.comments = comments;
    }

    public Integer getCollections() {
        return collections;
    }

    public void setCollections(Integer collections) {
        this.collections = collections;
    }

    public Integer getDailyViews() {
        return dailyViews;
    }

    public void setDailyViews(Integer dailyViews) {
        this.dailyViews = dailyViews;
    }

    public Integer getDailyLikes() {
        return dailyLikes;
    }

    public void setDailyLikes(Integer dailyLikes) {
        this.dailyLikes = dailyLikes;
    }

    public Integer getDailyComments() {
        return dailyComments;
    }

    public void setDailyComments(Integer dailyComments) {
        this.dailyComments = dailyComments;
    }

    public Integer getDailyCollections() {
        return dailyCollections;
    }

    public void setDailyCollections(Integer dailyCollections) {
        this.dailyCollections = dailyCollections;
    }
}
