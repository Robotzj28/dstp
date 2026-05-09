package com.ruoyi.system.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.Date;

/**
 * 用户 API Key 对象 user_api_keys
 */
public class UserApiKey extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 用户ID
     */
    @Excel(name = "用户ID")
    private Long userId;

    /**
     * API Key 哈希（BCrypt）
     */
    @JsonIgnore
    private String apiKeyHash;

    /**
     * 备注名称（便于区分不同密钥）
     */
    @Excel(name = "备注名称")
    private String name;

    /**
     * 状态：0=正常，1=禁用
     */
    @Excel(name = "状态")
    private String status;

    /**
     * 过期时间（可选）
     */
    @Excel(name = "过期时间")
    private Date expireTime;

    /**
     * 最近使用时间（由系统在鉴权时更新）
     */
    @Excel(name = "最近使用时间")
    private Date lastUsedTime;

    /**
     * IP白名单（逗号分隔或CIDR，简单存储）
     */
    @Excel(name = "IP白名单")
    private String ipWhitelist;

    /**
     * 权限范围（scope），业务自定义
     */
    @Excel(name = "权限范围")
    private String scope;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getApiKeyHash() {
        return apiKeyHash;
    }

    public void setApiKeyHash(String apiKeyHash) {
        this.apiKeyHash = apiKeyHash;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getExpireTime() {
        return expireTime;
    }

    public void setExpireTime(Date expireTime) {
        this.expireTime = expireTime;
    }

    public Date getLastUsedTime() {
        return lastUsedTime;
    }

    public void setLastUsedTime(Date lastUsedTime) {
        this.lastUsedTime = lastUsedTime;
    }

    public String getIpWhitelist() {
        return ipWhitelist;
    }

    public void setIpWhitelist(String ipWhitelist) {
        this.ipWhitelist = ipWhitelist;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    @Override
    public String toString() {
        return "UserApiKey{" +
                "id=" + id +
                ", userId=" + userId +
                ", apiKeyHash='[PROTECTED]'" +
                ", name='" + name + '\'' +
                ", status='" + status + '\'' +
                ", expireTime=" + expireTime +
                ", lastUsedTime=" + lastUsedTime +
                ", ipWhitelist='" + ipWhitelist + '\'' +
                ", scope='" + scope + '\'' +
                '}';
    }

}