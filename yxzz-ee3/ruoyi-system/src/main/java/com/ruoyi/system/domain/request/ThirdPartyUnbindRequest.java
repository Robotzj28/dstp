package com.ruoyi.system.domain.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * 第三方账号解绑请求实体
 *
 * @author ruoyi
 */
public class ThirdPartyUnbindRequest
{
    /** 第三方账号类型 */
    @NotBlank(message = "账号类型不能为空")
    @Pattern(regexp = "^(wechat|qq|weibo|alipay)$", message = "账号类型必须是wechat、qq、weibo或alipay")
    private String accountType;

    public String getAccountType()
    {
        return accountType;
    }

    public void setAccountType(String accountType)
    {
        this.accountType = accountType;
    }

    @Override
    public String toString()
    {
        return "ThirdPartyUnbindRequest{" +
                "accountType='" + accountType + '\'' +
                '}';
    }
}
