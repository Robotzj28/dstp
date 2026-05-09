package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.Article;
import com.ruoyi.dev.domain.vo.ArticleStatsVO;
import org.springframework.web.multipart.MultipartFile;

/**
 * 文章管理Service接口
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public interface IArticleService 
{
    /**
     * 查询文章管理
     * 
     * @param id 文章管理主键
     * @return 文章管理
     */
    public Article selectArticleById(String id);

    /**
     * 查询文章管理列表
     * 
     * @param article 文章管理
     * @return 文章管理集合
     */
    public List<Article> selectArticleList(Article article);

    /**
     * 分页查询我的文章列表
     * 
     * @param params 查询参数
     * @return 文章集合
     */
    public List<Article> selectMyArticleList(Map<String, Object> params);

    /**
     * 新增文章管理
     * 
     * @param article 文章管理
     * @return 结果
     */
    public int insertArticle(Article article);

    /**
     * 修改文章管理
     * 
     * @param article 文章管理
     * @return 结果
     */
    public int updateArticle(Article article);

    /**
     * 批量删除文章管理
     * 
     * @param ids 需要删除的文章管理主键集合
     * @return 结果
     */
    public int deleteArticleByIds(String[] ids);

    /**
     * 删除文章管理信息
     * 
     * @param id 文章管理主键
     * @return 结果
     */
    public int deleteArticleById(String id);

    /**
     * 发布文章
     * 
     * @param id 文章ID
     * @return 结果
     */
    public int publishArticle(String id);

    /**
     * 下架文章
     * 
     * @param id 文章ID
     * @param reason 下架原因
     * @return 结果
     */
    public int unpublishArticle(String id, String reason);

    /**
     * 保存草稿
     * 
     * @param article 文章内容
     * @return 结果
     */
    public Map<String, Object> saveDraft(Article article);

    /**
     * 上传封面图片
     * 
     * @param file 图片文件
     * @param articleId 文章ID（可选）
     * @return 上传结果
     */
    public Map<String, Object> uploadCover(MultipartFile file, String articleId);

    /**
     * 导出文章
     * 
     * @param id 文章ID
     * @param format 导出格式
     * @param includeComments 是否包含评论
     * @return 导出结果
     */
    public Map<String, Object> exportArticle(String id, String format, Boolean includeComments);

    /**
     * 获取文章统计数据
     * 
     * @param timeRange 时间范围
     * @return 统计数据
     */
    public ArticleStatsVO getArticleStatistics(String timeRange);

    /**
     * 获取文章数据分析
     * 
     * @param id 文章ID
     * @param timeRange 时间范围
     * @return 分析数据
     */
    public Map<String, Object> getArticleAnalytics(String id, String timeRange);

    /**
     * 更新文章统计数据
     * 
     * @param id 文章ID
     * @param field 统计字段（views/likes/comments/shares）
     * @param increment 增量
     * @return 结果
     */
    public int updateArticleStats(String id, String field, Long increment);

    /**
     * 检查文章所有权
     * 
     * @param id 文章ID
     * @return 是否有权限
     */
    public boolean checkArticleOwnership(String id);

    /**
     * 生成文章摘要
     * 
     * @param content 文章内容
     * @return 摘要
     */
    public String generateSummary(String content);
}
