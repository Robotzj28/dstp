package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 分析需求关联实体
 * 用于维护需求分析与需求之间的关联关系
 */
@Data
public class AnalysisRequirementRelation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 分析ID */
    private Long analysisId;

    /** 需求ID */
    private Long requirementId;

    /** 需求名称 */
    private String requirementName;

    /** 关联类型(primary/reference) */
    private String relationType;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getAnalysisId()
    {
        return analysisId;
    }

    public void setAnalysisId(Long analysisId)
    {
        this.analysisId = analysisId;
    }

    public Long getRequirementId()
    {
        return requirementId;
    }

    public void setRequirementId(Long requirementId)
    {
        this.requirementId = requirementId;
    }

    public String getRequirementName()
    {
        return requirementName;
    }

    public void setRequirementName(String requirementName)
    {
        this.requirementName = requirementName;
    }

    public String getRelationType()
    {
        return relationType;
    }

    public void setRelationType(String relationType)
    {
        this.relationType = relationType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("analysisId", getAnalysisId())
            .append("requirementId", getRequirementId())
            .append("requirementName", getRequirementName())
            .append("relationType", getRelationType())
            .append("createTime", getCreateTime())
            .toString();
    }
}
