package com.ruoyi.system.service.impl;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.UserApiKey;
import com.ruoyi.system.mapper.UserApiKeyMapper;
import com.ruoyi.system.service.IUserApiKeyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Date;
import java.util.List;

@Service
public class UserApiKeyServiceImpl implements IUserApiKeyService {

    @Autowired
    private UserApiKeyMapper userApiKeyMapper;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public UserApiKey authenticate(String rawApiKey) {
        if (rawApiKey == null || rawApiKey.isEmpty()) {
            return null;
        }
        int dotIdx = rawApiKey.indexOf('.');
        if (dotIdx > 0 && dotIdx < rawApiKey.length() - 1) {
            try {
                Long id = Long.parseLong(rawApiKey.substring(0, dotIdx));
                String secret = rawApiKey.substring(dotIdx + 1);
                UserApiKey byId = userApiKeyMapper.selectById(id);
                if (byId != null && byId.getApiKeyHash() != null) {
                    if (passwordEncoder.matches(secret, byId.getApiKeyHash())) {
                        return byId;
                    }
                    return null;
                }
            } catch (NumberFormatException ignore) {
                // fall through to hash equals
            }
        }
        UserApiKey byHash = userApiKeyMapper.selectByApiKeyHash(rawApiKey);
        if (byHash != null) {
            return byHash;
        }
        return null;
    }

    @Override
    public String createApiKey(Long userId, String name, String remark) {
        if (userId == null) throw new ServiceException("userId不能为空");
        String secret = generateSecret();
        String hash = passwordEncoder.encode(secret);
        UserApiKey entity = new UserApiKey();
        entity.setUserId(userId);
        entity.setApiKeyHash(hash);
        entity.setName(name);
        entity.setStatus("0"); // 默认启用
        entity.setRemark(remark);
        int rows = userApiKeyMapper.insertUserApiKey(entity);
        if (rows <= 0 || entity.getId() == null) {
            throw new ServiceException("创建API Key失败");
        }
        return entity.getId() + "." + secret;
    }

    @Override
    public List<UserApiKey> listMyApiKeys(Long userId) {
        if (userId == null) throw new ServiceException("userId不能为空");
        return userApiKeyMapper.selectListByUserId(userId);
    }

    @Override
    public int updateApiKey(UserApiKey toUpdate) {
        if (toUpdate == null || toUpdate.getId() == null) throw new ServiceException("id不能为空");
        // 避免误更新hash，除非轮换
        toUpdate.setApiKeyHash(null);
        // 规范状态值
        if (StringUtils.isNotEmpty(toUpdate.getStatus())) {
            if (!"0".equals(toUpdate.getStatus()) && !"1".equals(toUpdate.getStatus())) {
                throw new ServiceException("状态仅支持0或1");
            }
        }
        return userApiKeyMapper.updateUserApiKey(toUpdate);
    }

    @Override
    public int disableApiKey(Long id) {
        if (id == null) throw new ServiceException("id不能为空");
        return userApiKeyMapper.updateStatus(id, "1");
    }

    @Override
    public int deleteApiKey(Long id) {
        if (id == null) throw new ServiceException("id不能为空");
        return userApiKeyMapper.deleteUserApiKeyById(id);
    }

    @Override
    public String rotateApiKey(Long id) {
        if (id == null) throw new ServiceException("id不能为空");
        UserApiKey existing = userApiKeyMapper.selectById(id);
        if (existing == null) {
            throw new ServiceException("密钥不存在");
        }
        String secret = generateSecret();
        String hash = passwordEncoder.encode(secret);
        UserApiKey patch = new UserApiKey();
        patch.setId(id);
        patch.setApiKeyHash(hash);
        patch.setStatus("0"); // 轮换后默认启用
        int rows = userApiKeyMapper.updateUserApiKey(patch);
        if (rows <= 0) {
            throw new ServiceException("轮换失败");
        }
        return id + "." + secret;
    }

    @Override
    public int touchLastUsed(Long id, Date lastUsedTime) {
        if (id == null) throw new ServiceException("id不能为空");
        if (lastUsedTime == null) lastUsedTime = new Date();
        return userApiKeyMapper.updateLastUsedTime(id, lastUsedTime);
    }

    private String generateSecret() {
        byte[] bytes = new byte[24];
        SecureRandom rnd = new SecureRandom();
        rnd.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    @Override
    public UserApiKey getByUserId(Long userId) {
        return userApiKeyMapper.selectByUserId(userId);
    }
}