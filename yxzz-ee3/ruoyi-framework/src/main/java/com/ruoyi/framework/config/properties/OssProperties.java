package com.ruoyi.framework.config.properties;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import com.ruoyi.common.utils.StringUtils;

/**
 * 阿里云 OSS 配置属性
 */
@Configuration
@ConfigurationProperties(prefix = "aliyun.oss")
public class OssProperties
{
    /**
     * 是否开启 OSS 功能
     */
    private boolean enabled = false;

    /**
     * 服务 endpoint，示例：oss-cn-hangzhou.aliyuncs.com
     */
    private String endpoint;

    /**
     * 访问密钥 ID
     */
    private String accessKeyId;

    /**
     * 访问密钥 Secret
     */
    private String accessKeySecret;

    /**
     * Bucket 名称
     */
    private String bucketName;

    /**
     * 自定义访问域名，可选
     */
    private String customDomain;

    /**
     * 对象名称前缀，可选
     */
    private String prefix;

    /**
     * 预览地址有效期
     */
    private Duration previewExpire = Duration.ofMinutes(15);

    public boolean isEnabled()
    {
        return enabled;
    }

    public void setEnabled(boolean enabled)
    {
        this.enabled = enabled;
    }

    public String getEndpoint()
    {
        return StringUtils.trim(endpoint);
    }

    public void setEndpoint(String endpoint)
    {
        this.endpoint = endpoint;
    }

    public String getAccessKeyId()
    {
        return StringUtils.trim(accessKeyId);
    }

    public void setAccessKeyId(String accessKeyId)
    {
        this.accessKeyId = accessKeyId;
    }

    public String getAccessKeySecret()
    {
        return StringUtils.trim(accessKeySecret);
    }

    public void setAccessKeySecret(String accessKeySecret)
    {
        this.accessKeySecret = accessKeySecret;
    }

    public String getBucketName()
    {
        return StringUtils.trim(bucketName);
    }

    public void setBucketName(String bucketName)
    {
        this.bucketName = bucketName;
    }

    public String getCustomDomain()
    {
        return StringUtils.trim(customDomain);
    }

    public void setCustomDomain(String customDomain)
    {
        this.customDomain = customDomain;
    }

    public String getPrefix()
    {
        return prefix;
    }

    public void setPrefix(String prefix)
    {
        this.prefix = prefix;
    }

    public Duration getPreviewExpire()
    {
        return previewExpire;
    }

    public void setPreviewExpire(Duration previewExpire)
    {
        if (previewExpire != null)
        {
            this.previewExpire = previewExpire;
        }
    }

    public String getNormalizedPrefix()
    {
        if (StringUtils.isEmpty(prefix))
        {
            return "";
        }
        return StringUtils.strip(prefix, "/");
    }
}

