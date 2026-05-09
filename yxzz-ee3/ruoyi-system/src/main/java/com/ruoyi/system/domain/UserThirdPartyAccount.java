package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户第三方账号绑定对象 user_third_party_accounts
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public class UserThirdPartyAccount extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 绑定ID */
    private Long id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 第三方账号类型(wechat/qq/weibo/alipay) */
    @Excel(name = "第三方账号类型", readConverterExp = "wechat=微信,qq=QQ,weibo=微博,alipay=支付宝")
    private String accountType;

    /** 第三方账号ID */
    @Excel(name = "第三方账号ID")
    private String thirdPartyId;

    /** 第三方用户名 */
    @Excel(name = "第三方用户名")
    private String username;

    /** 第三方头像 */
    @Excel(name = "第三方头像")
    private String avatar;

    /** 绑定时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "绑定时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date bindTime;

    /** 绑定状态(0:已解绑 1:已绑定) */
    @Excel(name = "绑定状态", readConverterExp = "0=已解绑,1=已绑定")
    private Integer status;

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

    public void setAccountType(String accountType) 
    {
        this.accountType = accountType;
    }

    public String getAccountType() 
    {
        return accountType;
    }

    public void setThirdPartyId(String thirdPartyId) 
    {
        this.thirdPartyId = thirdPartyId;
    }

    public String getThirdPartyId() 
    {
        return thirdPartyId;
    }

    public void setUsername(String username) 
    {
        this.username = username;
    }

    public String getUsername() 
    {
        return username;
    }

    public void setAvatar(String avatar) 
    {
        this.avatar = avatar;
    }

    public String getAvatar() 
    {
        return avatar;
    }

    public void setBindTime(Date bindTime) 
    {
        this.bindTime = bindTime;
    }

    public Date getBindTime() 
    {
        return bindTime;
    }

    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return "UserThirdPartyAccount{" +
                "id=" + id +
                ", userId=" + userId +
                ", accountType='" + accountType + '\'' +
                ", thirdPartyId='" + thirdPartyId + '\'' +
                ", username='" + username + '\'' +
                ", avatar='" + avatar + '\'' +
                ", bindTime=" + bindTime +
                ", status=" + status +
                '}';
    }
}
