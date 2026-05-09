package com.ruoyi.dev.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 意见反馈对象 feedback_info
 * 
 * @author ruoyi
 */
public class FeedbackInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 反馈用户ID */
    @Excel(name = "反馈用户ID")
    private Long userId;

    /** 问题类型（bug/feature/other） */
    @Excel(name = "问题类型", readConverterExp = "bug=BUG反馈,feature=功能建议,other=其他问题")
    private String type;

    /** 反馈标题 */
    @Excel(name = "反馈标题")
    private String title;

    /** 问题描述 */
    @Excel(name = "问题描述")
    private String content;

    /** 附件URL列表（JSON格式存储多个图片URL） */
    @Excel(name = "附件URL列表")
    private String attachmentUrls;

    /** 处理状态（0待处理 1已处理 2已忽略） */
    @Excel(name = "处理状态", readConverterExp = "0=待处理,1=已处理,2=已忽略")
    private String status;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public FeedbackInfo() {
    }

    public FeedbackInfo(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAttachmentUrls() {
        return attachmentUrls;
    }

    public void setAttachmentUrls(String attachmentUrls) {
        this.attachmentUrls = attachmentUrls;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("type", getType())
            .append("title", getTitle())
            .append("content", getContent())
            .append("attachmentUrls", getAttachmentUrls())
            .append("status", getStatus())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}