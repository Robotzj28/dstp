package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IPromptService;
import com.ruoyi.dev.domain.Prompt;
import com.ruoyi.dev.domain.PromptTag;
import com.ruoyi.dev.mapper.PromptMapper;
import com.ruoyi.dev.mapper.PromptTagMapper;
import com.ruoyi.dev.service.IPublicPromptService;
import com.ruoyi.dev.domain.PublicPrompt;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.transaction.annotation.Transactional;

/**
 * 提示词管理Service业务层处理
 */
@Service
public class PromptServiceImpl implements IPromptService {
    private static final String DEFAULT_PROMPT_TAG_TYPE = "general";
    @Autowired
    private PromptMapper promptMapper;

    @Autowired
    private PromptTagMapper promptTagMapper;

    @Autowired
    private IPublicPromptService publicPromptService;

    @Override
    public Prompt selectPromptById(String id) {
        Prompt p = promptMapper.selectPromptById(id);
       /* if (p != null) {
            p.setTags(promptTagMapper.selectTagsByPromptId(id));
        }*/
        return p;
    }

    @Override
    public List<Prompt> selectPromptList(Map<String, Object> params) {
        return promptMapper.selectPromptList(params);
    }

    @Override
    public List<Prompt> selectFavoritePromptList(Map<String, Object> params) {
        return promptMapper.selectFavoritePromptList(params);
    }

    @Transactional
    public int insertPrompt(Prompt prompt) {
        if (prompt.getId() == null || prompt.getId().isEmpty()) {
            prompt.setId(IdUtils.fastUUID());
        }
        Date now = DateUtils.getNowDate();
        prompt.setDelFlag("0");
        prompt.setCreateTime(now);
        prompt.setUpdateTime(now);
        prompt.setCreateBy(SecurityUtils.getNickName());
        prompt.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
        prompt.setUpdateBy(SecurityUtils.getNickName());
        prompt.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        int rows = promptMapper.insertPrompt(prompt);
        /*if (rows > 0 && prompt.getTags() != null && !prompt.getTags().isEmpty()) {
            List<PromptTag> tags = new ArrayList<>();
            for (PromptTag tag : prompt.getTags()) {
                tag.setPromptId(prompt.getId());
                tag.setDelFlag("0");
                tag.setCreateBy(SecurityUtils.getNickName());
                tag.setUpdateBy(SecurityUtils.getNickName());
                tag.setCreateTime(now);
                tag.setUpdateTime(now);
                // 默认值处理：tagDesc 为空则使用 tagName，tagType 为空则使用默认类型
                if (tag.getTagDesc() == null || tag.getTagDesc().trim().isEmpty()) {
                    tag.setTagDesc(tag.getTagName());
                }
                if (tag.getTagType() == null || tag.getTagType().trim().isEmpty()) {
                    tag.setTagType(DEFAULT_PROMPT_TAG_TYPE);
                }
                tags.add(tag);
            }
            promptTagMapper.batchInsertPromptTags(tags);
        }*/
        return rows;
    }

    @Override
    @Transactional
    public int updatePrompt(Prompt prompt) {
        Date now = DateUtils.getNowDate();
        prompt.setUpdateTime(now);
        prompt.setUpdateBy(SecurityUtils.getNickName());
        prompt.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        int rows = promptMapper.updatePrompt(prompt);
        // 先软删除原有标签
        //promptTagMapper.deletePromptTagByPromptId(prompt.getId());
        // 再批量插入新标签（如果存在）
        /*if (prompt.getTags() != null && !prompt.getTags().isEmpty()) {
            List<PromptTag> tags = new ArrayList<>();
            for (PromptTag tag : prompt.getTags()) {
                tag.setPromptId(prompt.getId());
                tag.setDelFlag("0");
                tag.setCreateBy(SecurityUtils.getNickName());
                tag.setUpdateBy(SecurityUtils.getNickName());
                tag.setCreateTime(now);
                tag.setUpdateTime(now);
                // 默认值处理：tagDesc 为空则使用 tagName，tagType 为空则使用默认类型
                if (tag.getTagDesc() == null || tag.getTagDesc().trim().isEmpty()) {
                    tag.setTagDesc(tag.getTagName());
                }
                if (tag.getTagType() == null || tag.getTagType().trim().isEmpty()) {
                    tag.setTagType(DEFAULT_PROMPT_TAG_TYPE);
                }
                tags.add(tag);
            }
            promptTagMapper.batchInsertPromptTags(tags);
        }*/
        return rows;
    }

    @Override
    public int deletePromptById(String id) {
        int rows = promptMapper.deletePromptById(id);
        // 同步软删除标签
        //promptTagMapper.deletePromptTagByPromptId(id);
        return rows;
    }

    @Override
    public int deletePromptByIds(String[] ids) {
        int total = 0;
        if (ids != null) {
            for (String id : ids) {
                total += deletePromptById(id);
            }
        }
        return total;
    }

    /**
     * 批量同步公共提示词
     * @param publicIds
     * @return
     */
    @Override
    public Map<String, Object> batchCreateFromPublic(List<String> publicIds) {
        Map<String, Object> result = new HashMap<>();
        // 先批量查询，减少N次数据库往返
        List<PublicPrompt> pubs = publicPromptService.selectPublicPromptByIds(publicIds);
        int successCount = 0;
        List<String> createdIds = new ArrayList<>();
        if (pubs != null) {
            for (PublicPrompt pub : pubs) {
                if (pub == null) continue;
                Prompt p = new Prompt();
                p.setTitle(pub.getTitle());
                p.setContent(pub.getContent());
                p.setDescription(pub.getDescription());
                p.setTagsStr(pub.getTagsStr());
                if (pub.getTypeId() != null && !pub.getTypeId().trim().isEmpty()) {
                    try {
                        p.setTypeId(Long.parseLong(pub.getTypeId().trim()));
                    } catch (NumberFormatException ignore) {
                        // 单条失败继续：结束当前循环，处理下一条
                        continue;
                    }
                }
                try {
                    int r = insertPrompt(p);
                    if (r > 0) {
                        successCount++;
                        createdIds.add(p.getId());
                    }
                } catch (Exception e) {
                    // 单条失败继续：结束当前循环，处理下一条
                    continue;
                }
            }
        }
        result.put("requestedCount", publicIds.size());
        result.put("successCount", successCount);
        result.put("createdPromptIds", createdIds);
        return result;
    }
}