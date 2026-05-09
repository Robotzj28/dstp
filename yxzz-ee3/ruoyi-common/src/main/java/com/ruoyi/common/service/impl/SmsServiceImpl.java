package com.ruoyi.common.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.service.SmsService;
import com.ruoyi.common.config.AliyunSmsConfig;



/**
 * 短信服务实现类
 * 
 * @author ruoyi
 */
@Service
public class SmsServiceImpl implements SmsService
{
    private static final Logger log = LoggerFactory.getLogger(SmsServiceImpl.class);
    
    @Autowired
    private AliyunSmsConfig aliyunSmsConfig;
    
    /**
     * 发送短信
     * 
     * @param phoneNumber 手机号
     * @param content 短信内容
     * @return 发送结果
     */
    @Override
    public boolean sendSms(String phoneNumber, String content)
    {
        /*try
        {
            // 检查是否启用阿里云短信服务
            if (!aliyunSmsConfig.isEnabled()) 
            {
                log.info("阿里云短信服务未启用，模拟发送短信到: {}, 内容: {}", phoneNumber, content);
                return true;
            }
            
            // 创建阿里云短信客户端
            IAcsClient client = createSmsClient();
            
            // 构建发送短信请求
            SendSmsRequest sendSmsRequest = new SendSmsRequest();
            sendSmsRequest.setPhoneNumbers(phoneNumber);
            sendSmsRequest.setSignName(aliyunSmsConfig.getSignName());
            sendSmsRequest.setTemplateCode(aliyunSmsConfig.getTemplateCode());
            // 模板参数，根据您的短信模板设置相应的参数
            // 例如：如果模板是"您的验证码是${code}"，则参数应该是{"code":"123456"}
            sendSmsRequest.setTemplateParam("{\"code\":\"" + content + "\"}");
            
            // 发送短信
            SendSmsResponse response = client.getAcsResponse(sendSmsRequest);
            
            // 检查发送结果
            if ("OK".equals(response.getCode())) 
            {
                log.info("阿里云短信发送成功, 手机号: {}, 内容: {}, RequestId: {}", 
                    phoneNumber, content, response.getRequestId());
                return true;
            } 
            else 
            {
                log.error("阿里云短信发送失败, 手机号: {}, 错误代码: {}, 错误信息: {}", 
                    phoneNumber, response.getCode(), response.getMessage());
                return false;
            }
        } 
        catch (Exception e) 
        {
            log.error("发送短信异常, 手机号: {}, 错误: {}", phoneNumber, e.getMessage(), e);
            return false;
        }*/

        return true;
    }
    
    /**
     * 创建阿里云短信客户端
     * 
     * @return 短信客户端
     * @throws Exception 创建异常
     */
   /* private IAcsClient createSmsClient() throws Exception
    {
        // 设置鉴权参数，初始化客户端
        DefaultProfile profile = DefaultProfile.getProfile("cn-hangzhou", 
            aliyunSmsConfig.getAccessKeyId(), aliyunSmsConfig.getAccessKeySecret());
        
        return new DefaultAcsClient(profile);
    }*/
    
    /**
     * 发送带自定义模板参数的短信
     * 
     * @param phoneNumber 手机号
     * @param templateParam 模板参数JSON字符串
     * @return 发送结果
     */
   /* public boolean sendSmsWithTemplateParam(String phoneNumber, String templateParam)
    {
        try 
        {
            // 检查是否启用阿里云短信服务
            if (!aliyunSmsConfig.isEnabled()) 
            {
                log.info("阿里云短信服务未启用，模拟发送短信到: {}, 模板参数: {}", phoneNumber, templateParam);
                return true;
            }

            // 创建阿里云短信客户端
            IAcsClient client = createSmsClient();
            
            // 构建发送短信请求
            SendSmsRequest sendSmsRequest = new SendSmsRequest();
            sendSmsRequest.setPhoneNumbers(phoneNumber);
            sendSmsRequest.setSignName(aliyunSmsConfig.getSignName());
            sendSmsRequest.setTemplateCode(aliyunSmsConfig.getTemplateCode());
            sendSmsRequest.setTemplateParam(templateParam);
            
            // 发送短信
            SendSmsResponse response = client.getAcsResponse(sendSmsRequest);
            
            // 检查发送结果
            if ("OK".equals(response.getCode())) 
            {
                log.info("阿里云短信发送成功, 手机号: {}, 模板参数: {}, RequestId: {}", 
                    phoneNumber, templateParam, response.getRequestId());
                return true;
            } 
            else 
            {
                log.error("阿里云短信发送失败, 手机号: {}, 错误代码: {}, 错误信息: {}", 
                    phoneNumber, response.getCode(), response.getMessage());
                return false;
            }
        } 
        catch (Exception e) 
        {
            log.error("发送短信异常, 手机号: {}, 错误: {}", phoneNumber, e.getMessage(), e);
            return false;
        }
    }*/

    /**
     * 发送项目分享短信
     * 
     * @param phoneNumber 手机号
     * @param projectName 项目名称
     * @param shareMessage 分享消息
     * @param shareUrl 分享链接
     * @return 发送结果
     */
    @Override
    public boolean sendProjectShareSms(String phoneNumber, String projectName, String shareMessage, String shareUrl)
    {
        String content = String.format(
            "您收到一个项目分享邀请！\n项目：%s\n分享消息：%s\n点击链接查看：%s\n【项目管理平台】", 
            projectName, shareMessage, shareUrl
        );
        
        return sendSms(phoneNumber, content);
    }
}