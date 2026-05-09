package com.ruoyi.dev.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 项目统计表 project_statistics
 * 
 * @author ruoyi
 */
public class ProjectStatistics extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @Excel(name = "统计ID", cellType = ColumnType.NUMERIC)
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID", cellType = ColumnType.NUMERIC)
    private Long projectId;

    /** 成员数量 */
    @Excel(name = "成员数量", cellType = ColumnType.NUMERIC)
    private Integer memberCount;

    /** 文档数量 */
    @Excel(name = "文档数量", cellType = ColumnType.NUMERIC)
    private Integer documentCount;

    /** 分享次数 */
    @Excel(name = "分享次数", cellType = ColumnType.NUMERIC)
    private Integer shareCount;

    /** 关注次数 */
    @Excel(name = "关注次数", cellType = ColumnType.NUMERIC)
    private Integer followCount;

    /** 查看次数 */
    @Excel(name = "查看次数", cellType = ColumnType.NUMERIC)
    private Integer viewCount;

    /** 最后活动时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最后活动时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date lastActivityTime;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 创建者用户ID */
    private String createUserId;

    /** 更新者用户ID */
    private String updateUserId;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getProjectId()
    {
        return projectId;
    }

    public void setProjectId(Long projectId)
    {
        this.projectId = projectId;
    }

    public Integer getMemberCount()
    {
        return memberCount;
    }

    public void setMemberCount(Integer memberCount)
    {
        this.memberCount = memberCount;
    }

    public Integer getDocumentCount()
    {
        return documentCount;
    }

    public void setDocumentCount(Integer documentCount)
    {
        this.documentCount = documentCount;
    }

    public Integer getShareCount()
    {
        return shareCount;
    }

    public void setShareCount(Integer shareCount)
    {
        this.shareCount = shareCount;
    }

    public Integer getFollowCount()
    {
        return followCount;
    }

    public void setFollowCount(Integer followCount)
    {
        this.followCount = followCount;
    }

    public Integer getViewCount()
    {
        return viewCount;
    }

    public void setViewCount(Integer viewCount)
    {
        this.viewCount = viewCount;
    }

    public Date getLastActivityTime()
    {
        return lastActivityTime;
    }

    public void setLastActivityTime(Date lastActivityTime)
    {
        this.lastActivityTime = lastActivityTime;
    }

    public String getDelFlag()
    {
        return delFlag;
    }

    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    public String getCreateUserId()
    {
        return createUserId;
    }

    public void setCreateUserId(String createUserId)
    {
        this.createUserId = createUserId;
    }

    public String getUpdateUserId()
    {
        return updateUserId;
    }

    public void setUpdateUserId(String updateUserId)
    {
        this.updateUserId = updateUserId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("memberCount", getMemberCount())
            .append("documentCount", getDocumentCount())
            .append("shareCount", getShareCount())
            .append("followCount", getFollowCount())
            .append("viewCount", getViewCount())
            .append("lastActivityTime", getLastActivityTime())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createUserId", getCreateUserId())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateUserId", getUpdateUserId())
            .append("updateTime", getUpdateTime())
            .toString();
    }
} 