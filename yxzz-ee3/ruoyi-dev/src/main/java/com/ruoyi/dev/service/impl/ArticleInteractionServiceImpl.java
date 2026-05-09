package com.ruoyi.dev.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ruoyi.dev.domain.Article;
import com.ruoyi.dev.domain.ArticleFavorite;
import com.ruoyi.dev.domain.ArticleLike;
import com.ruoyi.dev.domain.ArticleView;
import com.ruoyi.dev.mapper.ArticleInteractionMapper;
import com.ruoyi.dev.mapper.ArticleMapper;
import com.ruoyi.dev.service.IArticleInteractionService;

/**
 * 文章交互功能Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
@Service
public class ArticleInteractionServiceImpl implements IArticleInteractionService 
{
    @Autowired
    private ArticleInteractionMapper articleInteractionMapper;

    @Autowired
    private ArticleMapper articleMapper;

    // ========================================
    // 文章浏览相关方法
    // ========================================
    
    /**
     * 浏览文章（记录浏览量并增加统计）
     */
    @Override
    @Transactional
    public Map<String, Object> viewArticle(String articleId, Long userId, String ipAddress, String userAgent, Integer readDuration)
    {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 检查文章是否存在且已发布
            Article article = articleMapper.selectArticleById(articleId);
            if (article == null) {
                result.put("success", false);
                result.put("message", "文章不存在");
                return result;
            }
            
            if (!"published".equals(article.getStatus())) {
                result.put("success", false);
                result.put("message", "文章未发布");
                return result;
            }
            
            // 2. 检查今日是否已浏览（判断是否为独立访问）
            int todayViews = articleInteractionMapper.checkTodayViewExists(articleId, userId, ipAddress);
            boolean isUnique = todayViews == 0;
            
            // 3. 记录浏览记录
            ArticleView articleView = new ArticleView();
            articleView.setArticleId(articleId);
            articleView.setUserId(userId);
            articleView.setIpAddress(ipAddress);
            articleView.setUserAgent(userAgent);
            articleView.setViewTime(new Date());
            articleView.setReadDuration(readDuration != null ? readDuration : 0);
            articleView.setIsUnique(isUnique ? 1 : 0);
            articleView.setCreateTime(new Date());
            
            int insertResult = articleInteractionMapper.insertArticleView(articleView);
            
            // 4. 更新文章浏览量（每次浏览都增加，不论是否独立访问）
            if (insertResult > 0) {
                articleMapper.incrementArticleViews(articleId);
            }
            
            result.put("success", true);
            result.put("message", "浏览记录成功");
            result.put("isUnique", isUnique);
            result.put("currentViews", article.getViews() + 1);
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "浏览记录失败：" + e.getMessage());
        }
        
        return result;
    }

    // ========================================
    // 文章收藏相关方法
    // ========================================
    
    /**
     * 收藏文章
     */
    @Override
    @Transactional
    public Map<String, Object> favoriteArticle(String articleId, Long userId)
    {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 检查文章是否存在
            Article article = articleMapper.selectArticleById(articleId);
            if (article == null) {
                result.put("success", false);
                result.put("message", "文章不存在");
                return result;
            }
            
            // 2. 检查是否已收藏
            int exists = articleInteractionMapper.checkArticleFavoriteExists(articleId, userId);
            if (exists > 0) {
                result.put("success", false);
                result.put("message", "已收藏该文章");
                return result;
            }
            
            // 3. 添加收藏记录
            ArticleFavorite favorite = new ArticleFavorite();
            favorite.setArticleId(articleId);
            favorite.setUserId(userId);
            favorite.setFavoriteTime(new Date());
            favorite.setCreateBy(String.valueOf(userId));
            favorite.setCreateTime(new Date());
            favorite.setUpdateBy(String.valueOf(userId));
            favorite.setUpdateTime(new Date());
            favorite.setDelFlag("0");
            
            int insertResult = articleInteractionMapper.insertArticleFavorite(favorite);
            
            if (insertResult > 0) {
                result.put("success", true);
                result.put("message", "收藏成功");
            } else {
                result.put("success", false);
                result.put("message", "收藏失败");
            }
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "收藏失败：" + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 取消收藏文章
     */
    @Override
    @Transactional
    public Map<String, Object> unfavoriteArticle(String articleId, Long userId)
    {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 检查是否已收藏
            int exists = articleInteractionMapper.checkArticleFavoriteExists(articleId, userId);
            if (exists == 0) {
                result.put("success", false);
                result.put("message", "未收藏该文章");
                return result;
            }
            
            // 2. 取消收藏（软删除）
            int deleteResult = articleInteractionMapper.deleteArticleFavorite(articleId, userId);
            
            if (deleteResult > 0) {
                result.put("success", true);
                result.put("message", "取消收藏成功");
            } else {
                result.put("success", false);
                result.put("message", "取消收藏失败");
            }
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "取消收藏失败：" + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 检查用户是否已收藏文章
     */
    @Override
    public boolean isArticleFavorited(String articleId, Long userId)
    {
        if (userId == null) {
            return false;
        }
        return articleInteractionMapper.checkArticleFavoriteExists(articleId, userId) > 0;
    }
    
    /**
     * 查询用户收藏的文章列表
     */
    @Override
    public List<ArticleFavorite> getFavoritesByUserId(Long userId)
    {
        return articleInteractionMapper.selectFavoritesByUserId(userId);
    }

    // ========================================
    // 文章点赞相关方法
    // ========================================
    
    /**
     * 点赞文章
     */
    @Override
    @Transactional
    public Map<String, Object> likeArticle(String articleId, Long userId)
    {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 检查文章是否存在
            Article article = articleMapper.selectArticleById(articleId);
            if (article == null) {
                result.put("success", false);
                result.put("message", "文章不存在");
                return result;
            }
            
            // 2. 检查是否已点赞
            int exists = articleInteractionMapper.checkArticleLikeExists(articleId, userId);
            if (exists > 0) {
                result.put("success", false);
                result.put("message", "已点赞该文章");
                return result;
            }
            
            // 3. 添加点赞记录
            ArticleLike like = new ArticleLike();
            like.setArticleId(articleId);
            like.setUserId(userId);
            like.setLikeTime(new Date());
            like.setCreateBy(String.valueOf(userId));
            like.setCreateTime(new Date());
            like.setUpdateBy(String.valueOf(userId));
            like.setUpdateTime(new Date());
            like.setDelFlag("0");
            
            int insertResult = articleInteractionMapper.insertArticleLike(like);
            
            // 4. 更新文章点赞数
            if (insertResult > 0) {
                articleMapper.updateArticleLikes(articleId, 1);
                result.put("success", true);
                result.put("message", "点赞成功");
                result.put("currentLikes", article.getLikes() + 1);
            } else {
                result.put("success", false);
                result.put("message", "点赞失败");
            }
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "点赞失败：" + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 取消点赞文章
     */
    @Override
    @Transactional
    public Map<String, Object> unlikeArticle(String articleId, Long userId)
    {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. 检查是否已点赞
            int exists = articleInteractionMapper.checkArticleLikeExists(articleId, userId);
            if (exists == 0) {
                result.put("success", false);
                result.put("message", "未点赞该文章");
                return result;
            }
            
            // 2. 取消点赞（软删除）
            int deleteResult = articleInteractionMapper.deleteArticleLike(articleId, userId);
            
            // 3. 更新文章点赞数
            if (deleteResult > 0) {
                Article article = articleMapper.selectArticleById(articleId);
                articleMapper.updateArticleLikes(articleId, -1);
                result.put("success", true);
                result.put("message", "取消点赞成功");
                result.put("currentLikes", Math.max(0, article.getLikes() - 1));
            } else {
                result.put("success", false);
                result.put("message", "取消点赞失败");
            }
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "取消点赞失败：" + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 检查用户是否已点赞文章
     */
    @Override
    public boolean isArticleLiked(String articleId, Long userId)
    {
        if (userId == null) {
            return false;
        }
        return articleInteractionMapper.checkArticleLikeExists(articleId, userId) > 0;
    }
    
    /**
     * 查询用户点赞的文章列表
     */
    @Override
    public List<ArticleLike> getLikesByUserId(Long userId)
    {
        return articleInteractionMapper.selectLikesByUserId(userId);
    }

    // ========================================
    // 文章详情相关方法
    // ========================================
    
    /**
     * 获取文章详细信息（包含当前用户的互动状态）
     */
    @Override
    public Map<String, Object> getArticleWithInteraction(String articleId, Long userId)
    {
        return articleMapper.selectArticleWithInteraction(articleId, userId);
    }
    
    /**
     * 获取文章统计信息
     */
    @Override
    public Map<String, Object> getArticleStats(String articleId)
    {
        Map<String, Object> stats = new HashMap<>();
        
        // 获取基本统计信息
        int totalViews = articleInteractionMapper.countArticleViews(articleId);
        int uniqueViews = articleInteractionMapper.countArticleUniqueViews(articleId);
        int totalLikes = articleInteractionMapper.countArticleLikes(articleId);
        int totalFavorites = articleInteractionMapper.countArticleFavorites(articleId);
        
        stats.put("totalViews", totalViews);
        stats.put("uniqueViews", uniqueViews);
        stats.put("totalLikes", totalLikes);
        stats.put("totalFavorites", totalFavorites);
        
        return stats;
    }
}
