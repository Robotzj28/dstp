package com.ruoyi.dev.domain.dto;

import com.ruoyi.dev.domain.Requirement;
import java.util.List;

/**
 * 批量创建需求请求参数
 * 
 * @author ruoyi
 */
public class BatchCreateRequest {
    
    /** 项目ID */
    private Long projectId;
    
    /** 需求列表 */
    private List<Requirement> requirements;
    
    public BatchCreateRequest() {}
    
    public BatchCreateRequest(Long projectId, List<Requirement> requirements) {
        this.projectId = projectId;
        this.requirements = requirements;
    }
    
    public Long getProjectId() {
        return projectId;
    }
    
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }
    
    public List<Requirement> getRequirements() {
        return requirements;
    }
    
    public void setRequirements(List<Requirement> requirements) {
        this.requirements = requirements;
    }
}
