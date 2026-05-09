package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.UserApiKey;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

public interface UserApiKeyMapper {
    UserApiKey selectByApiKeyHash(String apiKeyHash);
    UserApiKey selectById(Long id);
    int insertUserApiKey(UserApiKey entity);
    int updateUserApiKey(UserApiKey entity);
    int deleteUserApiKeyById(Long id);
    List<UserApiKey> selectListByUserId(Long userId);
    // 新增：根据用户ID查询唯一密钥详情
    UserApiKey selectByUserId(Long userId);
    int updateLastUsedTime(@Param("id") Long id, @Param("lastUsedTime") Date lastUsedTime);
    int updateStatus(@Param("id") Long id, @Param("status") String status);
}