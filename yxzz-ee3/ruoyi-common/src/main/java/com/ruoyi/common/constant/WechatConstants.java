package com.ruoyi.common.constant;

/**
 * 微信相关常量
 * 
 * @author ruoyi
 */
public class WechatConstants
{
    /**
     * 微信应用ID
     */
    public static final String WECHAT_APPID = "wx6cdd03c76fda2cb7";
    
    /**
     * 微信应用密钥
     */
    public static final String WECHAT_SECRET = "38cc7499917027e8fab65e1829f6d50a";
    
    /**
     * 微信OAuth2获取access_token接口URL
     */
    public static final String WECHAT_OAUTH2_ACCESS_TOKEN_URL = "https://api.weixin.qq.com/sns/oauth2/access_token";
    
    /**
     * 微信用户信息接口URL
     */
    public static final String WECHAT_USER_INFO_URL = "https://api.weixin.qq.com/sns/userinfo";
    
    /**
     * 授权类型
     */
    public static final String GRANT_TYPE_AUTHORIZATION_CODE = "authorization_code";
}
