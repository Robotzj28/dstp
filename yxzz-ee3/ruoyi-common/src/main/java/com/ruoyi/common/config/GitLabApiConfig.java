package com.ruoyi.common.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @Author: keynes
 * @CreateTime: 2024-03-27  14:28
 * @Description: TODO
 **/

@ConfigurationProperties(prefix = "gitlab")
public class GitLabApiConfig {

    private String server;

    private String accessToken;

    private String loginname;

    private String password;


    public String getServer() {
        return server;
    }

    public void setServer(String server) {
        this.server = server;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getLoginname() {
        return loginname;
    }

    public void setLoginname(String loginname) {
        this.loginname = loginname;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
