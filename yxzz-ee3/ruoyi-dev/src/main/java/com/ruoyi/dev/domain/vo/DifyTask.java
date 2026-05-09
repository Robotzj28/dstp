package com.ruoyi.dev.domain.vo;

import java.io.Serializable;

/**
 * 异步调用 Dify 的任务模型
 */
public class DifyTask implements Serializable {
    private static final long serialVersionUID = 1L;

    private String taskId;
    /** queued, processing, success, failed */
    private String status;
    /** 原始请求 */
    private DifyApiVo request;
    /** 成功结果（Dify返回的响应体） */
    private Object result;
    /** 错误描述（失败时） */
    private String error;

    private Long createTime;
    private Long startTime;
    private Long endTime;
    private String type;

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public DifyApiVo getRequest() {
        return request;
    }

    public void setRequest(DifyApiVo request) {
        this.request = request;
    }

    public Object getResult() {
        return result;
    }

    public void setResult(Object result) {
        this.result = result;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public Long getStartTime() {
        return startTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }

    public Long getEndTime() {
        return endTime;
    }

    public void setEndTime(Long endTime) {
        this.endTime = endTime;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}