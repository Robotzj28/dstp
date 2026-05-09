package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.dev.enums.RequirementResult;
import java.util.List;

/**
 * 需求实体
 * 用于管理项目中的需求基础信息。
 */
public class Requirement extends BaseEntity {
    /** 主键ID */
    private Long id;
    /** 所属项目ID */
    private Long projectId;
    /** 需求标题 */
    private String title;
    /** 需求描述 */
    private String description;
    /** 需求来源（客户/内部/竞品等） */
    private String source;
    /** 优先级（P0-P3等） */
    private String priority;
    /** 状态（draft/in_progress/done等） */
    private String status;
    /** 分类（模块/业务域） */
    private String category;
    /** 验收标准（JSON字符串） */
    private String acceptanceCriteria; // JSON string
    /** 需求目标 */
    private String target;
    /** 处理结果（0待处理 1已采纳 2部分采纳 3已拒绝 4需补充） */
    private String result;
    /** 附件数量 */
    private Integer attachmentCount;
    /** 删除标志（0存在 2删除） */
    private String delFlag;
    /** 附件列表（用于批量维护附件信息） */
    private List<RequirementAttachment> attachments;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getAcceptanceCriteria() { return acceptanceCriteria; }
    public void setAcceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; }

    public String getTarget() { return target; }
    public void setTarget(String target) { this.target = target; }

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }

    public Integer getAttachmentCount() { return attachmentCount; }
    public void setAttachmentCount(Integer attachmentCount) { this.attachmentCount = attachmentCount; }

    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }

    public List<RequirementAttachment> getAttachments() { return attachments; }
    public void setAttachments(List<RequirementAttachment> attachments) { this.attachments = attachments; }

    /**
     * 获取处理结果枚举
     */
    public RequirementResult getResultEnum() {
        return RequirementResult.getByCode(this.result);
    }

    /**
     * 设置处理结果枚举
     */
    public void setResultEnum(RequirementResult resultEnum) {
        this.result = resultEnum != null ? resultEnum.getCode() : null;
    }

    /**
     * 获取处理结果描述
     */
    public String getResultInfo() {
        return RequirementResult.getInfoByCode(this.result);
    }
} 