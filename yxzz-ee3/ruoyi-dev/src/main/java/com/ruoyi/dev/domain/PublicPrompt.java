package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import java.util.Date;

/**
 * 公共提示词实体
 * 对应表 public_prompts
 */
public class PublicPrompt extends BaseEntity {
    /** 主键ID */
    private String id;
    /** 标题 */
    private String title;
    /** 描述 */
    private String description;
    /** 标签字符串（逗号分隔） */
    private String tagsStr;
    /** 提示词内容 */
    private String content;
    /** 相关链接URL */
    private String url;
    /** 类型（字典表ID） */
    private String typeId;
    /** 创建者用户ID */
    private String createUserId;
    /** 创建时间 */
    private Date createTime;
    /** 更新时间 */
    private Date updateTime;
    /** 备注 */
    private String remark;
    /** 删除标志（0代表存在 1代表删除） */
    private String delFlag;

    /** 列表使用：内容预览（前100-200字） */
    private String contentPreview;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTagsStr() { return tagsStr; }
    public void setTagsStr(String tagsStr) { this.tagsStr = tagsStr; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getTypeId() { return typeId; }
    public void setTypeId(String typeId) { this.typeId = typeId; }

    public String getCreateUserId() { return createUserId; }
    public void setCreateUserId(String createUserId) { this.createUserId = createUserId; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }

    public String getContentPreview() { return contentPreview; }
    public void setContentPreview(String contentPreview) { this.contentPreview = contentPreview; }
}