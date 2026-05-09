package com.ruoyi.framework.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.Assert;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.ClientBuilderConfiguration;
import com.ruoyi.framework.config.properties.OssProperties;
import com.aliyun.oss.common.comm.Protocol;

/**
 * 阿里云 OSS 客户端配置
 */
@Configuration
@ConditionalOnProperty(prefix = "aliyun.oss", name = "enabled", havingValue = "true")
public class AliyunOssConfig
{
    @Bean(destroyMethod = "shutdown")
    public OSS ossClient(OssProperties properties)
    {
        Assert.hasText(properties.getEndpoint(), "aliyun.oss.endpoint must not be empty");
        Assert.hasText(properties.getAccessKeyId(), "aliyun.oss.access-key-id must not be empty");
        Assert.hasText(properties.getAccessKeySecret(), "aliyun.oss.access-key-secret must not be empty");
        Assert.hasText(properties.getBucketName(), "aliyun.oss.bucket-name must not be empty");
        
        // 配置客户端参数
        ClientBuilderConfiguration conf = new ClientBuilderConfiguration();
        
        // 连接超时时间设置为10秒
        conf.setConnectionTimeout(10000);
        
        // 读取超时时间设置为3600秒（1小时），支持大文件上传
        conf.setSocketTimeout(3600000);
        
        // 最大重试次数
        conf.setMaxErrorRetry(5);
        
        // 禁用CNAME
        conf.setSupportCname(false);
        
        // 强制使用 HTTPS，避免在 HTTPS 页面上加载 HTTP 资源被浏览器阻止
        conf.setProtocol(Protocol.HTTPS);
        
        // 创建OSS客户端时传入配置
        return new OSSClientBuilder().build(properties.getEndpoint(), 
                properties.getAccessKeyId(), 
                properties.getAccessKeySecret(), 
                conf);
    }
}

