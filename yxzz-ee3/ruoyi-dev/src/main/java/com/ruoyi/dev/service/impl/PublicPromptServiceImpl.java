package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IPublicPromptService;
import com.ruoyi.dev.domain.PublicPrompt;
import com.ruoyi.dev.mapper.PublicPromptMapper;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.transaction.annotation.Transactional;

/**
 * 公共提示词管理Service业务层处理
 */
@Service
public class PublicPromptServiceImpl implements IPublicPromptService {

    @Autowired
    private PublicPromptMapper publicPromptMapper;

    @Override
    public PublicPrompt selectPublicPromptById(String id) {
        return publicPromptMapper.selectPublicPromptById(id);
    }

    @Override
    public List<PublicPrompt> selectPublicPromptByIds(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }
        return publicPromptMapper.selectPublicPromptByIds(ids);
    }

    @Override
    public List<PublicPrompt> selectPublicPromptList(Map<String, Object> params) {
        return publicPromptMapper.selectPublicPromptList(params);
    }

    @Override
    @Transactional
    public int insertPublicPrompt(PublicPrompt prompt) {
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
        // 移除对 updateUserId 的赋值，依据需求只保留 createUserId
        // 原：prompt.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        return publicPromptMapper.insertPublicPrompt(prompt);
    }

    @Override
    @Transactional
    public int updatePublicPrompt(PublicPrompt prompt) {
        Date now = DateUtils.getNowDate();
        prompt.setUpdateTime(now);
        prompt.setUpdateBy(SecurityUtils.getNickName());
        // 移除对 updateUserId 的赋值，依据需求只保留 createUserId
        // 原：prompt.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        return publicPromptMapper.updatePublicPrompt(prompt);
    }

    @Override
    public int deletePublicPromptById(String id) {
        return publicPromptMapper.deletePublicPromptById(id);
    }
}