package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;

public interface ICommunityFansService {
    Map<String, Object> getStats();
    List<Map<String, Object>> listFans(Map<String, Object> query);
    List<Map<String, Object>> listFollowing(Map<String, Object> query);
    void followUser(Long targetUserId);
    void unfollowUser(Long targetUserId);
}
