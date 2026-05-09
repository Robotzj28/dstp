package com.ruoyi.dev.mapper.creation;

import java.util.List;
import java.util.Map;

/**
 * 社区标签Mapper接口
 */
public interface CommunityTagMapper {
    List<Map<String, Object>> selectTags();

    List<Map<String, Object>> selectHotTags();
}