package com.ruoyi.common.service;

/**
 * 短信服务接口
 * 
 * @author ruoyi
 */
public interface SmsService 
{
    /**
     * 发送短信
     * 
     * @param phoneNumber 手机号
     * @param content 短信内容
     * @return 发送结果
     */
    boolean sendSms(String phoneNumber, String content);
    
    /**
     * 发送项目分享短信
     * 
     * @param phoneNumber 手机号
     * @param projectName 项目名称
     * @param shareMessage 分享消息
     * @param shareUrl 分享链接
     * @return 发送结果
     */
    boolean sendProjectShareSms(String phoneNumber, String projectName, String shareMessage, String shareUrl);
} 