package com.ruoyi.system.service.impl;

import java.util.ArrayList;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ruoyi.system.domain.UserLoginDevice;
import com.ruoyi.system.domain.UserSecuritySettings;
import com.ruoyi.system.domain.UserThirdPartyAccount;
import com.ruoyi.system.mapper.UserLoginDeviceMapper;
import com.ruoyi.system.mapper.UserSecuritySettingsMapper;
import com.ruoyi.system.mapper.UserThirdPartyAccountMapper;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.IUserSecurityService;

/**
 * 用户账号安全Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
@Service
public class UserSecurityServiceImpl implements IUserSecurityService 
{
    @Autowired
    private ISysUserService userService;
    
    private static final Logger logger = LoggerFactory.getLogger(UserSecurityServiceImpl.class);
    
    @Autowired
    private UserSecuritySettingsMapper userSecuritySettingsMapper;
    
    @Autowired
    private UserLoginDeviceMapper userLoginDeviceMapper;
    
    @Autowired
    private UserThirdPartyAccountMapper userThirdPartyAccountMapper;

    /**
     * 获取安全概览
     */
    @Override
    public Map<String, Object> getSecurityOverview(Long userId)
    {
        Map<String, Object> overview = new HashMap<>();
        overview.put("userId", userId);
        
        // 计算安全评分
        int securityScore = calculateSecurityScore(userId);
        overview.put("securityScore", securityScore);
        
        // 生成安全建议
        List<Map<String, Object>> tips = generateSecurityTips(userId, securityScore);
        overview.put("tips", tips);
        
        return overview;
    }

    /**
     * 修改密码
     */
    @Override
    @Transactional
    public boolean updatePassword(Long userId, String currentPassword, String newPassword)
    {
        SysUser user = userService.selectUserById(userId);
        if (user == null)
        {
            throw new ServiceException("用户不存在");
        }
        
        // 验证当前密码
        if (!SecurityUtils.matchesPassword(currentPassword, user.getPassword()))
        {
            throw new ServiceException("当前密码错误");
        }
        
        // 验证新密码与当前密码不同
        if (SecurityUtils.matchesPassword(newPassword, user.getPassword()))
        {
            throw new ServiceException("新密码不能与旧密码相同");
        }
        
        // 加密新密码并更新
        String encryptedPassword = SecurityUtils.encryptPassword(newPassword);
        user.setPassword(encryptedPassword);
        user.setPwdUpdateDate(DateUtils.getNowDate());
        
        return userService.updateUser(user) > 0;
    }

    /**
     * 获取两步验证状态
     */
    @Override
    public Map<String, Object> getTwoFactorStatus(Long userId)
    {
        Map<String, Object> status = new HashMap<>();
        status.put("userId", userId);
        
        UserSecuritySettings settings = userSecuritySettingsMapper.selectByUserId(userId);
        if (settings != null && settings.getTwoFactorEnabled() != null && settings.getTwoFactorEnabled() == 1)
        {
            status.put("enabled", true);
            status.put("setupTime", settings.getCreateTime());
        }
        else
        {
            status.put("enabled", false);
            status.put("setupTime", null);
        }
        
        return status;
    }

    /**
     * 更新两步验证状态
     */
    @Override
    @Transactional
    public boolean updateTwoFactor(Long userId, Boolean enabled)
    {
        UserSecuritySettings settings = userSecuritySettingsMapper.selectByUserId(userId);
        
        if (settings == null)
        {
            // 创建新的安全设置记录
            settings = new UserSecuritySettings();
            settings.setUserId(userId);
            settings.setTwoFactorEnabled(enabled ? 1 : 0);
            settings.setPasswordUpdateRemind(1); // 默认开启密码更新提醒
            settings.setLoginAlert(1); // 默认开启登录提醒
            settings.setCreateTime(DateUtils.getNowDate());
            settings.setUpdateTime(DateUtils.getNowDate());
            
            return userSecuritySettingsMapper.insertUserSecuritySettings(settings) > 0;
        }
        else
        {
            // 更新现有记录
            settings.setTwoFactorEnabled(enabled ? 1 : 0);
            settings.setUpdateTime(DateUtils.getNowDate());
            
            return userSecuritySettingsMapper.updateUserSecuritySettings(settings) > 0;
        }
    }

    /**
     * 获取登录设备列表
     */
    @Override
    public List<UserLoginDevice> getLoginDevices(Long userId)
    {
        return userLoginDeviceMapper.selectUserLoginDeviceList(userId);
    }

    /**
     * 移除登录设备
     */
    @Override
    @Transactional
    public boolean removeDevice(Long userId, String deviceId)
    {
        UserLoginDevice device = userLoginDeviceMapper.selectByUserIdAndDeviceId(userId, deviceId);
        if (device == null)
        {
            throw new ServiceException("设备不存在");
        }
        
        // 不能移除当前设备
        if (device.getIsCurrent() != null && device.getIsCurrent() == 1)
        {
            throw new ServiceException("无法移除当前设备");
        }
        
        // TODO: 实现强制下线逻辑，清除该设备的token
        
        return userLoginDeviceMapper.deleteUserLoginDeviceById(device.getId()) > 0;
    }

    /**
     * 移除所有其他设备
     */
    @Override
    @Transactional
    public int removeAllOtherDevices(Long userId)
    {
        // TODO: 实现强制下线逻辑，清除其他设备的token
        
        return userLoginDeviceMapper.deleteOtherDevices(userId);
    }

    /**
     * 获取第三方账号绑定列表
     */
    @Override
    public List<UserThirdPartyAccount> getThirdPartyAccounts(Long userId)
    {
        List<UserThirdPartyAccount> accounts = userThirdPartyAccountMapper.selectByUserId(userId);
        
        // 补充未绑定的账号类型
        List<UserThirdPartyAccount> result = new ArrayList<>();
        String[] accountTypes = {"wechat", "qq", "weibo", "alipay"};
        String[] accountNames = {"微信", "QQ", "微博", "支付宝"};
        
        for (int i = 0; i < accountTypes.length; i++)
        {
            String type = accountTypes[i];
            
            UserThirdPartyAccount account = accounts.stream()
                    .filter(a -> type.equals(a.getAccountType()) && a.getStatus() == 1)
                    .findFirst()
                    .orElse(null);
            
            if (account == null)
            {
                // 未绑定的账号
                account = new UserThirdPartyAccount();
                account.setAccountType(type);
                account.setUsername("");
                account.setStatus(0);
                account.setBindTime(null);
            }
            
            result.add(account);
        }
        
        return result;
    }

    /**
     * 绑定第三方账号
     */
    @Override
    @Transactional
    public boolean bindThirdPartyAccount(Long userId, String accountType, String authCode)
    {
        // TODO: 验证授权码，获取第三方账号信息
        // 这里需要调用相应的第三方API来验证授权码
        
        // 检查该账号类型是否已绑定
        UserThirdPartyAccount existingAccount = userThirdPartyAccountMapper.selectByUserIdAndType(userId, accountType);
        if (existingAccount != null && existingAccount.getStatus() == 1)
        {
            throw new ServiceException("该类型账号已绑定");
        }
        
        // 模拟第三方账号信息
        String thirdPartyId = "mock_" + accountType + "_" + System.currentTimeMillis();
        String username = "mock_user_" + accountType;
        
        UserThirdPartyAccount account = new UserThirdPartyAccount();
        account.setUserId(userId);
        account.setAccountType(accountType);
        account.setThirdPartyId(thirdPartyId);
        account.setUsername(username);
        account.setBindTime(DateUtils.getNowDate());
        account.setStatus(1);
        account.setCreateTime(DateUtils.getNowDate());
        account.setUpdateTime(DateUtils.getNowDate());
        
        if (existingAccount != null)
        {
            // 更新已有记录
            account.setId(existingAccount.getId());
            return userThirdPartyAccountMapper.updateUserThirdPartyAccount(account) > 0;
        }
        else
        {
            // 插入新记录
            return userThirdPartyAccountMapper.insertUserThirdPartyAccount(account) > 0;
        }
    }

    /**
     * 解绑第三方账号
     */
    @Override
    @Transactional
    public boolean unbindThirdPartyAccount(Long userId, String accountType)
    {
        UserThirdPartyAccount account = userThirdPartyAccountMapper.selectByUserIdAndType(userId, accountType);
        if (account == null || account.getStatus() == 0)
        {
            throw new ServiceException("该第三方账号未绑定");
        }
        
        // 标记为已解绑
        account.setStatus(0);
        account.setUpdateTime(DateUtils.getNowDate());
        
        return userThirdPartyAccountMapper.updateUserThirdPartyAccount(account) > 0;
    }

    /**
     * 计算安全评分
     */
    @Override
    public int calculateSecurityScore(Long userId)
    {
        int score = 60; // 基础分数
        
        try
        {
            SysUser user = userService.selectUserById(userId);
            if (user == null)
            {
                return score;
            }
            
            // 密码强度评分（最多20分）
            if (StringUtils.isNotEmpty(user.getPassword()))
            {
                score += evaluatePasswordStrength(user.getPassword());
            }
            
            // 两步验证评分（20分）
            UserSecuritySettings settings = userSecuritySettingsMapper.selectByUserId(userId);
            if (settings != null && settings.getTwoFactorEnabled() != null && settings.getTwoFactorEnabled() == 1)
            {
                score += 20;
            }
            
            // 绑定信息完整性评分（最多15分）
            score += evaluateBindingCompleteness(user);
            
            // 登录异常检测评分（最多-25分）
            score -= evaluateLoginAnomalies(userId);
            
            // 定期活跃度评分（最多10分）
            score += evaluateActivity(user);
            
        }
        catch (Exception e)
        {
            // 计算异常时返回基础分数
            logger.error("计算安全评分异常", e);
        }
        
        // 确保分数在0-100范围内
        return Math.max(0, Math.min(100, score));
    }

    /**
     * 评估密码强度
     */
    private int evaluatePasswordStrength(String password)
    {
        // 这里应该对加密后的密码进行强度评估
        // 由于密码已加密，这里返回固定分数
        return 15; // 假设密码强度良好
    }

    /**
     * 评估绑定信息完整性
     */
    private int evaluateBindingCompleteness(SysUser user)
    {
        int score = 0;
        
        // 手机号绑定（7分）
        if (StringUtils.isNotEmpty(user.getPhonenumber()))
        {
            score += 7;
        }
        
        // 邮箱绑定（8分）
        if (StringUtils.isNotEmpty(user.getEmail()))
        {
            score += 8;
        }
        
        return score;
    }

    /**
     * 评估登录异常
     */
    private int evaluateLoginAnomalies(Long userId)
    {
        // TODO: 实现登录异常检测逻辑
        // 检查最近的登录记录，是否有异常登录
        return 0;
    }

    /**
     * 评估活跃度
     */
    private int evaluateActivity(SysUser user)
    {
        // TODO: 实现活跃度评估逻辑
        // 根据最后登录时间等判断活跃度
        return 5;
    }

    /**
     * 生成安全建议
     */
    private List<Map<String, Object>> generateSecurityTips(Long userId, int securityScore)
    {
        List<Map<String, Object>> tips = new ArrayList<>();
        
        try
        {
            SysUser user = userService.selectUserById(userId);
            UserSecuritySettings settings = userSecuritySettingsMapper.selectByUserId(userId);
            
            // 基础安全建议
            addTip(tips, 1, "设置强密码", "completed");
            
            // 两步验证建议
            boolean twoFactorEnabled = settings != null && settings.getTwoFactorEnabled() != null && settings.getTwoFactorEnabled() == 1;
            addTip(tips, 2, "开启两步验证", twoFactorEnabled ? "completed" : "pending");
            
            // 绑定信息建议
            boolean hasPhone = StringUtils.isNotEmpty(user.getPhonenumber());
            boolean hasEmail = StringUtils.isNotEmpty(user.getEmail());
            addTip(tips, 3, "绑定手机和邮箱", (hasPhone && hasEmail) ? "completed" : "pending");
            
            // 登录记录检查建议
            addTip(tips, 4, "定期检查登录记录", "pending");
            
        }
        catch (Exception e)
        {
            logger.error("生成安全建议异常", e);
        }
        
        return tips;
    }

    /**
     * 添加安全建议
     */
    private void addTip(List<Map<String, Object>> tips, int id, String text, String status)
    {
        Map<String, Object> tip = new HashMap<>();
        tip.put("id", id);
        tip.put("text", text);
        tip.put("status", status);
        tips.add(tip);
    }
}
