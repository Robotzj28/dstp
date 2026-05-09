package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ArticleStatistics;
import org.apache.ibatis.annotations.Param;

/**
 * 文章统计Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public interface ArticleStatisticsMapper 
{
    /**
     * 查询文章统计
     * 
     * @param id 文章统计主键
     * @return 文章统计
     */
    public ArticleStatistics selectArticleStatisticsById(Long id);

    /**
     * 查询文章统计列表
     * 
     * @param articleStatistics 文章统计
     * @return 文章统计集合
     */
    public List<ArticleStatistics> selectArticleStatisticsList(ArticleStatistics articleStatistics);

    /**
     * 根据文章ID和日期查询统计记录
     * 
     * @param articleId 文章ID
     * @param statDate 统计日期
     * @return 文章统计
     */
    public ArticleStatistics selectByArticleIdAndDate(@Param("articleId") String articleId, @Param("statDate") String statDate);

    /**
     * 新增文章统计
     * 
     * @param articleStatistics 文章统计
     * @return 结果
     */
    public int insertArticleStatistics(ArticleStatistics articleStatistics);

    /**
     * 修改文章统计
     * 
     * @param articleStatistics 文章统计
     * @return 结果
     */
    public int updateArticleStatistics(ArticleStatistics articleStatistics);

    /**
     * 删除文章统计
     * 
     * @param id 文章统计主键
     * @return 结果
     */
    public int deleteArticleStatisticsById(Long id);

    /**
     * 批量删除文章统计
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteArticleStatisticsByIds(Long[] ids);

    /**
     * 根据文章ID删除统计记录
     * 
     * @param articleId 文章ID
     * @return 结果
     */
    public int deleteArticleStatisticsByArticleId(@Param("articleId") String articleId);

    /**
     * 更新或插入统计数据
     * 
     * @param articleStatistics 统计数据
     * @return 结果
     */
    public int insertOrUpdateStatistics(ArticleStatistics articleStatistics);
}
