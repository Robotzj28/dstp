package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.Prompt;
import java.util.List;
import java.util.Map;

/**
 * 提示词Mapper接口
 */
public interface PromptMapper {
    /** 根据ID查询提示词 */
    Prompt selectPromptById(String id);

    /** 根据查询参数获取提示词列表（支持关键词、类型筛选） */
    List<Prompt> selectPromptList(Map<String, Object> params);

    /** 查询我的收藏提示词列表（支持关键词、类型筛选） */
    List<Prompt> selectFavoritePromptList(Map<String, Object> params);

    /** 新增提示词 */
    int insertPrompt(Prompt prompt);

    /** 修改提示词 */
    int updatePrompt(Prompt prompt);

    /** 软删除提示词 */
    int deletePromptById(String id);

    /** 批量软删除提示词 */
    int deletePromptByIds(String[] ids);
}