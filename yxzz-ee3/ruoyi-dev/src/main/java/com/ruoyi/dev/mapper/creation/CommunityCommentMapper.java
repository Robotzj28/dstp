package com.ruoyi.dev.mapper.creation;

import com.ruoyi.dev.domain.community.CommunityComment;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 社区评论Mapper接口
 */
public interface CommunityCommentMapper {
    /** 根据文章ID查询评论（含作者展示信息） */
    List<CommunityComment> selectCommentsByArticleId(@Param("articleId") Long articleId);

    /** 根据ID查询评论 */
    CommunityComment selectCommentById(@Param("id") Long id);

    /** 新增评论 */
    int insertComment(CommunityComment comment);

    /** 隐藏评论（逻辑删除） */
    int hideComment(@Param("id") Long id);
}