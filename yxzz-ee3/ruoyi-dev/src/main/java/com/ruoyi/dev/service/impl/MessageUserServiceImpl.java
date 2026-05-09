package com.ruoyi.dev.service.impl;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.MessageUser;
import com.ruoyi.dev.mapper.MessageUserMapper;
import com.ruoyi.dev.service.IMessageUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class MessageUserServiceImpl implements IMessageUserService {

    @Autowired
    private MessageUserMapper messageUserMapper;

    @Override
    public List<MessageUser> list(Map<String, Object> query) {
        return messageUserMapper.selectMessageUserList(query);
    }

    @Override
    public MessageUser detail(Long id) {
        return messageUserMapper.selectMessageUserById(id);
    }

    @Override
    public Long create(MessageUser messageUser) {
        Long userId = SecurityUtils.getUserId();
        String userName = SecurityUtils.getUsername();
        if (messageUser.getId() == null) {
            throw new ServiceException("ID不能为空，请传入ID");
        }
        Date now = DateUtils.getNowDate();
        messageUser.setGmtCreate(now);
        messageUser.setGmtModified(now);
        messageUser.setIsDeleted(0);
        messageUser.setCreateUserId(String.valueOf(userId));
        messageUser.setUserName(userName);
        messageUser.setUpdateUserId(String.valueOf(userId));
        messageUserMapper.insertMessageUser(messageUser);
        return messageUser.getId();
    }

    @Override
    public int update(MessageUser messageUser) {
        messageUser.setGmtModified(DateUtils.getNowDate());
        if (SecurityUtils.getUserId() != null) {
            messageUser.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        }
        return messageUserMapper.updateMessageUser(messageUser);
    }

    @Override
    public int remove(Long id) {
        return messageUserMapper.deleteMessageUserById(id);
    }

    @Override
    public int removeByIds(Long[] ids) {
        return messageUserMapper.deleteMessageUserByIds(ids);
    }

    @Override
    public List<MessageUser> myReceived(Long projectId) {
        Long currentUserId = SecurityUtils.getUserId();
        String userIdStr = currentUserId == null ? null : String.valueOf(currentUserId);
        return messageUserMapper.selectMyReceivedMessages(userIdStr, projectId);
    }

    @Override
    public int batchCreate(MessageUser messageUser) {
        List<Long> targetUserIds = messageUser.getUserIdList();
        if (targetUserIds == null || targetUserIds.isEmpty()) {
            throw new ServiceException("userIdList不能为空");
        }
        Long operatorId = SecurityUtils.getUserId();
        String operatorName = SecurityUtils.getUsername();
        Date now = DateUtils.getNowDate();
        int count = 0;
        for (Long uid : targetUserIds) {
            if (uid == null) {
                continue;
            }
            MessageUser item = new MessageUser();
            item.setProjectId(messageUser.getProjectId());
            item.setMessageId(messageUser.getMessageId());
            item.setMessageCode(messageUser.getMessageCode());
            item.setAppId(messageUser.getAppId());
            item.setContent(messageUser.getContent());
            item.setUrl(messageUser.getUrl());
            item.setUserId(String.valueOf(uid));
            item.setIsRead(0);
            item.setCreateUserId(operatorId == null ? null : String.valueOf(operatorId));
            item.setUserName(operatorName);
            item.setUpdateUserId(operatorId == null ? null : String.valueOf(operatorId));
            item.setGmtCreate(now);
            item.setGmtModified(now);
            item.setIsDeleted(0);
            count += messageUserMapper.insertMessageUser(item);
        }
        return count;
    }

    @Override
    public int markAsRead(Long id) {
        if (id == null) {
            throw new ServiceException("消息ID不能为空");
        }
        MessageUser record = messageUserMapper.selectMessageUserById(id);
        if (record == null || record.getIsDeleted() != null && record.getIsDeleted() == 1) {
            throw new ServiceException("消息不存在或已删除");
        }
        Long currentUserId = SecurityUtils.getUserId();
        String currentUserIdStr = currentUserId == null ? null : String.valueOf(currentUserId);
        if (currentUserIdStr == null || !currentUserIdStr.equals(record.getUserId())) {
            throw new ServiceException("无权操作该消息");
        }
        MessageUser update = new MessageUser();
        update.setId(id);
        update.setIsRead(1);
        update.setGmtModified(DateUtils.getNowDate());
        update.setUpdateUserId(currentUserIdStr);
        return messageUserMapper.updateMessageUser(update);
    }

    @Override
    public int countMyUnread(Long projectId) {
        Long currentUserId = SecurityUtils.getUserId();
        String userIdStr = currentUserId == null ? null : String.valueOf(currentUserId);
        if (userIdStr == null) {
            return 0;
        }
        return messageUserMapper.countMyUnreadMessages(userIdStr, projectId);
    }
}