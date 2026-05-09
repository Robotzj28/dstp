package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import java.util.List;

/**
 * 需求分析实体
 * 用于记录、评审项目需求分析内容与关联信息。
 */

public class RequirementAnalysis extends BaseEntity {
    /** 主键ID */
    private Long id;
    /** 所属项目ID */
    private Long projectId;
    /** 分析标题 */
    private String title;
    /** 分析内容（Markdown/富文本） */
    private String content;
    /** 版本号 */
    private String version;
    /** 状态（draft/reviewed/approved/rejected） */
    private String status;
    /** 评审人ID */
    private Long reviewerId;
    /** 评审结论 */
    private String reviewResult;
    /** 评审意见 */
    private String reviewComments;
    /** 评审时间 */
    private java.util.Date reviewTime;
    /** 关联的需求ID列表（JSON字符串） */
    private String relatedRequirementIds; // JSON string
    /** 附件数量 */
    private Integer attachmentCount;
    /** 删除标志（0存在 2删除） */
    private String delFlag;
    /** 附件列表（用于批量维护附件信息） */
    private List<RequirementAnalysisAttachment> attachments;
    
    /** 关联的需求关系列表（非数据库字段，用于返回关联信息） */
    private List<AnalysisRequirementRelation> relatedRequirements;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Long getReviewerId() { return reviewerId; }
    public void setReviewerId(Long reviewerId) { this.reviewerId = reviewerId; }

    public String getReviewResult() { return reviewResult; }
    public void setReviewResult(String reviewResult) { this.reviewResult = reviewResult; }

    public String getReviewComments() { return reviewComments; }
    public void setReviewComments(String reviewComments) { this.reviewComments = reviewComments; }

    public java.util.Date getReviewTime() { return reviewTime; }
    public void setReviewTime(java.util.Date reviewTime) { this.reviewTime = reviewTime; }

    public String getRelatedRequirementIds() { return relatedRequirementIds; }
    public void setRelatedRequirementIds(String relatedRequirementIds) { this.relatedRequirementIds = relatedRequirementIds; }

    public Integer getAttachmentCount() { return attachmentCount; }
    public void setAttachmentCount(Integer attachmentCount) { this.attachmentCount = attachmentCount; }

    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }

    public List<RequirementAnalysisAttachment> getAttachments() { return attachments; }
    public void setAttachments(List<RequirementAnalysisAttachment> attachments) { this.attachments = attachments; }
    
    public List<AnalysisRequirementRelation> getRelatedRequirements() { return relatedRequirements; }
    public void setRelatedRequirements(List<AnalysisRequirementRelation> relatedRequirements) { this.relatedRequirements = relatedRequirements; }
} 