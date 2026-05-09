package com.ruoyi.dev.service.impl.creation;

import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.community.CommunityArticle;
import com.ruoyi.dev.domain.community.CommunityComment;
import com.ruoyi.dev.mapper.creation.CommunityArticleMapper;
import com.ruoyi.dev.mapper.creation.CommunityCommentMapper;
import com.ruoyi.dev.mapper.creation.CommunityInteractionMapper;
import com.ruoyi.dev.service.creation.ICommunityCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CommunityCommentServiceImpl implements ICommunityCommentService {

    @Autowired
    private CommunityCommentMapper commentMapper;
    @Autowired
    private CommunityArticleMapper articleMapper;
    @Autowired
    private CommunityInteractionMapper interactionMapper;

    /** 获取文章评论，按父子关系组装树 */
    @Override
    public List<Map<String, Object>> list(Long articleId) {
        List<CommunityComment> rows = commentMapper.selectCommentsByArticleId(articleId);
        if (rows == null || rows.isEmpty()) {
            return Collections.emptyList();
        }
        Map<Long, Map<String, Object>> nodeById = new LinkedHashMap<>();
        List<Map<String, Object>> roots = new ArrayList<>();

        for (CommunityComment c : rows) {
            Map<String, Object> node = new LinkedHashMap<>();
            node.put("id", c.getId());
            node.put("articleId", c.getArticleId());
            node.put("userId", c.getUserId());
            node.put("content", c.getContent());
            node.put("createTime", c.getCreateTime());
            node.put("updateTime", c.getUpdateTime());
            node.put("authorName", c.getAuthorName());
            node.put("authorAvatar", c.getAuthorAvatar());
            node.put("replies", new ArrayList<Map<String, Object>>());
            nodeById.put(c.getId(), node);
        }

        for (CommunityComment c : rows) {
            Long parentId = c.getParentId();
            Map<String, Object> node = nodeById.get(c.getId());
            if (parentId == null) {
                roots.add(node);
            } else {
                Map<String, Object> parent = nodeById.get(parentId);
                if (parent != null) {
                    //noinspection unchecked
                    ((List<Map<String, Object>>) parent.get("replies")).add(node);
                } else {
                    // 找不到父节点则作为根节点兜底
                    roots.add(node);
                }
            }
        }
        return roots;
    }

    /** 添加评论（遵循文章评论设置权限） */
    @Override
    public Long add(Long articleId, Map<String, Object> body) {
        String content = String.valueOf(body.getOrDefault("content", "")).trim();
        if (content.isEmpty()) {
            throw new IllegalArgumentException("评论内容不能为空");
        }
        Long userId = SecurityUtils.getUserId();
        if (userId == null || userId <= 0) {
            throw new IllegalStateException("未登录或登录状态无效");
        }
        CommunityArticle article = articleMapper.selectArticleById(articleId);
        if (article == null) {
            throw new IllegalArgumentException("文章不存在");
        }
        // 评论权限校验
        String setting = article.getCommentSetting(); // all/followers/none
        if ("none".equalsIgnoreCase(setting)) {
            throw new IllegalStateException("该文章已关闭评论");
        }
        if ("followers".equalsIgnoreCase(setting)) {
            Long authorId = article.getUserId();
            if (authorId == null) {
                throw new IllegalStateException("作者信息缺失，无法校验关注关系");
            }
            int exists = interactionMapper.existsFollow(authorId, userId);
            if (exists <= 0) {
                throw new IllegalStateException("仅作者关注者可评论");
            }
        }

        CommunityComment c = new CommunityComment();
        c.setArticleId(articleId);
        c.setUserId(userId);
        c.setContent(content);
        // 处理父子关系
        Long parentId = null;
        Object parentObj = body.get("parentId");
        if (parentObj != null) {
            try {
                parentId = Long.valueOf(String.valueOf(parentObj));
            } catch (Exception ignored) {}
        }
        c.setParentId(parentId);
        if (parentId != null) {
            CommunityComment parent = commentMapper.selectCommentById(parentId);
            if (parent == null) {
                throw new IllegalArgumentException("父评论不存在");
            }
            c.setRootId(parent.getRootId() != null ? parent.getRootId() : parent.getId());
        }
        int rows = commentMapper.insertComment(c);
        if (rows <= 0 || c.getId() == null) {
            throw new IllegalStateException("评论插入失败");
        }
        // 评论计数+1
        articleMapper.updateComments(articleId, 1);
        return c.getId();
    }

    /** 删除/隐藏评论（作者或管理员） */
    @Override
    public boolean delete(Long commentId) {
        CommunityComment existing = commentMapper.selectCommentById(commentId);
        if (existing == null) {
            return false;
        }
        Long currentUserId = SecurityUtils.getUserId();
        boolean isOwner = Objects.equals(currentUserId, existing.getUserId());
        boolean isAdmin = SecurityUtils.isAdmin(currentUserId);
        if (!isOwner && !isAdmin) {
            throw new IllegalStateException("无权限删除该评论");
        }
        int rows = commentMapper.hideComment(commentId);
        if (rows > 0) {
            // 评论计数-1（仅隐藏该条）
            articleMapper.updateComments(existing.getArticleId(), -1);
            return true;
        }
        return false;
    }
}