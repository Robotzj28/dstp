package com.ruoyi.system.domain.request;

import jakarta.validation.constraints.NotBlank;

/**
 * 设备移除请求实体
 *
 * @author ruoyi
 */
public class DeviceRemoveRequest
{
    /** 设备ID */
    @NotBlank(message = "设备ID不能为空")
    private String deviceId;

    public String getDeviceId()
    {
        return deviceId;
    }

    public void setDeviceId(String deviceId)
    {
        this.deviceId = deviceId;
    }

    @Override
    public String toString()
    {
        return "DeviceRemoveRequest{" +
                "deviceId='" + deviceId + '\'' +
                '}';
    }
}
