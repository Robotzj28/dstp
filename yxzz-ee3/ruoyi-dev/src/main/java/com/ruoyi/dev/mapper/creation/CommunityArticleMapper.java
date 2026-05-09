package com.ruoyi.dev.mapper.creation;

import com.ruoyi.dev.domain.community.CommunityArticle;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 社区文章Mapper接口
 */
public interface CommunityArticleMapper {
    List<CommunityArticle> selectArticleList(Map<String, Object> query);

    CommunityArticle selectArticleById(@Param("id") Long id);

    /**
     * 查询文章详情（包含当前用户的交互状态）
     */
    CommunityArticle selectArticleDetailWithInteraction(@Param("id") Long id, @Param("userId") Long userId);

    int insertArticle(CommunityArticle article);

    int updateArticle(CommunityArticle article);

    int publishArticle(@Param("id") Long id);

    int updateVisibility(@Param("id") Long id, @Param("visibility") String visibility);

    int updateCommentSetting(@Param("id") Long id, @Param("commentSetting") String commentSetting);

    Map<String, Object> selectArticleStats(@Param("id") Long id);

    /** 更新点赞计数（delta可为正负） */
    int updateLikes(@Param("id") Long id, @Param("delta") int delta);

    /** 更新收藏计数（delta可为正负） */
    int updateCollections(@Param("id") Long id, @Param("delta") int delta);

    /** 更新评论计数（delta可为正负） */
    int updateComments(@Param("id") Long id, @Param("delta") int delta);

    /** 浏览量加一 */
    int incrementViews(@Param("id") Long id);

    /**
     * 推荐作者（按已发布文章数倒序）
     * @param limit 返回条数
     * @return 每条包含 id/name/avatar/articles 的 map
     */
    List<Map<String, Object>> selectTopAuthors(@Param("limit") int limit);

    /**
     * 社区整体统计（文章总数、今日发布、今日阅读、参与用户数）
     * @return 包含 totalArticles、todayPosts、todayViews、totalUsers 的 Map
     */
    Map<String, Object> selectCommunityStats(@Param("userId") Long userId);

    /**
     * 删除文章（逻辑删除）
     */
    int deleteArticleById(@Param("id") Long id);

    /**
     * 查询用户所有文章的统计数据汇总
     */
    Map<String, Object> selectUserTotalStats(@Param("userId") Long userId);
}
