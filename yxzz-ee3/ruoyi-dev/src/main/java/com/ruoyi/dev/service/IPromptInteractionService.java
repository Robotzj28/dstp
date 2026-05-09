package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.PromptFavorite;

/**
 * 提示词交互功能Service接口（收藏）
 */
public interface IPromptInteractionService {
    /** 收藏提示词 */
    Map<String, Object> favoritePrompt(String promptId, Long userId);
    /** 取消收藏提示词 */
    Map<String, Object> unfavoritePrompt(String promptId, Long userId);
    /** 检查是否已收藏 */
    boolean isPromptFavorited(String promptId, Long userId);
    /** 查询我的收藏列表 */
    List<PromptFavorite> getFavoritesByUserId(Long userId);
}