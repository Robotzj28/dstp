package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ArticleTag;
import org.apache.ibatis.annotations.Param;

/**
 * 文章标签关系Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public interface ArticleTagMapper 
{
    /**
     * 查询文章标签关系
     * 
     * @param id 文章标签关系主键
     * @return 文章标签关系
     */
    public ArticleTag selectArticleTagById(Long id);

    /**
     * 查询文章标签关系列表
     * 
     * @param articleTag 文章标签关系
     * @return 文章标签关系集合
     */
    public List<ArticleTag> selectArticleTagList(ArticleTag articleTag);

    /**
     * 根据文章ID查询标签列表
     * 
     * @param articleId 文章ID
     * @return 标签名称集合
     */
    public List<String> selectTagsByArticleId(@Param("articleId") String articleId);

    /**
     * 新增文章标签关系
     * 
     * @param articleTag 文章标签关系
     * @return 结果
     */
    public int insertArticleTag(ArticleTag articleTag);

    /**
     * 批量新增文章标签关系
     * 
     * @param articleTags 文章标签关系集合
     * @return 结果
     */
    public int batchInsertArticleTags(@Param("articleTags") List<ArticleTag> articleTags);

    /**
     * 修改文章标签关系
     * 
     * @param articleTag 文章标签关系
     * @return 结果
     */
    public int updateArticleTag(ArticleTag articleTag);

    /**
     * 删除文章标签关系
     * 
     * @param id 文章标签关系主键
     * @return 结果
     */
    public int deleteArticleTagById(Long id);

    /**
     * 批量删除文章标签关系
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteArticleTagByIds(Long[] ids);

    /**
     * 根据文章ID删除所有标签关系
     * 
     * @param articleId 文章ID
     * @return 结果
     */
    public int deleteArticleTagsByArticleId(@Param("articleId") String articleId);
}
