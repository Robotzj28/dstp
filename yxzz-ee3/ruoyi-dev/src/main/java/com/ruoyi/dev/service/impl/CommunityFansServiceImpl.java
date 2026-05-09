package com.ruoyi.dev.service.impl;

import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.mapper.CommunityFansMapper;
import com.ruoyi.dev.service.ICommunityFansService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CommunityFansServiceImpl implements ICommunityFansService {

    @Autowired(required = false)
    private CommunityFansMapper fansMapper;

    @Override
    public Map<String, Object> getStats() {
        Long uid = SecurityUtils.getUserId();
        if (uid == null || uid <= 0) throw new IllegalStateException("用户未登录或登录状态无效");
        if (fansMapper == null) return defaultStats();
        try { fansMapper.ensureFollowUserTable(); } catch (Exception ignore) {}
        try { fansMapper.ensureFollowUserColumnTarget(); } catch (Exception ignore) {}
        try { fansMapper.ensureFollowUserIndexTarget(); } catch (Exception ignore) {}
        Map<String, Object> base = fansMapper.selectStats(uid);
        int newFans = valueOfInt(fansMapper.countNewFans(uid));
        Map<String, Object> s = new HashMap<>();
        s.put("totalFans", valueOfInt(base.get("totalFans")));
        s.put("totalFansGrowth", 0);
        s.put("monthlyNew", newFans);
        s.put("monthlyNewGrowth", 0);
        s.put("interactions", 0);
        s.put("interactionsGrowth", 0);
        s.put("totalLikes", 0);
        s.put("totalLikesGrowth", 0);
        return s;
    }

    @Override
    public List<Map<String, Object>> listFans(Map<String, Object> query) {
        Long uid = SecurityUtils.getUserId();
        if (uid == null || uid <= 0) throw new IllegalStateException("用户未登录或登录状态无效");
        if (fansMapper == null) return Collections.emptyList();
        try { fansMapper.ensureFollowUserTable(); } catch (Exception ignore) {}
        try { fansMapper.ensureFollowUserColumnTarget(); } catch (Exception ignore) {}
        try { fansMapper.ensureFollowUserIndexTarget(); } catch (Exception ignore) {}
        List<Map<String, Object>> rows = fansMapper.selectFans(uid, query);
        return normalize(rows, true);
    }

    @Override
    public List<Map<String, Object>> listFollowing(Map<String, Object> query) {
        Long uid = SecurityUtils.getUserId();
        if (uid == null || uid <= 0) throw new IllegalStateException("用户未登录或登录状态无效");
        if (fansMapper == null) return Collections.emptyList();
        try { fansMapper.ensureFollowUserTable(); } catch (Exception ignore) {}
        try { fansMapper.ensureFollowUserColumnTarget(); } catch (Exception ignore) {}
        try { fansMapper.ensureFollowUserIndexTarget(); } catch (Exception ignore) {}
        List<Map<String, Object>> rows = fansMapper.selectFollowing(uid, query);
        return normalize(rows, false);
    }

    @Override
    public void followUser(Long targetUserId) {
        Long uid = SecurityUtils.getUserId();
        if (uid == null || uid <= 0) throw new IllegalStateException("用户未登录或登录状态无效");
        if (Objects.equals(uid, targetUserId)) throw new IllegalArgumentException("不能关注自己");
        if (fansMapper == null) throw new IllegalStateException("数据访问层未初始化");
        try { fansMapper.ensureFollowUserTable(); } catch (Exception ignore) {}
        try { fansMapper.ensureFollowUserColumnTarget(); } catch (Exception ignore) {}
        try { fansMapper.ensureFollowUserIndexTarget(); } catch (Exception ignore) {}
        fansMapper.insertFollow(uid, targetUserId);
    }

    @Override
    public void unfollowUser(Long targetUserId) {
        Long uid = SecurityUtils.getUserId();
        if (uid == null || uid <= 0) throw new IllegalStateException("用户未登录或登录状态无效");
        if (fansMapper == null) throw new IllegalStateException("数据访问层未初始化");
        try { fansMapper.ensureFollowUserTable(); } catch (Exception ignore) {}
        fansMapper.deleteFollow(uid, targetUserId);
    }

    private List<Map<String, Object>> normalize(List<Map<String, Object>> rows, boolean asFans) {
        List<Map<String, Object>> list = new ArrayList<>();
        for (Map<String, Object> r : rows) {
            Map<String, Object> m = new HashMap<>();
            m.put("id", r.get("id"));
            m.put("name", r.get("name"));
            m.put("avatar", r.get("avatar"));
            m.put("profession", "");
            m.put("company", "");
            m.put("followDuration", "");
            m.put("interactions", 0);
            m.put("likes", 0);
            m.put("comments", 0);
            m.put("status", asFans ? "active" : "mutual");
            m.put("isFollowing", !asFans);
            m.put("followTime", r.get("followTime"));
            m.put("field", "");
            list.add(m);
        }
        return list;
    }

    private Map<String, Object> defaultStats() {
        Map<String, Object> s = new HashMap<>();
        s.put("totalFans", 0);
        s.put("totalFansGrowth", 0);
        s.put("monthlyNew", 0);
        s.put("monthlyNewGrowth", 0);
        s.put("interactions", 0);
        s.put("interactionsGrowth", 0);
        s.put("totalLikes", 0);
        s.put("totalLikesGrowth", 0);
        return s;
    }

    private int valueOfInt(Object o) {
        try { return o == null ? 0 : Integer.parseInt(String.valueOf(o)); } catch (Exception e) { return 0; }
    }
}
