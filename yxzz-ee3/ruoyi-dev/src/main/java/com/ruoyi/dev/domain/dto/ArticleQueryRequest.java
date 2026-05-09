package com.ruoyi.dev.domain.dto;

import java.io.Serializable;

/**
 * 文章查询请求DTO
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public class ArticleQueryRequest implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 搜索关键词 */
    private String keyword;

    /** 状态筛选 */
    private String status;

    /** 分类筛选 */
    private String category;

    /** 排序字段 (publishTime-发布时间, updateTime-更新时间, views-阅读量, likes-点赞数) */
    private String sortBy;

    /** 排序方向 */
    private String sortOrder;

    /** 页码 */
    private Integer pageNum;

    /** 每页数量 */
    private Integer pageSize;

    /** 时间范围 */
    private String timeRange;

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSortBy() {
        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
    }

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getTimeRange() {
        return timeRange;
    }

    public void setTimeRange(String timeRange) {
        this.timeRange = timeRange;
    }
}
