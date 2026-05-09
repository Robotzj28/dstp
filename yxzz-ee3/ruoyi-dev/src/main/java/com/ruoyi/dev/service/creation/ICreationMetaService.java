package com.ruoyi.dev.service.creation;

import java.util.List;
import java.util.Map;

/**
 * 创作中心元数据服务（分类、标签、推荐作者、社区统计）
 */
public interface ICreationMetaService {

    List<String> categories();

    List<Map<String, Object>> tags();

    List<Map<String, Object>> hotTags();

    List<Map<String, Object>> recommendAuthors();

    Map<String, Object> communityStats();
}