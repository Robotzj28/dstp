package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import java.util.Date;
import java.util.List;

/**
 * 提示词实体
 * 与文档设计保持一致，用于创建和更新提示词。
 */
public class Prompt extends BaseEntity {
    /** 主键ID */
    private String id;
    /** 提示词标题 */
    private String title;
    /** 提示词内容 */
    private String content;
    /** 类型ID */
    private Long typeId;
    /** 描述 */
    private String description;
    /** 删除标志（0存在 2删除） */
    private String delFlag;
    /** 创建者ID */
    private String createUserId;
    /** 更新者ID */
    private String updateUserId;
    /** 创建时间 */
    private Date createTime;
    /** 更新时间 */
    private Date updateTime;
    /** 标签字符串（冗余存储，便于搜索/显示） */
    private String tagsStr;
    /** 标签集合（批量处理） */
    private List<PromptTag> tags;
    /** 当前用户是否已收藏 */
    private Boolean isFavorite;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public Long getTypeId() { return typeId; }
    public void setTypeId(Long typeId) { this.typeId = typeId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }

    public String getCreateUserId() { return createUserId; }
    public void setCreateUserId(String createUserId) { this.createUserId = createUserId; }

    public String getUpdateUserId() { return updateUserId; }
    public void setUpdateUserId(String updateUserId) { this.updateUserId = updateUserId; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }

    public String getTagsStr() { return tagsStr; }
    public void setTagsStr(String tagsStr) { this.tagsStr = tagsStr; }

    public List<PromptTag> getTags() { return tags; }
    public void setTags(List<PromptTag> tags) { this.tags = tags; }

    public Boolean getIsFavorite() { return isFavorite; }
    public void setIsFavorite(Boolean isFavorite) { this.isFavorite = isFavorite; }
}