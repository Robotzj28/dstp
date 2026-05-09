package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.Article;
import com.ruoyi.dev.domain.vo.ArticleStatsVO;
import com.ruoyi.dev.service.IArticleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * 文章管理Controller
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
@Tag(name = "文章管理", description = "我的文章管理API")
@RestController
@RequestMapping("/api/articles")
public class ArticleController extends BaseController
{
    @Autowired
    private IArticleService articleService;

    /**
     * 获取我的文章列表
     * 支持排序字段：publishTime(发布时间)、updateTime(更新时间)、views(阅读量)、likes(点赞数)
     * 默认按发布时间倒序排列
     */
    @Operation(summary = "获取我的文章列表", 
               description = "支持排序字段：publishTime(发布时间)、updateTime(更新时间)、views(阅读量)、likes(点赞数)，默认按发布时间倒序")
    // @PreAuthorize("@ss.hasPermi('dev:article:list')")
    @GetMapping("/my-list")
    public TableDataInfo myList(@RequestParam Map<String, Object> params)
    {
        startPage();
        List<Article> list = articleService.selectMyArticleList(params);
        return getDataTable(list);
    }

    /**
     * 获取文章详情
     */
    @Operation(summary = "获取文章详情")
    // @PreAuthorize("@ss.hasPermi('dev:article:query')")
    @GetMapping("/detail")
    public AjaxResult getInfo(@Parameter(description = "文章ID") @RequestParam String id)
    {
        if (StringUtils.isEmpty(id)) {
            return error("文章ID不能为空");
        }
        Article article = articleService.selectArticleById(id);
        if (article == null) {
            return error("文章不存在");
        }
        
        return success(article);
    }

    /**
     * 创建文章
     */
    @Operation(summary = "创建文章")
    // @PreAuthorize("@ss.hasPermi('dev:article:add')")
    @Log(title = "文章管理", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult add(@RequestBody Article article)
    {
        try {
            int result = articleService.insertArticle(article);
            if (result > 0) {
                return success("创建成功").put("id", article.getId());
            } else {
                return error("创建失败");
            }
        } catch (Exception e) {
            return error("创建失败: " + e.getMessage());
        }
    }

    /**
     * 更新文章
     */
    @Operation(summary = "更新文章")
    // @PreAuthorize("@ss.hasPermi('dev:article:edit')")
    @Log(title = "文章管理", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult edit(@RequestBody Article article)
    {
        try {
            int result = articleService.updateArticle(article);
            if (result > 0) {
                return success("更新成功");
            } else {
                return error("更新失败");
            }
        } catch (Exception e) {
            return error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 删除文章
     */
    @Operation(summary = "删除文章")
    // @PreAuthorize("@ss.hasPermi('dev:article:remove')")
    @Log(title = "文章管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete")
    public AjaxResult remove(@Parameter(description = "文章ID") @RequestParam String id)
    {
        try {
            int result = articleService.deleteArticleById(id);
            if (result > 0) {
                return success("删除成功");
            } else {
                return error("删除失败");
            }
        } catch (Exception e) {
            return error("删除失败: " + e.getMessage());
        }
    }

    /**
     * 批量删除文章
     */
    @Operation(summary = "批量删除文章")
    // @PreAuthorize("@ss.hasPermi('dev:article:remove')")
    @Log(title = "文章管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/batch-delete")
    public AjaxResult batchRemove(@Parameter(description = "文章ID列表，逗号分隔") @RequestParam String ids)
    {
        if (StringUtils.isEmpty(ids)) {
            return error("文章ID不能为空");
        }
        
        try {
            String[] articleIds = ids.split(",");
            int result = articleService.deleteArticleByIds(articleIds);
            return success("成功删除 " + result + " 篇文章");
        } catch (Exception e) {
            return error("批量删除失败: " + e.getMessage());
        }
    }

    /**
     * 发布文章
     */
    @Operation(summary = "发布文章")
    // @PreAuthorize("@ss.hasPermi('dev:article:edit')")
    @Log(title = "文章管理", businessType = BusinessType.UPDATE)
    @PutMapping("/publish")
    public AjaxResult publish(@RequestBody Map<String, String> params)
    {
        String id = params.get("id");
        if (StringUtils.isEmpty(id)) {
            return error("文章ID不能为空");
        }
        
        try {
            int result = articleService.publishArticle(id);
            if (result > 0) {
                return success("发布成功");
            } else {
                return error("发布失败");
            }
        } catch (Exception e) {
            return error("发布失败: " + e.getMessage());
        }
    }

    /**
     * 下架文章
     */
    @Operation(summary = "下架文章")
    // @PreAuthorize("@ss.hasPermi('dev:article:edit')")
    @Log(title = "文章管理", businessType = BusinessType.UPDATE)
    @PutMapping("/unpublish")
    public AjaxResult unpublish(@RequestBody Map<String, String> params)
    {
        String id = params.get("id");
        String reason = params.get("reason");
        
        if (StringUtils.isEmpty(id)) {
            return error("文章ID不能为空");
        }
        
        try {
            int result = articleService.unpublishArticle(id, reason);
            if (result > 0) {
                return success("下架成功");
            } else {
                return error("下架失败");
            }
        } catch (Exception e) {
            return error("下架失败: " + e.getMessage());
        }
    }

    /**
     * 保存草稿
     */
    @Operation(summary = "保存草稿")
    // @PreAuthorize("@ss.hasPermi('dev:article:add')")
    @Log(title = "文章管理", businessType = BusinessType.INSERT)
    @PostMapping("/draft")
    public AjaxResult saveDraft(@RequestBody Article article)
    {
        try {
            Map<String, Object> result = articleService.saveDraft(article);
            return success("草稿保存成功").put("data", result);
        } catch (Exception e) {
            return error("草稿保存失败: " + e.getMessage());
        }
    }

    /**
     * 上传封面图片
     */
    @Operation(summary = "上传封面图片")
    // @PreAuthorize("@ss.hasPermi('dev:article:edit')")
    @Log(title = "文章管理", businessType = BusinessType.UPDATE)
    @PostMapping("/upload-cover")
    public AjaxResult uploadCover(
        @Parameter(description = "图片文件") @RequestParam("file") MultipartFile file,
        @Parameter(description = "文章ID（可选）") @RequestParam(value = "articleId", required = false) String articleId)
    {
        if (file == null || file.isEmpty()) {
            return error("请选择要上传的文件");
        }
        
        // 验证文件格式
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !originalFilename.matches(".*\\.(jpg|jpeg|png|gif|webp)$")) {
            return error("只支持 jpg、jpeg、png、gif、webp 格式的图片");
        }
        
        // 验证文件大小（5GB）
        if (file.getSize() > 5 * 1024 * 1024 * 1024L) {
            return error("文件大小不能超过5GB");
        }
        
        try {
            Map<String, Object> result = articleService.uploadCover(file, articleId);
            if ((Boolean) result.get("success")) {
                return success("上传成功").put("data", result);
            } else {
                return error(result.get("message").toString());
            }
        } catch (Exception e) {
            return error("上传失败: " + e.getMessage());
        }
    }

    /**
     * 导出文章
     */
    @Operation(summary = "导出文章")
    // @PreAuthorize("@ss.hasPermi('dev:article:export')")
    @Log(title = "文章管理", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(
        @Parameter(description = "文章ID") @RequestParam String id,
        @Parameter(description = "导出格式") @RequestParam String format,
        @Parameter(description = "是否包含评论") @RequestParam(value = "includeComments", defaultValue = "false") Boolean includeComments)
    {
        if (StringUtils.isEmpty(id)) {
            return error("文章ID不能为空");
        }
        
        if (StringUtils.isEmpty(format)) {
            return error("导出格式不能为空");
        }
        
        // 验证导出格式
        if (!List.of("markdown", "html", "pdf", "word").contains(format)) {
            return error("不支持的导出格式");
        }
        
        try {
            Map<String, Object> result = articleService.exportArticle(id, format, includeComments);
            return success("导出成功").put("data", result);
        } catch (Exception e) {
            return error("导出失败: " + e.getMessage());
        }
    }

    /**
     * 获取文章统计
     * 统计已发布文章的总数、总浏览量、总点赞数等数据
     */
    @Operation(summary = "获取文章统计", 
               description = "统计已发布文章的总数、总浏览量、总点赞数、总评论数，以及各状态文章数量分布")
    // @PreAuthorize("@ss.hasPermi('dev:article:list')")
    @GetMapping("/statistics")
    public AjaxResult statistics(@Parameter(description = "时间范围(7d/30d/90d/1y/all)") @RequestParam(value = "timeRange", defaultValue = "all") String timeRange)
    {
        try {
            ArticleStatsVO stats = articleService.getArticleStatistics(timeRange);
            return success(stats);
        } catch (Exception e) {
            return error("获取统计数据失败: " + e.getMessage());
        }
    }

    /**
     * 获取文章数据分析
     */
    @Operation(summary = "获取文章数据分析")
    // @PreAuthorize("@ss.hasPermi('dev:article:list')")
    @GetMapping("/analytics")
    public AjaxResult analytics(
        @Parameter(description = "文章ID") @RequestParam String id,
        @Parameter(description = "时间范围") @RequestParam(value = "timeRange", defaultValue = "30d") String timeRange)
    {
        if (StringUtils.isEmpty(id)) {
            return error("文章ID不能为空");
        }
        
        try {
            Map<String, Object> analytics = articleService.getArticleAnalytics(id, timeRange);
            return success(analytics);
        } catch (Exception e) {
            return error("获取分析数据失败: " + e.getMessage());
        }
    }

    /**
     * 更新文章统计数据（用于前端访问统计）
     */
    @Operation(summary = "更新文章统计数据")
    @PostMapping("/update-stats")
    public AjaxResult updateStats(@RequestBody Map<String, Object> params)
    {
        String id = (String) params.get("id");
        String field = (String) params.get("field");
        Long increment = params.get("increment") != null ? 
            Long.valueOf(params.get("increment").toString()) : 1L;
        
        if (StringUtils.isEmpty(id)) {
            return error("文章ID不能为空");
        }
        
        if (StringUtils.isEmpty(field)) {
            return error("统计字段不能为空");
        }
        
        try {
            int result = articleService.updateArticleStats(id, field, increment);
            if (result > 0) {
                return success("统计更新成功");
            } else {
                return error("统计更新失败");
            }
        } catch (Exception e) {
            return error("统计更新失败: " + e.getMessage());
        }
    }
}
