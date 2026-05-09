package com.ruoyi.dev.service.impl.creation;

import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.mapper.creation.CommunityArticleMapper;
import com.ruoyi.dev.mapper.creation.CommunityInteractionMapper;
import com.ruoyi.dev.service.creation.ICommunityInteractionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class CommunityInteractionServiceImpl implements ICommunityInteractionService {

    @Autowired
    private CommunityInteractionMapper interactionMapper;

    @Autowired
    private CommunityArticleMapper articleMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> like(Long articleId, String action) {
        Long userId = SecurityUtils.getUserId();
        int rows;
        boolean liked = "like".equalsIgnoreCase(action);
        rows = liked ? interactionMapper.insertLike(articleId, userId) : interactionMapper.deleteLike(articleId, userId);
        // 成功写入/删除交互记录后，同步更新文章点赞计数
        if (rows > 0) {
            articleMapper.updateLikes(articleId, liked ? 1 : -1);
        }
        Map<String, Object> result = new HashMap<>();
        result.put("liked", liked);
        result.put("rows", rows);
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> collect(Long articleId, String action) {
        Long userId = SecurityUtils.getUserId();
        int rows;
        boolean collected = "collect".equalsIgnoreCase(action);
        rows = collected ? interactionMapper.insertCollect(articleId, userId) : interactionMapper.deleteCollect(articleId, userId);
        // 成功写入/删除交互记录后，同步更新文章收藏计数
        if (rows > 0) {
            articleMapper.updateCollections(articleId, collected ? 1 : -1);
        }
        Map<String, Object> result = new HashMap<>();
        result.put("collected", collected);
        result.put("rows", rows);
        return result;
    }

    @Override
    public Map<String, Object> share(Long articleId, String channel) {
        Map<String, Object> result = new HashMap<>();
        result.put("url", "https://community.local/s/" + articleId);
        result.put("channel", channel);
        return result;
    }

    @Override
    public Map<String, Object> follow(Long authorId, String action) {
        Long userId = SecurityUtils.getUserId();
        int rows;
        boolean followed = "follow".equalsIgnoreCase(action);
        rows = followed ? interactionMapper.insertFollow(authorId, userId) : interactionMapper.deleteFollow(authorId, userId);
        Map<String, Object> result = new HashMap<>();
        result.put("followed", followed);
        result.put("rows", rows);
        return result;
    }

    @Override
    public Map<String, Object> getFollowStatus(Long authorId) {
        Long userId = SecurityUtils.getUserId();
        int exists = interactionMapper.existsFollow(authorId, userId);
        Map<String, Object> result = new HashMap<>();
        result.put("followed", exists > 0);
        return result;
    }
}