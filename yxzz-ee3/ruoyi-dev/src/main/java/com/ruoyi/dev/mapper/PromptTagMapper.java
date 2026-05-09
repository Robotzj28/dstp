package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.PromptTag;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 提示词标签Mapper接口
 */
public interface PromptTagMapper {
    /** 根据ID查询标签 */
    PromptTag selectPromptTagById(Long id);

    /** 根据提示词ID查询标签列表 */
    List<PromptTag> selectTagsByPromptId(@Param("promptId") String promptId);

    /** 新增标签 */
    int insertPromptTag(PromptTag tag);

    /** 修改标签 */
    int updatePromptTag(PromptTag tag);

    /** 软删除标签 */
    int deletePromptTagById(Long id);

    /** 批量软删除标签 */
    int deletePromptTagByIds(Long[] ids);

    /** 根据提示词ID软删除该提示词下的所有标签 */
    int deletePromptTagByPromptId(@Param("promptId") String promptId);

    /** 批量新增标签 */
    int batchInsertPromptTags(@Param("tags") List<PromptTag> tags);
}