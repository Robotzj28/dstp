package com.ruoyi.dev.mapper;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.Article;
import com.ruoyi.dev.domain.vo.ArticleStatsVO;
import org.apache.ibatis.annotations.Param;

/**
 * 文章管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public interface ArticleMapper 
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
     * 根据条件查询文章列表（支持复杂查询）
     * 
     * @param article 文章实体
     * @param params 额外参数
     * @return 文章集合
     */
    public List<Article> selectArticleListWithParams(@Param("article") Article article, @Param("params") Map<String, Object> params);

    /**
     * 查询当前用户的文章列表
     * 
     * @param authorId 作者ID
     * @param params 查询参数
     * @return 文章集合
     */
    public List<Article> selectMyArticleList(@Param("authorId") String authorId, @Param("params") Map<String, Object> params);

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
     * 删除文章管理
     * 
     * @param id 文章管理主键
     * @return 结果
     */
    public int deleteArticleById(String id);

    /**
     * 批量删除文章管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteArticleByIds(String[] ids);

    /**
     * 发布文章
     * 
     * @param id 文章ID
     * @param publishTime 发布时间
     * @return 结果
     */
    public int publishArticle(@Param("id") String id, @Param("publishTime") String publishTime);

    /**
     * 下架文章
     * 
     * @param id 文章ID
     * @param reason 下架原因
     * @return 结果
     */
    public int unpublishArticle(@Param("id") String id, @Param("reason") String reason);

    /**
     * 更新文章统计数据
     * 
     * @param id 文章ID
     * @param field 统计字段（views/likes/comments/shares）
     * @param increment 增量
     * @return 结果
     */
    public int updateArticleStats(@Param("id") String id, @Param("field") String field, @Param("increment") Long increment);

    /**
     * 获取文章统计数据
     * 
     * @param authorId 作者ID
     * @param timeRange 时间范围
     * @return 统计数据
     */
    public ArticleStatsVO selectArticleStatistics(@Param("authorId") String authorId, @Param("timeRange") String timeRange);

    /**
     * 获取分类统计数据
     * 
     * @param authorId 作者ID
     * @return 分类统计集合
     */
    public List<ArticleStatsVO.CategoryStatsVO> selectCategoryStatistics(@Param("authorId") String authorId);

    /**
     * 获取趋势数据
     * 
     * @param authorId 作者ID
     * @param timeRange 时间范围
     * @return 趋势数据集合
     */
    public List<ArticleStatsVO.TrendDataVO> selectTrendData(@Param("authorId") String authorId, @Param("timeRange") String timeRange);

    /**
     * 检查文章所有权
     * 
     * @param id 文章ID
     * @param authorId 作者ID
     * @return 是否有权限
     */
    public int checkArticleOwnership(@Param("id") String id, @Param("authorId") String authorId);

    /**
     * 更新文章浏览量
     * 
     * @param articleId 文章ID
     * @return 结果
     */
    public int incrementArticleViews(@Param("articleId") String articleId);

    /**
     * 更新文章点赞数
     * 
     * @param articleId 文章ID
     * @param increment 增量（1表示点赞，-1表示取消点赞）
     * @return 结果
     */
    public int updateArticleLikes(@Param("articleId") String articleId, @Param("increment") int increment);

    /**
     * 获取文章详细信息（包含当前用户的互动状态）
     * 
     * @param articleId 文章ID
     * @param userId 用户ID
     * @return 文章信息和互动状态
     */
    public Map<String, Object> selectArticleWithInteraction(@Param("articleId") String articleId, @Param("userId") Long userId);
}
