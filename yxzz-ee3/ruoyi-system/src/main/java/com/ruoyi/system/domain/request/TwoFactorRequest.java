package com.ruoyi.system.domain.request;

import jakarta.validation.constraints.NotNull;

/**
 * 两步验证请求实体
 *
 * @author ruoyi
 */
public class TwoFactorRequest
{
    /** 是否开启两步验证 */
    @NotNull(message = "两步验证状态不能为空")
    private Boolean enabled;

    public Boolean getEnabled()
    {
        return enabled;
    }

    public void setEnabled(Boolean enabled)
    {
        this.enabled = enabled;
    }

    @Override
    public String toString()
    {
        return "TwoFactorRequest{" +
                "enabled=" + enabled +
                '}';
    }
}
