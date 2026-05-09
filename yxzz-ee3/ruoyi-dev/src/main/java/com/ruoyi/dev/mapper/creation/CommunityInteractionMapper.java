package com.ruoyi.dev.mapper.creation;

import org.apache.ibatis.annotations.Param;

/**
 * 社区互动Mapper接口（点赞、收藏、关注）
 */
public interface CommunityInteractionMapper {
    int insertLike(@Param("articleId") Long articleId, @Param("userId") Long userId);
    int deleteLike(@Param("articleId") Long articleId, @Param("userId") Long userId);
    int insertCollect(@Param("articleId") Long articleId, @Param("userId") Long userId);
    int deleteCollect(@Param("articleId") Long articleId, @Param("userId") Long userId);
    int insertFollow(@Param("authorId") Long authorId, @Param("userId") Long userId);
    int deleteFollow(@Param("authorId") Long authorId, @Param("userId") Long userId);
    int existsFollow(@Param("authorId") Long authorId, @Param("userId") Long userId);
}