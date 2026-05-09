package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.Prompt;
import com.ruoyi.dev.domain.PromptFavorite;
import com.ruoyi.dev.service.IPromptInteractionService;
import com.ruoyi.dev.service.IPromptService;

/**
 * 提示词交互功能Controller（收藏）
 */
@RestController
@RequestMapping("/api/prompts/interactions")
public class PromptInteractionController extends BaseController {

    @Autowired
    private IPromptInteractionService promptInteractionService;

    @Autowired
    private IPromptService promptService;

    /** 收藏提示词 */
    @Log(title = "提示词收藏", businessType = BusinessType.INSERT)
    @PostMapping("/favorite")
    public AjaxResult favoritePrompt(@RequestParam String promptId) {
        try {
            Long userId = SecurityUtils.getUserId();
            Map<String, Object> result = promptInteractionService.favoritePrompt(promptId, userId);
            if ((Boolean) result.get("success")) {
                return AjaxResult.success(result.get("message"));
            } else {
                return AjaxResult.error((String) result.get("message"));
            }
        } catch (Exception e) {
            logger.error("收藏提示词失败", e);
            return AjaxResult.error("收藏提示词失败：" + e.getMessage());
        }
    }

    /** 取消收藏提示词 */
    @Log(title = "取消收藏提示词", businessType = BusinessType.DELETE)
    @PreAuthorize("@ss.hasPermi('dev:prompt:favorite')")
    @PostMapping("/unfavorite")
    public AjaxResult unfavoritePrompt(@RequestParam String promptId) {
        try {
            Long userId = SecurityUtils.getUserId();
            Map<String, Object> result = promptInteractionService.unfavoritePrompt(promptId, userId);
            if ((Boolean) result.get("success")) {
                return AjaxResult.success(result.get("message"));
            } else {
                return AjaxResult.error((String) result.get("message"));
            }
        } catch (Exception e) {
            logger.error("取消收藏提示词失败", e);
            return AjaxResult.error("取消收藏提示词失败：" + e.getMessage());
        }
    }

    /** 查询我的收藏提示词列表 */
    @PreAuthorize("@ss.hasPermi('dev:prompt:favorite')")
    @GetMapping("/favorites")
    public TableDataInfo getFavoritesList(@RequestParam Map<String, Object> params) {
        try {
            Long userId = SecurityUtils.getUserId();
            startPage();
            params.put("userId", userId);
            List<Prompt> list = promptService.selectFavoritePromptList(params);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("查询收藏提示词列表失败", e);
            return getDataTable(null);
        }
    }
}