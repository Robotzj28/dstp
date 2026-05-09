package com.ruoyi.common.utils;

import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.dysmsapi.model.v20170525.SendSmsRequest;
import com.aliyuncs.dysmsapi.model.v20170525.SendSmsResponse;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.profile.DefaultProfile;
import com.aliyuncs.profile.IClientProfile;
import com.ruoyi.common.config.AliyunSmsProperties;
import com.ruoyi.common.utils.spring.SpringUtils;
import java.util.Random;


/**
 * @author sjq
 */
public class SendMessageUtil {
    
    /**
     * 获取阿里云短信配置
     */
    private static AliyunSmsProperties getSmsProperties() {
        return SpringUtils.getBean(AliyunSmsProperties.class);
    }

    /**
     * 生成4位数字随机验证码
     * @return 4位数字验证码
     */
    public static String generateRandomCode() {
        Random random = new Random();
        // 生成1000-9999之间的随机数，确保是4位数
        int code = random.nextInt(9000) + 1000;
        return String.valueOf(code);
    }

    //发短信（自动生成验证码）
    public static Boolean sendSms(String telephone) {
        // 生成4位随机验证码
        String code = generateRandomCode();
        return sendSms(telephone, code);
    }

    //发短信（带验证码参数）
    public static Boolean sendSms(String telephone, String code) {
        try {
            // 获取配置
            AliyunSmsProperties smsProperties = getSmsProperties();
            
            // 检查是否启用短信服务
            if (!smsProperties.isEnabled()) {
                System.out.println("短信服务未启用");
                return false;
            }
            
            //可自助调整超时时间
            System.setProperty("sun.net.client.defaultConnectTimeout", "10000");
            System.setProperty("sun.net.client.defaultReadTimeout", "10000");

            //初始化acsClient,暂不支持region化
            IClientProfile profile = DefaultProfile.getProfile(smsProperties.getRegionId(),
                    smsProperties.getAccessKeyId(),
                    smsProperties.getAccessKeySecret());
            try {
                DefaultProfile.addEndpoint(smsProperties.getRegionId(), smsProperties.getRegionId(), 
                        smsProperties.getProduct(), smsProperties.getDomain());
            } catch (ClientException e) {
                e.printStackTrace();
            }
            IAcsClient acsClient = new DefaultAcsClient(profile);
            //组装请求对象-具体描述见控制台-文档部分内容
            SendSmsRequest request = new SendSmsRequest();
            //必填:待发送手机号
            request.setPhoneNumbers(telephone);
            //必填:短信签名
            request.setSignName(smsProperties.getSignName());
            //必填:短信模板
            request.setTemplateCode(smsProperties.getTemplateCode());
            //可选:模板中的变量替换JSON串,如模板内容为"亲爱的${name},您的验证码为${code}"时,此处的值为
            request.setTemplateParam("{\"code\":\"" + code + "\"}");

            //hint 此处可能会抛出异常，注意catch
            SendSmsResponse sendSmsResponse = null;
            try {
                sendSmsResponse = acsClient.getAcsResponse(request);
                boolean flag = (sendSmsResponse.getCode() != null && "OK".equals(sendSmsResponse.getCode()));
                if (flag) {
                    System.out.println("短信发送成功，验证码: " + code);
                    return true;
                } else {
                    System.out.println("短信发送失败，错误码: " + sendSmsResponse.getCode() + ", 错误信息: " + sendSmsResponse.getMessage());
                }
            } catch (ClientException e) {
                System.out.println("短信发送异常: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (Exception e) {
            System.out.println("获取短信配置失败: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
/*
    public static void main(String[] args) {
        // 测试生成随机验证码
        String randomCode = generateRandomCode();
        System.out.println("生成的4位随机验证码: " + randomCode);
        
        // 测试发送短信
        Boolean result = sendSms("19907114410");
        System.out.println("短信发送结果: " + result);
    }*/

}
