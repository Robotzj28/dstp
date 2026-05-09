package com.ruoyi.dev.domain.vo;

import java.io.Serializable;

/**
 * 异步调用 Dify 的任务模型
 */
public class DifyHistoryTask implements Serializable {
    private static final long serialVersionUID = 1L;

    private String taskId;

    /** 原始请求 */
    private DifyApiVo request;

    /**
     * 类型
     */
    private String type;

    /**
     * 会话ID
     */
    private String conversationId;

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public DifyApiVo getRequest() {
        return request;
    }

    public void setRequest(DifyApiVo request) {
        this.request = request;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getConversationId() {
        return conversationId;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }
}