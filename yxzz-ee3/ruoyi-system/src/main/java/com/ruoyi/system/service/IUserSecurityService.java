package com.ruoyi.system.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.system.domain.UserLoginDevice;
import com.ruoyi.system.domain.UserThirdPartyAccount;

/**
 * 用户账号安全Service接口
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public interface IUserSecurityService 
{
    /**
     * 获取安全概览
     * 
     * @param userId 用户ID
     * @return 安全概览信息
     */
    public Map<String, Object> getSecurityOverview(Long userId);

    /**
     * 修改密码
     * 
     * @param userId 用户ID
     * @param currentPassword 当前密码
     * @param newPassword 新密码
     * @return 修改结果
     */
    public boolean updatePassword(Long userId, String currentPassword, String newPassword);

    /**
     * 获取两步验证状态
     * 
     * @param userId 用户ID
     * @return 两步验证状态
     */
    public Map<String, Object> getTwoFactorStatus(Long userId);

    /**
     * 更新两步验证状态
     * 
     * @param userId 用户ID
     * @param enabled 是否开启
     * @return 更新结果
     */
    public boolean updateTwoFactor(Long userId, Boolean enabled);

    /**
     * 获取登录设备列表
     * 
     * @param userId 用户ID
     * @return 登录设备列表
     */
    public List<UserLoginDevice> getLoginDevices(Long userId);

    /**
     * 移除登录设备
     * 
     * @param userId 用户ID
     * @param deviceId 设备ID
     * @return 移除结果
     */
    public boolean removeDevice(Long userId, String deviceId);

    /**
     * 移除所有其他设备
     * 
     * @param userId 用户ID
     * @return 移除的设备数量
     */
    public int removeAllOtherDevices(Long userId);

    /**
     * 获取第三方账号绑定列表
     * 
     * @param userId 用户ID
     * @return 第三方账号绑定列表
     */
    public List<UserThirdPartyAccount> getThirdPartyAccounts(Long userId);

    /**
     * 绑定第三方账号
     * 
     * @param userId 用户ID
     * @param accountType 账号类型
     * @param authCode 授权码
     * @return 绑定结果
     */
    public boolean bindThirdPartyAccount(Long userId, String accountType, String authCode);

    /**
     * 解绑第三方账号
     * 
     * @param userId 用户ID
     * @param accountType 账号类型
     * @return 解绑结果
     */
    public boolean unbindThirdPartyAccount(Long userId, String accountType);

    /**
     * 计算安全评分
     * 
     * @param userId 用户ID
     * @return 安全评分
     */
    public int calculateSecurityScore(Long userId);
}
