package com.ruoyi.dev.service.impl.creation;

import com.ruoyi.dev.domain.community.CommunityArticle;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.dev.mapper.creation.CommunityArticleMapper;
import com.ruoyi.dev.service.creation.ICommunityArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.CommunityStatsMapper;
import com.ruoyi.system.domain.CommunityStats;

import java.util.*;

@Service
public class CommunityArticleServiceImpl implements ICommunityArticleService {

    @Autowired
    private CommunityArticleMapper articleMapper;
    @Autowired
    private CommunityStatsMapper statsMapper;
    @Autowired
    private com.ruoyi.dev.mapper.creation.CommunityViewLogMapper viewLogMapper;

    @Override
    public List<CommunityArticle> list(Map<String, Object> query) {
        // 注入当前登录用户ID用于列表交互状态联查
        Long userId = SecurityUtils.getUserId();
        if (userId != null) {
            query.put("userId", userId);
        }
        // 仅传递排序键（白名单校验），由 Mapper 层根据业务构建排序
        String sortBy = String.valueOf(query.getOrDefault("sortBy", "publish_time"));
        Set<String> allow = new HashSet<>(Arrays.asList("hot", "update_time", "views", "likes", "publish_time"));
        if (!allow.contains(sortBy)) {
            sortBy = "publish_time";
        }
        query.put("sortBy", sortBy);
        // 若选择热门排序，注入加权参数（可通过配置覆盖）
        if ("hot".equals(sortBy)) {
            int wViews = propOrDefault("ruoyi.community.hot.weight.views", 1);
            int wLikes = propOrDefault("ruoyi.community.hot.weight.likes", 3);
            int wComments = propOrDefault("ruoyi.community.hot.weight.comments", 2);
            int wCollections = propOrDefault("ruoyi.community.hot.weight.collections", 5);
            query.put("wViews", wViews);
            query.put("wLikes", wLikes);
            query.put("wComments", wComments);
            query.put("wCollections", wCollections);
        }
        List<CommunityArticle> list = articleMapper.selectArticleList(query);
        return list == null ? Collections.emptyList() : list;
    }

    @Override
    public CommunityArticle detail(Long id) {
        Long userId = SecurityUtils.getUserId();
        CommunityArticle article = articleMapper.selectArticleDetailWithInteraction(id, userId);
        if (article == null) {
            article = new CommunityArticle();
            article.setId(id);
            article.setTitle("未找到文章");
        }
        return article;
    }

    private int propOrDefault(String key, int def) {
        try {
            String val = SpringUtils.getRequiredProperty(key);
            return Integer.parseInt(val);
        } catch (Exception ignore) {
            return def;
        }
    }

    @Override
    public Long create(Map<String, Object> body) {
        CommunityArticle article = new CommunityArticle();
        // 基础校验：标题与内容必填
        String title = (String) body.get("title");
        String content = (String) body.get("content");
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("标题不能为空");
        }
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("内容不能为空");
        }
        // 设置作者用户ID（必须是已登录用户）
        Long uid = SecurityUtils.getUserId();
        if (uid == null || uid <= 0) {
            throw new IllegalStateException("用户未登录或登录状态无效");
        }
        article.setUserId(uid);
        article.setTitle(title);
        article.setContentHtml(content);
        article.setCoverImage((String) body.get("coverImage"));
        article.setCategory((String) body.get("category"));
        Object tagsObj = body.get("tags");
        if (tagsObj instanceof List) {
            List<?> raw = (List<?>) tagsObj;
            if (raw.size() > 3) {
                throw new IllegalArgumentException("标签最多选择3个");
            }
            //noinspection unchecked
            article.setTags((List<String>) raw);
            // 将选中的标签列表写入 summary 字段，供列表直接展示（按需求冗余存储）
            article.setSummary(joinTagsToSummary(raw));
        }
        article.setVisibility((String) body.get("visibility"));
        article.setCommentSetting((String) body.get("commentSetting"));
        article.setStatus("draft");
        // 作者展示信息
        article.setAuthorName(SecurityUtils.getNickName());
        article.setAuthorAvatar(SecurityUtils.getLoginUser().getUser().getAvatar());
        article.setUpdateTime(new Date());
        int rows = articleMapper.insertArticle(article);
        if (rows <= 0 || article.getId() == null) {
            throw new IllegalStateException("文章插入失败");
        }
        return article.getId();
    }

    @Override
    public int update(Long id, Map<String, Object> body) {
        CommunityArticle article = articleMapper.selectArticleById(id);
        if (article == null) {
            article = new CommunityArticle();
            article.setId(id);
        }
        if (body.containsKey("title")) article.setTitle((String) body.get("title"));
        if (body.containsKey("content")) article.setContentHtml((String) body.get("content"));
        if (body.containsKey("coverImage")) article.setCoverImage((String) body.get("coverImage"));
        if (body.containsKey("category")) article.setCategory((String) body.get("category"));
        if (body.containsKey("tags")) {
            Object tagsObj = body.get("tags");
            if (tagsObj instanceof List) {
                List<?> raw = (List<?>) tagsObj;
                if (raw.size() > 3) {
                    throw new IllegalArgumentException("标签最多选择3个");
                }
                //noinspection unchecked
                article.setTags((List<String>) raw);
                // 同步更新 summary 为标签字符串
                article.setSummary(joinTagsToSummary(raw));
            }
        }
        if (body.containsKey("visibility")) article.setVisibility((String) body.get("visibility"));
        if (body.containsKey("commentSetting")) article.setCommentSetting((String) body.get("commentSetting"));
        article.setUpdateTime(new Date());
        return articleMapper.updateArticle(article);
    }

    @Override
    public boolean publish(Long id) {
        int rows = articleMapper.publishArticle(id);
        if (rows > 0) {
            // 发布成功后，在 community_stats 表中插入一条新记录
            CommunityStats stats = new CommunityStats();
            stats.setId(id);
            try {
                statsMapper.insertStats(stats);
            } catch (Exception ignored) {}
        }
        return rows > 0;
    }

    @Override
    public boolean updateVisibility(Long id, String visibility) {
        return articleMapper.updateVisibility(id, visibility) > 0;
    }

    @Override
    public boolean updateCommentSetting(Long id, String commentSetting) {
        return articleMapper.updateCommentSetting(id, commentSetting) > 0;
    }

    @Override
    public Map<String, Object> stats(Long id) {
        Map<String, Object> stats = articleMapper.selectArticleStats(id);
        if (stats == null) {
            stats = new HashMap<>();
            stats.put("views", 0);
            stats.put("likes", 0);
            stats.put("comments", 0);
            stats.put("collections", 0);
        }
        return stats;
    }

    /** 浏览量加一 */
    @Override
    public int incrementViews(Long id) {
        int rows = articleMapper.incrementViews(id);
        if (rows > 0) {
            // 同步更新 community_stats 表中的浏览量
            try {
                statsMapper.incrementViews(id);
            } catch (Exception ignored) {}
            try {
                Long uid = SecurityUtils.getUserId();
                viewLogMapper.insertLog(id, uid);
            } catch (Exception ignored) {}
        }
        return rows;
    }

    @Override
    public int delete(Long id) {
        CommunityArticle article = articleMapper.selectArticleById(id);
        if (article == null) return 0;

        Long userId = SecurityUtils.getUserId();
        if (userId != null && !userId.equals(article.getUserId()) && !SecurityUtils.isAdmin(userId)) {
            throw new RuntimeException("无权删除他人文章");
        }

        return articleMapper.deleteArticleById(id);
    }

    /**
     * 将标签列表序列化为逗号分隔的字符串，存入 summary 字段
     */
    private String joinTagsToSummary(Object tagsObj) {
        try {
            if (tagsObj instanceof List<?>) {
                List<?> list = (List<?>) tagsObj;
                List<String> names = new ArrayList<>();
                for (Object t : list) {
                    if (t == null) continue;
                    if (t instanceof String) {
                        String s = ((String) t).trim();
                        if (!s.isEmpty()) names.add(s);
                    } else {
                        String s = String.valueOf(t).trim();
                        if (!s.isEmpty()) names.add(s);
                    }
                }
                if (!names.isEmpty()) {
                    return String.join(", ", names);
                }
            }
        } catch (Exception ignored) {}
        return null;
    }
}
