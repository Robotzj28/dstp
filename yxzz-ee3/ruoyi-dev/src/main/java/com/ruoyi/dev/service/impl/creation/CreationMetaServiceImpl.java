package com.ruoyi.dev.service.impl.creation;

import com.ruoyi.dev.mapper.creation.CommunityArticleMapper;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.mapper.creation.CommunityCategoryMapper;
import com.ruoyi.dev.mapper.creation.CommunityTagMapper;
import com.ruoyi.dev.service.creation.ICreationMetaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CreationMetaServiceImpl implements ICreationMetaService {

    @Autowired
    private CommunityTagMapper tagMapper;

    @Autowired
    private CommunityCategoryMapper categoryMapper;

    @Autowired
    private CommunityArticleMapper articleMapper;

    /**
     * 分类列表（从数据库 community_category 读取）
     */
    @Override
    public List<String> categories() {
        List<String> names = categoryMapper.selectCategoryNames();
        return names == null ? Collections.emptyList() : names;
    }

    /**
     * 标签列表（从数据库 community_tag 读取）
     */
    @Override
    public List<Map<String, Object>> tags() {
        List<Map<String, Object>> list = tagMapper.selectTags();
        return list == null ? Collections.emptyList() : list;
    }

    /**
     * 热门标签（从数据库 community_tag 按 use_count 排序读取）
     */
    @Override
    public List<Map<String, Object>> hotTags() {
        List<Map<String, Object>> list = tagMapper.selectHotTags();
        return list == null ? Collections.emptyList() : list;
    }

    /**
     * 推荐作者（从 community_article 按发布文章量聚合）
     */
    @Override
    public List<Map<String, Object>> recommendAuthors() {
        List<Map<String, Object>> list = articleMapper.selectTopAuthors(10);
        return list == null ? Collections.emptyList() : list;
    }

    /**
     * 社区统计：从数据库聚合，不再写死
     */
    @Override
    public Map<String, Object> communityStats() {
        Long uid = null;
        try {
            uid = SecurityUtils.getUserId();
        } catch (Exception ignored) {}
        Map<String, Object> s = articleMapper.selectCommunityStats(uid);
        return s == null ? Collections.emptyMap() : s;
    }
}
