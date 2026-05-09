package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.ArticleFavorite;
import com.ruoyi.dev.domain.ArticleLike;

/**
 * 文章交互功能Service接口
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public interface IArticleInteractionService 
{
    // ========================================
    // 文章浏览相关方法
    // ========================================
    
    /**
     * 浏览文章（记录浏览量并增加统计）
     * 
     * @param articleId 文章ID
     * @param userId 用户ID（可为null，表示匿名用户）
     * @param ipAddress IP地址
     * @param userAgent 用户代理
     * @param readDuration 阅读时长（秒）
     * @return 结果
     */
    public Map<String, Object> viewArticle(String articleId, Long userId, String ipAddress, String userAgent, Integer readDuration);

    // ========================================
    // 文章收藏相关方法
    // ========================================
    
    /**
     * 收藏文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 结果
     */
    public Map<String, Object> favoriteArticle(String articleId, Long userId);
    
    /**
     * 取消收藏文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 结果
     */
    public Map<String, Object> unfavoriteArticle(String articleId, Long userId);
    
    /**
     * 检查用户是否已收藏文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 是否已收藏
     */
    public boolean isArticleFavorited(String articleId, Long userId);
    
    /**
     * 查询用户收藏的文章列表
     * 
     * @param userId 用户ID
     * @return 收藏列表
     */
    public List<ArticleFavorite> getFavoritesByUserId(Long userId);

    // ========================================
    // 文章点赞相关方法
    // ========================================
    
    /**
     * 点赞文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 结果
     */
    public Map<String, Object> likeArticle(String articleId, Long userId);
    
    /**
     * 取消点赞文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 结果
     */
    public Map<String, Object> unlikeArticle(String articleId, Long userId);
    
    /**
     * 检查用户是否已点赞文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 是否已点赞
     */
    public boolean isArticleLiked(String articleId, Long userId);
    
    /**
     * 查询用户点赞的文章列表
     * 
     * @param userId 用户ID
     * @return 点赞列表
     */
    public List<ArticleLike> getLikesByUserId(Long userId);

    // ========================================
    // 文章详情相关方法
    // ========================================
    
    /**
     * 获取文章详细信息（包含当前用户的互动状态）
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 文章信息和互动状态
     */
    public Map<String, Object> getArticleWithInteraction(String articleId, Long userId);
    
    /**
     * 获取文章统计信息
     * 
     * @param articleId 文章ID
     * @return 统计信息
     */
    public Map<String, Object> getArticleStats(String articleId);
}
