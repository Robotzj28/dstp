package com.ruoyi.system.service;

import com.ruoyi.system.domain.UserApiKey;

import java.util.Date;
import java.util.List;

public interface IUserApiKeyService {
    /**
     * 通过明文API Key校验并返回记录。
     * 支持两种格式：
     * 1) 纯密钥（直接与hash相等，仅用于演示，不推荐生产使用）
     * 2) "id.secret"，按id查找后BCrypt匹配secret（推荐）
     * 此处仅进行BCrypt匹配，不做状态/有效期/IP白名单/scope/限流校验。
     */
    UserApiKey authenticate(String rawApiKey);

    // 创建密钥（返回一次性明文 id.secret）
    String createApiKey(Long userId, String name, String remark);

    // 查询我的密钥列表
    List<UserApiKey> listMyApiKeys(Long userId);

    // 查询我的密钥列表（兼容历史）；一个用户只有一个key时推荐使用此方法
    UserApiKey getByUserId(Long userId);

    // 更新密钥（名称、状态、过期时间、IP白名单、scope、备注）
    int updateApiKey(UserApiKey toUpdate);

    // 禁用/删除密钥（建议禁用优于删除）
    int disableApiKey(Long id);
    int deleteApiKey(Long id);

    // 轮换密钥（返回新的 id.secret）
    String rotateApiKey(Long id);

    // 更新最近使用时间
    int touchLastUsed(Long id, Date lastUsedTime);
}