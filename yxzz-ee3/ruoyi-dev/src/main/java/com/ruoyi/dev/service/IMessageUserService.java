package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.MessageUser;

import java.util.List;
import java.util.Map;

public interface IMessageUserService {

    List<MessageUser> list(Map<String, Object> query);

    MessageUser detail(Long id);

    Long create(MessageUser messageUser);

    int update(MessageUser messageUser);

    int remove(Long id);

    int removeByIds(Long[] ids);

    // 查询当前用户收到的消息（可选按项目过滤）
    List<MessageUser> myReceived(Long projectId);

    // 批量新增（根据 userIdList 批量发送消息）
    int batchCreate(MessageUser messageUser);

    // 将消息标记为已读
    int markAsRead(Long id);

    // 统计当前用户未读消息数量（可选按项目过滤）
    int countMyUnread(Long projectId);
}