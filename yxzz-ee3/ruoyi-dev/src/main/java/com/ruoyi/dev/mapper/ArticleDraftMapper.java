package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ArticleDraft;
import org.apache.ibatis.annotations.Param;

/**
 * 文章草稿Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-18
 */
public interface ArticleDraftMapper 
{
    /**
     * 查询文章草稿
     * 
     * @param id 文章草稿主键
     * @return 文章草稿
     */
    public ArticleDraft selectArticleDraftById(String id);

    /**
     * 查询文章草稿列表
     * 
     * @param articleDraft 文章草稿
     * @return 文章草稿集合
     */
    public List<ArticleDraft> selectArticleDraftList(ArticleDraft articleDraft);

    /**
     * 根据作者ID查询草稿列表
     * 
     * @param authorId 作者ID
     * @return 草稿集合
     */
    public List<ArticleDraft> selectDraftsByAuthorId(@Param("authorId") String authorId);

    /**
     * 新增文章草稿
     * 
     * @param articleDraft 文章草稿
     * @return 结果
     */
    public int insertArticleDraft(ArticleDraft articleDraft);

    /**
     * 修改文章草稿
     * 
     * @param articleDraft 文章草稿
     * @return 结果
     */
    public int updateArticleDraft(ArticleDraft articleDraft);

    /**
     * 删除文章草稿
     * 
     * @param id 文章草稿主键
     * @return 结果
     */
    public int deleteArticleDraftById(String id);

    /**
     * 批量删除文章草稿
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteArticleDraftByIds(String[] ids);

    /**
     * 检查草稿所有权
     * 
     * @param id 草稿ID
     * @param authorId 作者ID
     * @return 是否有权限
     */
    public int checkDraftOwnership(@Param("id") String id, @Param("authorId") String authorId);
}
