package com.ruoyi.dev.domain.dto;

import java.util.List;

/**
 * 批量创建需求响应结果
 * 
 * @author ruoyi
 */
public class BatchCreateResponse {
    
    /** 是否成功 */
    private Boolean success;
    
    /** 消息 */
    private String message;
    
    /** 成功创建的需求ID列表 */
    private List<Long> createdIds;
    
    /** 创建成功的数量 */
    private Integer successCount;
    
    /** 总数量 */
    private Integer totalCount;
    
    /** 失败的需求信息 */
    private List<String> failedItems;
    
    public BatchCreateResponse() {}
    
    public BatchCreateResponse(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }
    
    public BatchCreateResponse(Boolean success, String message, List<Long> createdIds, 
                              Integer successCount, Integer totalCount, List<String> failedItems) {
        this.success = success;
        this.message = message;
        this.createdIds = createdIds;
        this.successCount = successCount;
        this.totalCount = totalCount;
        this.failedItems = failedItems;
    }
    
    public Boolean getSuccess() {
        return success;
    }
    
    public void setSuccess(Boolean success) {
        this.success = success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public List<Long> getCreatedIds() {
        return createdIds;
    }
    
    public void setCreatedIds(List<Long> createdIds) {
        this.createdIds = createdIds;
    }
    
    public Integer getSuccessCount() {
        return successCount;
    }
    
    public void setSuccessCount(Integer successCount) {
        this.successCount = successCount;
    }
    
    public Integer getTotalCount() {
        return totalCount;
    }
    
    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }
    
    public List<String> getFailedItems() {
        return failedItems;
    }
    
    public void setFailedItems(List<String> failedItems) {
        this.failedItems = failedItems;
    }
}
