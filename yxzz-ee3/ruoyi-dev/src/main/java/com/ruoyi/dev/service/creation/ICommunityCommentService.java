package com.ruoyi.dev.service.creation;

import java.util.List;
import java.util.Map;

/**
 * 社区评论服务接口
 */
public interface ICommunityCommentService {
    /** 获取文章评论（树状结构：顶级评论+回复） */
    List<Map<String, Object>> list(Long articleId);

    /** 添加评论（支持回复） */
    Long add(Long articleId, Map<String, Object> body);

    /** 删除/隐藏评论（作者或管理员） */
    boolean delete(Long commentId);
}