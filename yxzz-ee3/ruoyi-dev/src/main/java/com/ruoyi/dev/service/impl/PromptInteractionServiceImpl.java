package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IPromptInteractionService;
import com.ruoyi.dev.domain.PromptFavorite;
import org.springframework.stereotype.Service;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.ruoyi.dev.mapper.PromptFavoriteMapper;
import com.ruoyi.common.utils.DateUtils;

/**
 * 提示词交互功能Service实现（占位实现）
 */
@Service
public class PromptInteractionServiceImpl implements IPromptInteractionService {
    @Autowired
    private PromptFavoriteMapper promptFavoriteMapper;

    @Override
    public Map<String, Object> favoritePrompt(String promptId, Long userId) {
        Map<String, Object> result = new HashMap<>();
        int exists = promptFavoriteMapper.existsFavorite(promptId, userId);
        if (exists > 0) {
            result.put("success", false);
            result.put("message", "已收藏，无需重复收藏");
            result.put("promptId", promptId);
            result.put("userId", userId);
            return result;
        }
        PromptFavorite favorite = new PromptFavorite();
        favorite.setPromptId(promptId);
        favorite.setUserId(userId);
        favorite.setFavoriteTime(DateUtils.getNowDate());
        favorite.setDelFlag("0");
        int rows = promptFavoriteMapper.insertFavorite(favorite);
        result.put("success", rows > 0);
        result.put("message", rows > 0 ? "收藏成功" : "收藏失败");
        result.put("promptId", promptId);
        result.put("userId", userId);
        return result;
    }

    @Override
    public Map<String, Object> unfavoritePrompt(String promptId, Long userId) {
        Map<String, Object> result = new HashMap<>();
        int rows = promptFavoriteMapper.deleteFavorite(promptId, userId);
        result.put("success", rows > 0);
        result.put("message", rows > 0 ? "取消收藏成功" : "取消收藏失败");
        result.put("promptId", promptId);
        result.put("userId", userId);
        return result;
    }

    @Override
    public boolean isPromptFavorited(String promptId, Long userId) {
        return promptFavoriteMapper.existsFavorite(promptId, userId) > 0;
    }

    @Override
    public List<PromptFavorite> getFavoritesByUserId(Long userId) {
        return promptFavoriteMapper.selectFavoritesByUserId(userId);
    }
}