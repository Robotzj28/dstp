package com.ruoyi.dev.service.creation;

import java.util.Map;

/**
 * 社区互动服务接口（点赞、收藏、分享、关注）
 */
public interface ICommunityInteractionService {

    Map<String, Object> like(Long articleId, String action);

    Map<String, Object> collect(Long articleId, String action);

    Map<String, Object> share(Long articleId, String channel);

    Map<String, Object> follow(Long authorId, String action);

    /** 查询当前登录用户是否已关注指定作者 */
    Map<String, Object> getFollowStatus(Long authorId);
}