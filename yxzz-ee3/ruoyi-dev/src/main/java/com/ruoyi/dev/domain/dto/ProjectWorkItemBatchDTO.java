package com.ruoyi.dev.domain.dto;

import com.ruoyi.dev.domain.ProjectWorkItem;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * 批量新增工作项DTO
 *
 * @author yxzz
 */
@Data
public class ProjectWorkItemBatchDTO {
    
    /** 立项申请ID */
    @NotNull(message = "立项申请ID不能为空")
    private Long applicationId;
    
    /** 工作项列表 */
    @NotEmpty(message = "工作项列表不能为空")
    private List<ProjectWorkItem> workItems;
}