package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.PublicPrompt;
import java.util.List;
import java.util.Map;

/**
 * 公共提示词Mapper接口
 */
public interface PublicPromptMapper {
    /** 根据ID查询提示词（详情，包含完整content） */
    PublicPrompt selectPublicPromptById(String id);

    /** 查询提示词列表（返回基本信息，不包含完整content；包含contentPreview） */
    List<PublicPrompt> selectPublicPromptList(Map<String, Object> params);

    /** 新增提示词 */
    int insertPublicPrompt(PublicPrompt prompt);

    /** 修改提示词 */
    int updatePublicPrompt(PublicPrompt prompt);

    /** 删除提示词 */
    int deletePublicPromptById(String id);

    List<PublicPrompt> selectPublicPromptByIds(List<String> ids);
}