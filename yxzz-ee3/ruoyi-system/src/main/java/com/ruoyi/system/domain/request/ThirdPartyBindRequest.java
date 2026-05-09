package com.ruoyi.system.domain.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * 第三方账号绑定请求实体
 *
 * @author ruoyi
 */
public class ThirdPartyBindRequest
{
    /** 第三方账号类型 */
    @NotBlank(message = "账号类型不能为空")
    @Pattern(regexp = "^(wechat|qq|weibo|alipay)$", message = "账号类型必须是wechat、qq、weibo或alipay")
    private String accountType;

    /** 第三方授权码 */
    @NotBlank(message = "授权码不能为空")
    private String authCode;

    public String getAccountType()
    {
        return accountType;
    }

    public void setAccountType(String accountType)
    {
        this.accountType = accountType;
    }

    public String getAuthCode()
    {
        return authCode;
    }

    public void setAuthCode(String authCode)
    {
        this.authCode = authCode;
    }

    @Override
    public String toString()
    {
        return "ThirdPartyBindRequest{" +
                "accountType='" + accountType + '\'' +
                ", authCode='[PROTECTED]'" +
                '}';
    }
}
