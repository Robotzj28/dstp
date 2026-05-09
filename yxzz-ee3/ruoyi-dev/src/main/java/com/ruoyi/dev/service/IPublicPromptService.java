package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.PublicPrompt;
import java.util.List;
import java.util.Map;

/**
 * 公共提示词管理Service接口
 */
public interface IPublicPromptService {
    /** 根据ID查询提示词 */
    PublicPrompt selectPublicPromptById(String id);

    /** 根据查询参数获取提示词列表（支持关键词、类型筛选） */
    List<PublicPrompt> selectPublicPromptList(Map<String, Object> params);

    /** 根据ID查询提示词 */
    List<PublicPrompt> selectPublicPromptByIds(List<String> ids);

    /** 新增提示词 */
    int insertPublicPrompt(PublicPrompt prompt);

    /** 修改提示词 */
    int updatePublicPrompt(PublicPrompt prompt);

    /** 删除提示词 */
    int deletePublicPromptById(String id);
}