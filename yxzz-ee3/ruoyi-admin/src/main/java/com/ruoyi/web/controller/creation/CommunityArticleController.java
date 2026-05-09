package com.ruoyi.web.controller.creation;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.dev.domain.community.CommunityArticle;
import com.ruoyi.dev.service.creation.ICommunityArticleService;
import com.ruoyi.dev.service.creation.ICommunityInteractionService;
import com.ruoyi.dev.service.creation.ICommunityCommentService;
import com.ruoyi.dev.service.creation.ICreationMetaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 社区文章与创作中心控制器
 * 路由遵循 docs/社区-首页与创作中心-文章.md 设计
 */
@RestController
@RequestMapping("/api/community")
public class CommunityArticleController extends BaseController {

    @Autowired
    private ICommunityArticleService articleService;

    @Autowired
    private ICommunityInteractionService interactionService;

    @Autowired
    private ICreationMetaService metaService;

    @Autowired
    private ICommunityCommentService commentService;

    /**
     * 文章分页列表
     */
    @RequiresPermissions("community:article:list")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/articles")
    public TableDataInfo list(@RequestParam Map<String, Object> query) {
        startPage();
        List<CommunityArticle> list = articleService.list(query);
        return getDataTable(list);
    }

    /**
     * 我的文章列表
     */
    @RequiresPermissions("community:article:list")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/articles/my-list")
    public TableDataInfo myList(@RequestParam Map<String, Object> query) {
        startPage();
        Long userId = getUserId();
        query.put("authorId", userId);
        List<CommunityArticle> list = articleService.list(query);
        return getDataTable(list);
    }

    /**
     * 我的草稿箱
     */
    @RequiresPermissions("community:article:list")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/articles/my-drafts")
    public TableDataInfo myDrafts(@RequestParam Map<String, Object> query) {
        startPage();
        Long userId = getUserId();
        query.put("authorId", userId);
        query.put("status", "draft");
        List<CommunityArticle> list = articleService.list(query);
        return getDataTable(list);
    }

    /**
     * 我的收藏列表
     */
    @RequiresPermissions("community:article:list")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/articles/my-collections")
    public TableDataInfo myCollections(@RequestParam Map<String, Object> query) {
        startPage();
        // 这里的 userId 会在 service.list 中被注入，用于判断 isLiked 等状态
        // 我们额外添加 onlyCollected=true 参数，配合 Mapper 过滤出已收藏的文章
        query.put("onlyCollected", true);
        List<CommunityArticle> list = articleService.list(query);
        return getDataTable(list);
    }

    /**
     * 文章详情
     */
    @RequiresPermissions("community:article:query")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/articles/{id}")
    public AjaxResult detail(@PathVariable("id") Long id) {
        return success(articleService.detail(id));
    }

    /**
     * 浏览文章（浏览量+1）
     */
    @RequiresPermissions("community:article:view")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @PostMapping("/articles/{id}/view")
    public AjaxResult view(@PathVariable("id") Long id) {
        int rows = articleService.incrementViews(id);
        return toAjax(rows);
    }

    /**
     * 创建文章（草稿）
     */
    @RequiresPermissions("community:article:add")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.INSERT)
    @PostMapping("/articles")
    public AjaxResult create(@RequestBody Map<String, Object> body) {
        Long id = articleService.create(body);
        return success(Map.of("id", id));
    }

    /**
     * 更新文章
     */
    @RequiresPermissions("community:article:edit")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.UPDATE)
    @PutMapping("/articles/{id}")
    public AjaxResult update(@PathVariable("id") Long id, @RequestBody Map<String, Object> body) {
        return toAjax(articleService.update(id, body));
    }

    /**
     * 发布文章
     */
    @RequiresPermissions("community:article:publish")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.UPDATE)
    @PostMapping("/articles/{id}/publish")
    public AjaxResult publish(@PathVariable("id") Long id) {
        return toAjax(articleService.publish(id));
    }

    /**
     * 删除文章
     */
    @RequiresPermissions("community:article:remove")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.DELETE)
    @DeleteMapping("/articles/{id}")
    public AjaxResult remove(@PathVariable("id") Long id) {
        return toAjax(articleService.delete(id));
    }

    /**
     * 更新可见性
     */
    @RequiresPermissions("community:article:edit")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.UPDATE)
    @PutMapping("/articles/{id}/visibility")
    public AjaxResult updateVisibility(@PathVariable("id") Long id, @RequestBody Map<String, String> body) {
        String visibility = body.get("visibility");
        return toAjax(articleService.updateVisibility(id, visibility));
    }

    /**
     * 更新评论设置
     */
    @RequiresPermissions("community:article:edit")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.UPDATE)
    @PutMapping("/articles/{id}/comment-setting")
    public AjaxResult updateCommentSetting(@PathVariable("id") Long id, @RequestBody Map<String, String> body) {
        String commentSetting = body.get("commentSetting");
        return toAjax(articleService.updateCommentSetting(id, commentSetting));
    }

    /**
     * 获取文章评论（树状结构）
     */
    @RequiresPermissions("community:comment:list")
    @Log(title = "社区评论", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/articles/{id}/comments")
    public AjaxResult listComments(@PathVariable("id") Long id) {
        return success(commentService.list(id));
    }

    /**
     * 添加评论（支持回复）
     */
    @RequiresPermissions("community:comment:add")
    @Log(title = "社区评论", businessType = com.ruoyi.common.enums.BusinessType.INSERT)
    @PostMapping("/articles/{id}/comments")
    public AjaxResult addComment(@PathVariable("id") Long id, @RequestBody Map<String, Object> body) {
        Long commentId = commentService.add(id, body);
        return success(Map.of("id", commentId));
    }

    /**
     * 删除/隐藏评论（作者或管理员）
     */
    @RequiresPermissions("community:comment:remove")
    @Log(title = "社区评论", businessType = com.ruoyi.common.enums.BusinessType.DELETE)
    @DeleteMapping("/comments/{commentId}")
    public AjaxResult deleteComment(@PathVariable("commentId") Long commentId) {
        return toAjax(commentService.delete(commentId));
    }

    /**
     * 文章统计
     */
    @RequiresPermissions("community:article:stats")
    @Log(title = "社区文章", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/articles/{id}/stats")
    public AjaxResult articleStats(@PathVariable("id") Long id) {
        return success(articleService.stats(id));
    }

    /**
     * 点赞/取消点赞
     */
    @RequiresPermissions("community:article:like")
    @Log(title = "社区互动", businessType = com.ruoyi.common.enums.BusinessType.UPDATE)
    @PostMapping("/articles/{id}/like")
    public AjaxResult like(@PathVariable("id") Long id, @RequestBody Map<String, String> body) {
        String action = body.getOrDefault("action", "like");
        return success(interactionService.like(id, action));
    }

    /**
     * 收藏/取消收藏
     */
    @PostMapping("/articles/{id}/collect")
    public AjaxResult collect(@PathVariable("id") Long id, @RequestBody Map<String, String> body) {
        String action = body.getOrDefault("action", "collect");
        return success(interactionService.collect(id, action));
    }

    /**
     * 分享生成链接或记录行为
     */
    @PostMapping("/articles/{id}/share")
    public AjaxResult share(@PathVariable("id") Long id, @RequestBody Map<String, String> body) {
        String channel = body.getOrDefault("channel", "link");
        return success(interactionService.share(id, channel));
    }

    /**
     * 关注/取消关注作者
     */
    @PostMapping("/authors/{authorId}/follow")
    public AjaxResult follow(@PathVariable("authorId") Long authorId, @RequestBody Map<String, String> body) {
        String action = body.getOrDefault("action", "follow");
        return success(interactionService.follow(authorId, action));
    }

    /**
     * 查询作者关注状态（当前登录用户是否已关注）
     */
    @RequiresPermissions("community:author:followStatus")
    @Log(title = "社区互动", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/authors/{authorId}/follow/status")
    public AjaxResult followStatus(@PathVariable("authorId") Long authorId) {
        return success(interactionService.getFollowStatus(authorId));
    }

    /**
     * 分类列表
     */
    @RequiresPermissions("community:meta:categories")
    @Log(title = "创作中心元数据", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/categories")
    public AjaxResult categories() {
        return success(metaService.categories());
    }

    /**
     * 标签列表
     */
    @RequiresPermissions("community:meta:tags")
    @Log(title = "创作中心元数据", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/tags")
    public AjaxResult tags() {
        return success(metaService.tags());
    }

    /**
     * 热门标签
     */
    @RequiresPermissions("community:meta:hotTags")
    @Log(title = "创作中心元数据", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/hot-tags")
    public AjaxResult hotTags() {
        return success(metaService.hotTags());
    }

    /**
     * 推荐作者
     */
    @RequiresPermissions("community:meta:recommendAuthors")
    @Log(title = "创作中心元数据", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/recommend-authors")
    public AjaxResult recommendAuthors() {
        return success(metaService.recommendAuthors());
    }

    /**
     * 社区统计
     */
    @Anonymous
    @Log(title = "创作中心元数据", businessType = com.ruoyi.common.enums.BusinessType.OTHER)
    @GetMapping("/stats")
    public AjaxResult communityStats() {
        return success(metaService.communityStats());
    }
}
