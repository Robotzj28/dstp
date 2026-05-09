package com.ruoyi.dev.service.creation;

import com.ruoyi.dev.domain.community.CommunityArticle;

import java.util.List;
import java.util.Map;

/**
 * 社区文章服务接口
 */
public interface ICommunityArticleService {

    List<CommunityArticle> list(Map<String, Object> query);

    CommunityArticle detail(Long id);

    Long create(Map<String, Object> body);

    int update(Long id, Map<String, Object> body);

    boolean publish(Long id);

    boolean updateVisibility(Long id, String visibility);

    boolean updateCommentSetting(Long id, String commentSetting);

    Map<String, Object> stats(Long id);

    /** 浏览量加一 */
    int incrementViews(Long id);

    /** 删除文章 */
    int delete(Long id);
}