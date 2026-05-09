package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.MessageInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface MessageInfoMapper {

    MessageInfo selectMessageInfoById(Long id);

    List<MessageInfo> selectMessageInfoList(Map<String, Object> query);

    int insertMessageInfo(MessageInfo messageInfo);

    int updateMessageInfo(MessageInfo messageInfo);

    int deleteMessageInfoById(Long id);

    int deleteMessageInfoByIds(@Param("ids") Long[] ids);
}