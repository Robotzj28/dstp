package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.MessageUser;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface MessageUserMapper {

    MessageUser selectMessageUserById(Long id);

    List<MessageUser> selectMessageUserList(Map<String, Object> query);

    int insertMessageUser(MessageUser messageUser);

    int updateMessageUser(MessageUser messageUser);

    int deleteMessageUserById(Long id);

    int deleteMessageUserByIds(@Param("ids") Long[] ids);

    List<MessageUser> selectMyReceivedMessages(@Param("userId") String userId, @Param("projectId") Long projectId);

    // 新增：统计当前用户未读消息数量（可选按项目过滤）
    int countMyUnreadMessages(@Param("userId") String userId, @Param("projectId") Long projectId);
}