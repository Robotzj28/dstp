package com.ruoyi.dev.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.dev.domain.MessageInfo;
import com.ruoyi.dev.mapper.MessageInfoMapper;
import com.ruoyi.dev.service.IMessageInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class MessageInfoServiceImpl implements IMessageInfoService {

    @Autowired
    private MessageInfoMapper messageInfoMapper;

    @Override
    public List<MessageInfo> list(Map<String, Object> query) {
        return messageInfoMapper.selectMessageInfoList(query);
    }

    @Override
    public MessageInfo detail(Long id) {
        return messageInfoMapper.selectMessageInfoById(id);
    }

    @Override
    public Long create(MessageInfo messageInfo) {
        // 要求外部传入ID（该表未启用自增），避免DB主键缺失
        if (messageInfo.getId() == null) {
            throw new ServiceException("ID不能为空，请传入ID");
        }
        // 审计与默认值
        Date now = DateUtils.getNowDate();
        messageInfo.setGmtCreate(now);
        messageInfo.setGmtModified(now);
        if (messageInfo.getIsDeleted() == null) {
            messageInfo.setIsDeleted(0);
        }
        if (SecurityUtils.getUserId() != null) {
            messageInfo.setCreateUserId(String.valueOf(SecurityUtils.getUserId()));
            messageInfo.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        }

        messageInfoMapper.insertMessageInfo(messageInfo);
        return messageInfo.getId();
    }

    @Override
    public int update(MessageInfo messageInfo) {
        messageInfo.setGmtModified(DateUtils.getNowDate());
        if (SecurityUtils.getUserId() != null) {
            messageInfo.setUpdateUserId(String.valueOf(SecurityUtils.getUserId()));
        }
        return messageInfoMapper.updateMessageInfo(messageInfo);
    }

    @Override
    public int remove(Long id) {
        return messageInfoMapper.deleteMessageInfoById(id);
    }

    @Override
    public int removeByIds(Long[] ids) {
        return messageInfoMapper.deleteMessageInfoByIds(ids);
    }
}