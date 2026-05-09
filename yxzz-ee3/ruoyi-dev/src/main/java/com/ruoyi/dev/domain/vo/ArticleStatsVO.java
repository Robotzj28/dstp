package com.ruoyi.dev.domain.vo;

import java.io.Serializable;
import java.util.List;

/**
 * 文章统计数据VO
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public class ArticleStatsVO implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 总文章数 */
    private Long articlesTotal;

    /** 总阅读量 */
    private Long totalViews;

    /** 总点赞数 */
    private Long totalLikes;

    /** 总评论数 */
    private Long totalComments;

    /** 已发布文章数 */
    private Long publishedCount;

    /** 草稿文章数 */
    private Long draftCount;

    /** 审核中文章数 */
    private Long reviewingCount;

    /** 分类统计 */
    private List<CategoryStatsVO> categoryStats;

    /** 趋势数据 */
    private List<TrendDataVO> trendData;

    public Long getArticlesTotal() {
        return articlesTotal;
    }

    public void setArticlesTotal(Long articlesTotal) {
        this.articlesTotal = articlesTotal;
    }

    public Long getTotalViews() {
        return totalViews;
    }

    public void setTotalViews(Long totalViews) {
        this.totalViews = totalViews;
    }

    public Long getTotalLikes() {
        return totalLikes;
    }

    public void setTotalLikes(Long totalLikes) {
        this.totalLikes = totalLikes;
    }

    public Long getTotalComments() {
        return totalComments;
    }

    public void setTotalComments(Long totalComments) {
        this.totalComments = totalComments;
    }

    public Long getPublishedCount() {
        return publishedCount;
    }

    public void setPublishedCount(Long publishedCount) {
        this.publishedCount = publishedCount;
    }

    public Long getDraftCount() {
        return draftCount;
    }

    public void setDraftCount(Long draftCount) {
        this.draftCount = draftCount;
    }

    public Long getReviewingCount() {
        return reviewingCount;
    }

    public void setReviewingCount(Long reviewingCount) {
        this.reviewingCount = reviewingCount;
    }

    public List<CategoryStatsVO> getCategoryStats() {
        return categoryStats;
    }

    public void setCategoryStats(List<CategoryStatsVO> categoryStats) {
        this.categoryStats = categoryStats;
    }

    public List<TrendDataVO> getTrendData() {
        return trendData;
    }

    public void setTrendData(List<TrendDataVO> trendData) {
        this.trendData = trendData;
    }

    /**
     * 分类统计VO
     */
    public static class CategoryStatsVO implements Serializable {
        private static final long serialVersionUID = 1L;

        private String category;
        private String categoryName;
        private Long count;
        private Long views;
        private Long likes;

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getCategoryName() {
            return categoryName;
        }

        public void setCategoryName(String categoryName) {
            this.categoryName = categoryName;
        }

        public Long getCount() {
            return count;
        }

        public void setCount(Long count) {
            this.count = count;
        }

        public Long getViews() {
            return views;
        }

        public void setViews(Long views) {
            this.views = views;
        }

        public Long getLikes() {
            return likes;
        }

        public void setLikes(Long likes) {
            this.likes = likes;
        }
    }

    /**
     * 趋势数据VO
     */
    public static class TrendDataVO implements Serializable {
        private static final long serialVersionUID = 1L;

        private String date;
        private Long views;
        private Long likes;
        private Long comments;

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public Long getViews() {
            return views;
        }

        public void setViews(Long views) {
            this.views = views;
        }

        public Long getLikes() {
            return likes;
        }

        public void setLikes(Long likes) {
            this.likes = likes;
        }

        public Long getComments() {
            return comments;
        }

        public void setComments(Long comments) {
            this.comments = comments;
        }
    }
}
