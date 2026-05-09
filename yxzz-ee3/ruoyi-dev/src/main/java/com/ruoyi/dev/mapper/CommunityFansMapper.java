package com.ruoyi.dev.mapper;

import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface CommunityFansMapper {
    int ensureFollowUserTable();
    int ensureFollowUserColumnTarget();
    int ensureFollowUserIndexTarget();
    int insertFollow(@Param("userId") Long userId, @Param("targetUserId") Long targetUserId);
    int deleteFollow(@Param("userId") Long userId, @Param("targetUserId") Long targetUserId);
    List<Map<String, Object>> selectFans(@Param("targetUserId") Long targetUserId, @Param("params") Map<String, Object> params);
    List<Map<String, Object>> selectFollowing(@Param("userId") Long userId, @Param("params") Map<String, Object> params);
    Map<String, Object> selectStats(@Param("userId") Long userId);
    int countNewFans(@Param("userId") Long userId);
}
