package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.MessageInfo;

import java.util.List;
import java.util.Map;

public interface IMessageInfoService {

    /** 列表查询（支持条件） */
    List<MessageInfo> list(Map<String, Object> query);

    /** 详情 */
    MessageInfo detail(Long id);

    /** 新增，返回ID */
    Long create(MessageInfo messageInfo);

    /** 更新 */
    int update(MessageInfo messageInfo);

    /** 删除（软删除） */
    int remove(Long id);

    /** 批量删除（软删除） */
    int removeByIds(Long[] ids);
}