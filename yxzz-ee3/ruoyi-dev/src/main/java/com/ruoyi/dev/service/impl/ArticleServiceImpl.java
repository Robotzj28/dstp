package com.ruoyi.dev.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.dev.mapper.ArticleMapper;
import com.ruoyi.dev.mapper.ArticleTagMapper;
import com.ruoyi.dev.domain.Article;
import com.ruoyi.dev.domain.ArticleTag;
import com.ruoyi.dev.domain.vo.ArticleStatsVO;
import com.ruoyi.dev.service.IArticleService;
import static com.ruoyi.dev.utils.BaseServiceUtils.*;

/**
 * 文章管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
@Service
public class ArticleServiceImpl implements IArticleService 
{
    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private ArticleTagMapper articleTagMapper;

    /**
     * 查询文章管理
     * 
     * @param id 文章管理主键
     * @return 文章管理
     */
    @Override
    public Article selectArticleById(String id)
    {
        Article article = articleMapper.selectArticleById(id);
        if (article != null) {
            // 加载文章标签
            List<String> tags = articleTagMapper.selectTagsByArticleId(id);
            article.setTags(tags);
        }
        return article;
    }

    /**
     * 查询文章管理列表
     * 
     * @param article 文章管理
     * @return 文章管理
     */
    @Override
    public List<Article> selectArticleList(Article article)
    {
        List<Article> articles = articleMapper.selectArticleList(article);
        // 批量加载标签
        loadArticleTags(articles);
        return articles;
    }

    /**
     * 分页查询我的文章列表
     * 
     * @param params 查询参数
     * @return 文章集合
     */
    @Override
    public List<Article> selectMyArticleList(Map<String, Object> params)
    {
        String currentUserId = SecurityUtils.getUserId().toString();
        requireNonBlank(currentUserId, "用户未登录");

        // 构建查询参数
        Map<String, Object> queryParams = buildStandardParams(params, null);
        
        // 构建排序参数
        String sortBy = (String) params.get("sortBy");
        String orderByClause = buildArticleOrderBy(sortBy);
        queryParams.put("orderBy", orderByClause);

        List<Article> articles = articleMapper.selectMyArticleList(currentUserId, queryParams);
        // 批量加载标签
        loadArticleTags(articles);
        return articles;
    }

    /**
     * 新增文章管理
     * 
     * @param article 文章管理
     * @return 结果
     */
    @Override
    @Transactional
    public int insertArticle(Article article)
    {
        // 参数校验
        requireNonBlank(article.getTitle(), "文章标题不能为空");
        requireNonBlank(article.getContent(), "文章内容不能为空");
        // 设置作者信息
        String currentUserId = SecurityUtils.getUserId().toString();
        String currentUserName = SecurityUtils.getNickName();
        article.setAuthorId(currentUserId);
        article.setAuthorName(currentUserName);

        // 设置默认值
        if (StringUtils.isEmpty(article.getStatus())) {
            article.setStatus(Boolean.TRUE.equals(article.getIsDraft()) ? "draft" : "reviewing");
        }
        if (StringUtils.isEmpty(article.getVisibility())) {
            article.setVisibility("public");
        }
        if (StringUtils.isEmpty(article.getCommentSetting())) {
            article.setCommentSetting("all");
        }
        if (article.getViews() == null) {
            article.setViews(0L);
        }
        if (article.getLikes() == null) {
            article.setLikes(0L);
        }
        if (article.getComments() == null) {
            article.setComments(0L);
        }
        if (article.getShares() == null) {
            article.setShares(0L);
        }

        // 插入文章
        int result = articleMapper.insertArticle(article);

        // 保存标签
        if (result > 0 && article.getTags() != null && !article.getTags().isEmpty()) {
            saveArticleTags(article.getId(), article.getTags());
        }

        return result;
    }

    /**
     * 修改文章管理
     * 
     * @param article 文章管理
     * @return 结果
     */
    @Override
    @Transactional
    public int updateArticle(Article article)
    {
        requireNonBlank(article.getId(), "文章ID不能为空");

        // 更新文章
        int result = articleMapper.updateArticle(article);

        // 更新标签
        if (result > 0 && article.getTags() != null) {
            // 删除原有标签
            articleTagMapper.deleteArticleTagsByArticleId(article.getId());
            // 保存新标签
            if (!article.getTags().isEmpty()) {
                saveArticleTags(article.getId(), article.getTags());
            }
        }

        return result;
    }

    /**
     * 批量删除文章管理
     * 
     * @param ids 需要删除的文章管理主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteArticleByIds(String[] ids)
    {
        if (ids == null || ids.length == 0) {
            throw new IllegalArgumentException("删除的文章ID不能为空");
        }

        // 检查所有文章的所有权
        for (String id : ids) {
            if (!checkArticleOwnership(id)) {
                throw new IllegalArgumentException("无权限删除文章: " + id);
            }
        }

        // 删除文章标签
        for (String id : ids) {
            articleTagMapper.deleteArticleTagsByArticleId(id);
        }

        return articleMapper.deleteArticleByIds(ids);
    }

    /**
     * 删除文章管理信息
     * 
     * @param id 文章管理主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteArticleById(String id)
    {
        requireNonBlank(id, "文章ID不能为空");
        
        // 检查文章所有权
        if (!checkArticleOwnership(id)) {
            throw new IllegalArgumentException("无权限删除该文章");
        }

        // 删除文章标签
        articleTagMapper.deleteArticleTagsByArticleId(id);

        return articleMapper.deleteArticleById(id);
    }

    /**
     * 发布文章
     * 
     * @param id 文章ID
     * @return 结果
     */
    @Override
    public int publishArticle(String id)
    {
        requireNonBlank(id, "文章ID不能为空");

        // 检查文章所有权
        if (!checkArticleOwnership(id)) {
            throw new IllegalArgumentException("无权限操作该文章");
        }

        // 检查文章状态
        Article article = articleMapper.selectArticleById(id);
        if (article == null) {
            throw new IllegalArgumentException("文章不存在");
        }
        if (!"draft".equals(article.getStatus())) {
            throw new IllegalArgumentException("只有草稿状态的文章才能发布");
        }

        String publishTime = DateUtils.getTime();
        return articleMapper.publishArticle(id, publishTime);
    }

    /**
     * 下架文章
     * 
     * @param id 文章ID
     * @param reason 下架原因
     * @return 结果
     */
    @Override
    public int unpublishArticle(String id, String reason)
    {
        requireNonBlank(id, "文章ID不能为空");
        
        // 检查文章所有权
        if (!checkArticleOwnership(id)) {
            throw new IllegalArgumentException("无权限操作该文章");
        }

        // 检查文章状态
        Article article = articleMapper.selectArticleById(id);
        if (article == null) {
            throw new IllegalArgumentException("文章不存在");
        }
        if (!"published".equals(article.getStatus())) {
            throw new IllegalArgumentException("只有已发布的文章才能下架");
        }

        return articleMapper.unpublishArticle(id, reason);
    }

    /**
     * 保存草稿
     * 
     * @param article 文章内容
     * @return 结果
     */
    @Override
    public Map<String, Object> saveDraft(Article article)
    {
        Map<String, Object> result = new HashMap<>();
        
        // 设置草稿状态
        article.setStatus("draft");
        article.setIsDraft(true);

        int rows;
        if (StringUtils.isEmpty(article.getId())) {
            // 新建草稿
            rows = insertArticle(article);
            result.put("id", article.getId());
        } else {
            // 更新草稿
            rows = updateArticle(article);
            result.put("id", article.getId());
        }

        result.put("success", rows > 0);
        result.put("saveTime", DateUtils.getTime());
        return result;
    }

    /**
     * 上传封面图片
     * 
     * @param file 图片文件
     * @param articleId 文章ID（可选）
     * @return 上传结果
     */
    @Override
    public Map<String, Object> uploadCover(MultipartFile file, String articleId)
    {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 上传文件
            String fileName = FileUploadUtils.upload(RuoYiConfig.getUploadPath(), file);
            String url = RuoYiConfig.getProfile() + fileName;
            
            result.put("success", true);
            result.put("coverUrl", url);
            result.put("uploadTime", DateUtils.getTime());

            // 如果提供了文章ID，更新文章封面
            if (StringUtils.isNotEmpty(articleId) && checkArticleOwnership(articleId)) {
                Article article = new Article();
                article.setId(articleId);
                article.setCover(url);
                articleMapper.updateArticle(article);
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "上传失败: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * 导出文章
     * 
     * @param id 文章ID
     * @param format 导出格式
     * @param includeComments 是否包含评论
     * @return 导出结果
     */
    @Override
    public Map<String, Object> exportArticle(String id, String format, Boolean includeComments)
    {
        Map<String, Object> result = new HashMap<>();
        
        requireNonBlank(id, "文章ID不能为空");
        requireNonBlank(format, "导出格式不能为空");
        
        // 检查文章所有权
        if (!checkArticleOwnership(id)) {
            throw new IllegalArgumentException("无权限操作该文章");
        }

        Article article = selectArticleById(id);
        if (article == null) {
            throw new IllegalArgumentException("文章不存在");
        }

        // TODO: 实现具体的导出逻辑
        result.put("success", true);
        result.put("downloadUrl", ""); // 生成的下载链接
        result.put("fileName", article.getTitle() + "." + format);
        result.put("fileSize", 0);
        result.put("expireTime", DateUtils.parseDateToStr("yyyy-MM-dd HH:mm:ss", 
            DateUtils.addHours(new Date(), 24))); // 24小时后过期

        return result;
    }

    /**
     * 获取文章统计数据
     * 
     * @param timeRange 时间范围
     * @return 统计数据
     */
    @Override
    public ArticleStatsVO getArticleStatistics(String timeRange)
    {
        String currentUserId = SecurityUtils.getUserId().toString();
        requireNonBlank(currentUserId, "用户未登录");

        ArticleStatsVO stats = articleMapper.selectArticleStatistics(currentUserId, timeRange);
        if (stats == null) {
            stats = new ArticleStatsVO();
            stats.setArticlesTotal(0L);
            stats.setTotalViews(0L);
            stats.setTotalLikes(0L);
            stats.setTotalComments(0L);
            stats.setPublishedCount(0L);
            stats.setDraftCount(0L);
            stats.setReviewingCount(0L);
        }

       /* // 获取分类统计
        List<ArticleStatsVO.CategoryStatsVO> categoryStats = 
            articleMapper.selectCategoryStatistics(currentUserId);
        stats.setCategoryStats(categoryStats);

        // 获取趋势数据
        List<ArticleStatsVO.TrendDataVO> trendData = 
            articleMapper.selectTrendData(currentUserId, timeRange);
        stats.setTrendData(trendData);*/

        return stats;
    }

    /**
     * 获取文章数据分析
     * 
     * @param id 文章ID
     * @param timeRange 时间范围
     * @return 分析数据
     */
    @Override
    public Map<String, Object> getArticleAnalytics(String id, String timeRange)
    {
        Map<String, Object> result = new HashMap<>();
        
        requireNonBlank(id, "文章ID不能为空");
        
        // 检查文章所有权
        if (!checkArticleOwnership(id)) {
            throw new IllegalArgumentException("无权限查看该文章");
        }

        Article article = selectArticleById(id);
        if (article == null) {
            throw new IllegalArgumentException("文章不存在");
        }

        // 文章基本信息
        Map<String, Object> articleInfo = new HashMap<>();
        articleInfo.put("id", article.getId());
        articleInfo.put("title", article.getTitle());
        articleInfo.put("publishTime", article.getPublishTime());
        result.put("articleInfo", articleInfo);

        // 当前统计数据
        Map<String, Object> currentStats = new HashMap<>();
        currentStats.put("views", article.getViews());
        currentStats.put("likes", article.getLikes());
        currentStats.put("comments", article.getComments());
        currentStats.put("shares", article.getShares());

        return result;
    }

    /**
     * 更新文章统计数据
     * 
     * @param id 文章ID
     * @param field 统计字段
     * @param increment 增量
     * @return 结果
     */
    @Override
    public int updateArticleStats(String id, String field, Long increment)
    {
        requireNonBlank(id, "文章ID不能为空");
        requireNonBlank(field, "统计字段不能为空");
        requireNonNull(increment, "增量不能为空");

        // 验证字段名
        if (!List.of("views", "likes", "comments", "shares").contains(field)) {
            throw new IllegalArgumentException("无效的统计字段: " + field);
        }

        return articleMapper.updateArticleStats(id, field, increment);
    }

    /**
     * 检查文章所有权
     * 
     * @param id 文章ID
     * @return 是否有权限
     */
    @Override
    public boolean checkArticleOwnership(String id)
    {
        if (StringUtils.isEmpty(id)) {
            return false;
        }

        String currentUserId = SecurityUtils.getUserId().toString();
        if (StringUtils.isEmpty(currentUserId)) {
            return false;
        }

        return articleMapper.checkArticleOwnership(id, currentUserId) > 0;
    }

    /**
     * 生成文章摘要
     * 
     * @param content 文章内容
     * @return 摘要
     */
    @Override
    public String generateSummary(String content)
    {
        if (StringUtils.isEmpty(content)) {
            return "";
        }

        // 移除HTML标签
        String text = content.replaceAll("<[^>]+>", "");
        // 移除多余空白字符
        text = text.replaceAll("\\s+", " ").trim();
        
        // 截取前200个字符作为摘要
        if (text.length() > 200) {
            text = text.substring(0, 200) + "...";
        }
        
        return text;
    }

    /**
     * 构建文章排序子句
     * 
     * @param sortBy 排序字段
     * @return 排序子句
     */
    private String buildArticleOrderBy(String sortBy) {
        // 定义支持的排序字段映射
        Map<String, String> sortFieldMap = new HashMap<>();
        sortFieldMap.put("publishTime", "publish_time");      // 发布时间
        sortFieldMap.put("updateTime", "update_time");        // 更新时间
        sortFieldMap.put("views", "views");                   // 阅读量
        sortFieldMap.put("likes", "likes");                   // 点赞数
        
        // 验证并转换排序字段
        if (StringUtils.isNotEmpty(sortBy) && sortFieldMap.containsKey(sortBy)) {
            return sortFieldMap.get(sortBy) + " desc";
        }
        
        // 默认按发布时间倒序
        return "publish_time desc";
    }

    /**
     * 批量加载文章标签
     * 
     * @param articles 文章列表
     */
    private void loadArticleTags(List<Article> articles)
    {
        if (articles == null || articles.isEmpty()) {
            return;
        }

        for (Article article : articles) {
            if (article != null && StringUtils.isNotEmpty(article.getId())) {
                List<String> tags = articleTagMapper.selectTagsByArticleId(article.getId());
                article.setTags(tags);
            }
        }
    }

    /**
     * 保存文章标签
     * 
     * @param articleId 文章ID
     * @param tags 标签列表
     */
    private void saveArticleTags(String articleId, List<String> tags)
    {
        if (StringUtils.isEmpty(articleId) || tags == null || tags.isEmpty()) {
            return;
        }

        // 限制标签数量
        if (tags.size() > 5) {
            throw new IllegalArgumentException("文章标签不能超过5个");
        }

        List<ArticleTag> articleTags = new ArrayList<>();
        String currentUserId = SecurityUtils.getNickName();
        
        for (String tagName : tags) {
            if (StringUtils.isNotEmpty(tagName) && tagName.length() <= 50) {
                ArticleTag articleTag = new ArticleTag();
                articleTag.setArticleId(articleId);
                articleTag.setTagName(tagName.trim());
                articleTag.setCreateBy(currentUserId);
                articleTag.setCreateTime(new Date());
                articleTag.setUpdateBy(currentUserId);
                articleTag.setUpdateTime(new Date());
                articleTags.add(articleTag);
            }
        }

        if (!articleTags.isEmpty()) {
            articleTagMapper.batchInsertArticleTags(articleTags);
        }
    }
}
