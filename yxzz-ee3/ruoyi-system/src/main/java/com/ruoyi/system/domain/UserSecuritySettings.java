package com.ruoyi.system.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户安全设置对象 user_security_settings
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public class UserSecuritySettings extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 设置ID */
    private Long id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 两步验证开启状态(0:关闭 1:开启) */
    @Excel(name = "两步验证开启状态", readConverterExp = "0=关闭,1=开启")
    private Integer twoFactorEnabled;

    /** 两步验证密钥 */
    private String twoFactorSecret;

    /** 密码更新提醒(0:关闭 1:开启) */
    @Excel(name = "密码更新提醒", readConverterExp = "0=关闭,1=开启")
    private Integer passwordUpdateRemind;

    /** 异地登录提醒(0:关闭 1:开启) */
    @Excel(name = "异地登录提醒", readConverterExp = "0=关闭,1=开启")
    private Integer loginAlert;

    /** 安全问题1 */
    private String securityQuestion1;

    /** 安全答案1 */
    private String securityAnswer1;

    /** 安全问题2 */
    private String securityQuestion2;

    /** 安全答案2 */
    private String securityAnswer2;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setTwoFactorEnabled(Integer twoFactorEnabled) 
    {
        this.twoFactorEnabled = twoFactorEnabled;
    }

    public Integer getTwoFactorEnabled() 
    {
        return twoFactorEnabled;
    }

    public void setTwoFactorSecret(String twoFactorSecret) 
    {
        this.twoFactorSecret = twoFactorSecret;
    }

    public String getTwoFactorSecret() 
    {
        return twoFactorSecret;
    }

    public void setPasswordUpdateRemind(Integer passwordUpdateRemind) 
    {
        this.passwordUpdateRemind = passwordUpdateRemind;
    }

    public Integer getPasswordUpdateRemind() 
    {
        return passwordUpdateRemind;
    }

    public void setLoginAlert(Integer loginAlert) 
    {
        this.loginAlert = loginAlert;
    }

    public Integer getLoginAlert() 
    {
        return loginAlert;
    }

    public void setSecurityQuestion1(String securityQuestion1) 
    {
        this.securityQuestion1 = securityQuestion1;
    }

    public String getSecurityQuestion1() 
    {
        return securityQuestion1;
    }

    public void setSecurityAnswer1(String securityAnswer1) 
    {
        this.securityAnswer1 = securityAnswer1;
    }

    public String getSecurityAnswer1() 
    {
        return securityAnswer1;
    }

    public void setSecurityQuestion2(String securityQuestion2) 
    {
        this.securityQuestion2 = securityQuestion2;
    }

    public String getSecurityQuestion2() 
    {
        return securityQuestion2;
    }

    public void setSecurityAnswer2(String securityAnswer2) 
    {
        this.securityAnswer2 = securityAnswer2;
    }

    public String getSecurityAnswer2() 
    {
        return securityAnswer2;
    }

    @Override
    public String toString() {
        return "UserSecuritySettings{" +
                "id=" + id +
                ", userId=" + userId +
                ", twoFactorEnabled=" + twoFactorEnabled +
                ", twoFactorSecret='[PROTECTED]'" +
                ", passwordUpdateRemind=" + passwordUpdateRemind +
                ", loginAlert=" + loginAlert +
                ", securityQuestion1='" + securityQuestion1 + '\'' +
                ", securityAnswer1='[PROTECTED]'" +
                ", securityQuestion2='" + securityQuestion2 + '\'' +
                ", securityAnswer2='[PROTECTED]'" +
                '}';
    }
}
