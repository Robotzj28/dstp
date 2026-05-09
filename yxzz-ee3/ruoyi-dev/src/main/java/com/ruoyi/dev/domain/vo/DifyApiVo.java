package com.ruoyi.dev.domain.vo;


import java.util.Map;

/**
 * @Author: keynes
 * @CreateTime: 2024-08-06  11:32
 * @Description: TODO
 **/
public class DifyApiVo {

    private Map<String, Object> body;//请求体
    private String apiKey;
    private String url;
    private String type;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 模块
     */
    private String module;

    /**
     * 当前任务创建人
     */
    private Long userId;

    public Map<String, Object> getBody() {
        return body;
    }

    public void setBody(Map<String, Object> body) {
        this.body = body;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
