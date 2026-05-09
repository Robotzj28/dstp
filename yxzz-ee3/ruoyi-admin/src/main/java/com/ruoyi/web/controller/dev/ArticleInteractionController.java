package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.ip.IpUtils;
import com.ruoyi.dev.domain.ArticleFavorite;
import com.ruoyi.dev.domain.ArticleLike;
import com.ruoyi.dev.service.IArticleInteractionService;

/**
 * 文章交互功能Controller
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
@RestController
@RequestMapping("/api/article")
public class ArticleInteractionController extends BaseController
{
    @Autowired
    private IArticleInteractionService articleInteractionService;

    // ========================================
    // 文章浏览相关接口
    // ========================================
    
    /**
     * 浏览文章
     */
    @PostMapping("/view")
    public AjaxResult viewArticle(@RequestParam String articleId, 
                                 @RequestParam(required = false) Integer readDuration,
                                 HttpServletRequest request)
    {
        try {
            Long userId = null;
            try {
                userId = SecurityUtils.getUserId();
            } catch (Exception e) {
                // 匿名用户，userId为null
            }
            
            String ipAddress = IpUtils.getIpAddr(request);
            String userAgent = request.getHeader("User-Agent");
            
            Map<String, Object> result = articleInteractionService.viewArticle(articleId, userId, ipAddress, userAgent, readDuration);
            
            if ((Boolean) result.get("success")) {
                return AjaxResult.success((String) result.get("message")).put("data", result);
            } else {
                return AjaxResult.error((String) result.get("message"));
            }
        } catch (Exception e) {
            logger.error("浏览文章失败", e);
            return AjaxResult.error("浏览文章失败：" + e.getMessage());
        }
    }
    
    /**
     * 获取文章详情（包含用户互动状态）
     */
    @GetMapping("/detail")
    public AjaxResult getArticleDetail(@RequestParam String articleId)
    {
        try {
            Long userId = null;
            try {
                userId = SecurityUtils.getUserId();
            } catch (Exception e) {
                // 匿名用户，userId为null
            }
            
            Map<String, Object> articleInfo = articleInteractionService.getArticleWithInteraction(articleId, userId);
            if (articleInfo != null) {
                return AjaxResult.success(articleInfo);
            } else {
                return AjaxResult.error("文章不存在");
            }
        } catch (Exception e) {
            logger.error("获取文章详情失败", e);
            return AjaxResult.error("获取文章详情失败：" + e.getMessage());
        }
    }
    
    /**
     * 获取文章统计信息
     */
    @GetMapping("/stats")
    public AjaxResult getArticleStats(@RequestParam String articleId)
    {
        try {
            Map<String, Object> stats = articleInteractionService.getArticleStats(articleId);
            return AjaxResult.success(stats);
        } catch (Exception e) {
            logger.error("获取文章统计信息失败", e);
            return AjaxResult.error("获取文章统计信息失败：" + e.getMessage());
        }
    }

    // ========================================
    // 文章收藏相关接口
    // ========================================
    
    /**
     * 收藏文章
     */
    @Log(title = "文章收藏", businessType = BusinessType.INSERT)
    // @PreAuthorize("@ss.hasPermi('dev:article:favorite')")
    @PostMapping("/favorite")
    public AjaxResult favoriteArticle(@RequestParam String articleId)
    {
        try {
            Long userId = SecurityUtils.getUserId();
            Map<String, Object> result = articleInteractionService.favoriteArticle(articleId, userId);
            
            if ((Boolean) result.get("success")) {
                return AjaxResult.success(result.get("message"));
            } else {
                return AjaxResult.error((String) result.get("message"));
            }
        } catch (Exception e) {
            logger.error("收藏文章失败", e);
            return AjaxResult.error("收藏文章失败：" + e.getMessage());
        }
    }
    
    /**
     * 取消收藏文章
     */
    @Log(title = "取消收藏文章", businessType = BusinessType.DELETE)
    // @PreAuthorize("@ss.hasPermi('dev:article:favorite')")
    @PostMapping("/unfavorite")
    public AjaxResult unfavoriteArticle(@RequestParam String articleId)
    {
        try {
            Long userId = SecurityUtils.getUserId();
            Map<String, Object> result = articleInteractionService.unfavoriteArticle(articleId, userId);
            
            if ((Boolean) result.get("success")) {
                return AjaxResult.success(result.get("message"));
            } else {
                return AjaxResult.error((String) result.get("message"));
            }
        } catch (Exception e) {
            logger.error("取消收藏文章失败", e);
            return AjaxResult.error("取消收藏文章失败：" + e.getMessage());
        }
    }
    
    /**
     * 查询我的收藏文章列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:article:favorite')")
    @GetMapping("/favorites")
    public TableDataInfo getFavoritesList()
    {
        try {
            Long userId = SecurityUtils.getUserId();
            startPage();
            List<ArticleFavorite> list = articleInteractionService.getFavoritesByUserId(userId);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询收藏文章列表失败", e);
            return getDataTable(null);
        }
    }
    
    /**
     * 检查文章收藏状态
     */
    @GetMapping("/favorite/status")
    public AjaxResult checkFavoriteStatus(@RequestParam String articleId)
    {
        try {
            Long userId = null;
            try {
                userId = SecurityUtils.getUserId();
            } catch (Exception e) {
                // 匿名用户，返回未收藏状态
                return AjaxResult.success("查询成功", false);
            }
            
            boolean isFavorited = articleInteractionService.isArticleFavorited(articleId, userId);
            return AjaxResult.success("查询成功", isFavorited);
        } catch (Exception e) {
            logger.error("检查文章收藏状态失败", e);
            return AjaxResult.error("检查文章收藏状态失败：" + e.getMessage());
        }
    }

    // ========================================
    // 文章点赞相关接口
    // ========================================
    
    /**
     * 点赞文章
     */
    @Log(title = "文章点赞", businessType = BusinessType.INSERT)
    // @PreAuthorize("@ss.hasPermi('dev:article:like')")
    @PostMapping("/like")
    public AjaxResult likeArticle(@RequestParam String articleId)
    {
        try {
            Long userId = SecurityUtils.getUserId();
            Map<String, Object> result = articleInteractionService.likeArticle(articleId, userId);
            
            if ((Boolean) result.get("success")) {
                return AjaxResult.success((String) result.get("message")).put("data", result);
            } else {
                return AjaxResult.error((String) result.get("message"));
            }
        } catch (Exception e) {
            logger.error("点赞文章失败", e);
            return AjaxResult.error("点赞文章失败：" + e.getMessage());
        }
    }
    
    /**
     * 取消点赞文章
     */
    @Log(title = "取消点赞文章", businessType = BusinessType.DELETE)
    // @PreAuthorize("@ss.hasPermi('dev:article:like')")
    @PostMapping("/unlike")
    public AjaxResult unlikeArticle(@RequestParam String articleId)
    {
        try {
            Long userId = SecurityUtils.getUserId();
            Map<String, Object> result = articleInteractionService.unlikeArticle(articleId, userId);
            
            if ((Boolean) result.get("success")) {
                return AjaxResult.success((String) result.get("message")).put("data", result);
            } else {
                return AjaxResult.error((String) result.get("message"));
            }
        } catch (Exception e) {
            logger.error("取消点赞文章失败", e);
            return AjaxResult.error("取消点赞文章失败：" + e.getMessage());
        }
    }
    
    /**
     * 查询我的点赞文章列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:article:like')")
    @GetMapping("/likes")
    public TableDataInfo getLikesList()
    {
        try {
            Long userId = SecurityUtils.getUserId();
            startPage();
            List<ArticleLike> list = articleInteractionService.getLikesByUserId(userId);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询点赞文章列表失败", e);
            return getDataTable(null);
        }
    }
    
    /**
     * 检查文章点赞状态
     */
    @GetMapping("/like/status")
    public AjaxResult checkLikeStatus(@RequestParam String articleId)
    {
        try {
            Long userId = null;
            try {
                userId = SecurityUtils.getUserId();
            } catch (Exception e) {
                // 匿名用户，返回未点赞状态
                return AjaxResult.success("查询成功", false);
            }
            
            boolean isLiked = articleInteractionService.isArticleLiked(articleId, userId);
            return AjaxResult.success("查询成功", isLiked);
        } catch (Exception e) {
            logger.error("检查文章点赞状态失败", e);
            return AjaxResult.error("检查文章点赞状态失败：" + e.getMessage());
        }
    }
}
