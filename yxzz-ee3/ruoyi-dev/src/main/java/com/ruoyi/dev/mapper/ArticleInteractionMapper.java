package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ArticleFavorite;
import com.ruoyi.dev.domain.ArticleLike;
import com.ruoyi.dev.domain.ArticleView;
import org.apache.ibatis.annotations.Param;

/**
 * 文章交互功能Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public interface ArticleInteractionMapper 
{
    // ========================================
    // 文章收藏相关方法
    // ========================================
    
    /**
     * 检查用户是否已收藏文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 收藏记录数量
     */
    public int checkArticleFavoriteExists(@Param("articleId") String articleId, @Param("userId") Long userId);
    
    /**
     * 收藏文章
     * 
     * @param articleFavorite 收藏信息
     * @return 结果
     */
    public int insertArticleFavorite(ArticleFavorite articleFavorite);
    
    /**
     * 取消收藏文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteArticleFavorite(@Param("articleId") String articleId, @Param("userId") Long userId);
    
    /**
     * 查询用户收藏的文章列表
     * 
     * @param userId 用户ID
     * @return 收藏列表
     */
    public List<ArticleFavorite> selectFavoritesByUserId(@Param("userId") Long userId);
    
    /**
     * 统计文章收藏数量
     * 
     * @param articleId 文章ID
     * @return 收藏数量
     */
    public int countArticleFavorites(@Param("articleId") String articleId);

    // ========================================
    // 文章点赞相关方法
    // ========================================
    
    /**
     * 检查用户是否已点赞文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 点赞记录数量
     */
    public int checkArticleLikeExists(@Param("articleId") String articleId, @Param("userId") Long userId);
    
    /**
     * 点赞文章
     * 
     * @param articleLike 点赞信息
     * @return 结果
     */
    public int insertArticleLike(ArticleLike articleLike);
    
    /**
     * 取消点赞文章
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteArticleLike(@Param("articleId") String articleId, @Param("userId") Long userId);
    
    /**
     * 查询用户点赞的文章列表
     * 
     * @param userId 用户ID
     * @return 点赞列表
     */
    public List<ArticleLike> selectLikesByUserId(@Param("userId") Long userId);
    
    /**
     * 统计文章点赞数量
     * 
     * @param articleId 文章ID
     * @return 点赞数量
     */
    public int countArticleLikes(@Param("articleId") String articleId);

    // ========================================
    // 文章浏览相关方法
    // ========================================
    
    /**
     * 记录文章浏览
     * 
     * @param articleView 浏览记录
     * @return 结果
     */
    public int insertArticleView(ArticleView articleView);
    
    /**
     * 检查用户今日是否已浏览文章（用于判断是否为独立访问）
     * 
     * @param articleId 文章ID
     * @param userId 用户ID（可为null）
     * @param ipAddress IP地址
     * @return 今日浏览记录数量
     */
    public int checkTodayViewExists(@Param("articleId") String articleId, 
                                   @Param("userId") Long userId, 
                                   @Param("ipAddress") String ipAddress);
    
    /**
     * 统计文章浏览数量
     * 
     * @param articleId 文章ID
     * @return 浏览数量
     */
    public int countArticleViews(@Param("articleId") String articleId);
    
    /**
     * 统计文章独立浏览数量
     * 
     * @param articleId 文章ID
     * @return 独立浏览数量
     */
    public int countArticleUniqueViews(@Param("articleId") String articleId);
    
    /**
     * 查询文章浏览记录列表
     * 
     * @param articleId 文章ID
     * @return 浏览记录列表
     */
    public List<ArticleView> selectViewsByArticleId(@Param("articleId") String articleId);
}
