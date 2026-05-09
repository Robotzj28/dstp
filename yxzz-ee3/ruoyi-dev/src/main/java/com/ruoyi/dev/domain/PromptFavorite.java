package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import java.util.Date;

/**
 * 提示词收藏实体
 */
public class PromptFavorite extends BaseEntity {
    /** 主键ID */
    private Long id;
    /** 提示词ID */
    private String promptId;
    /** 用户ID */
    private Long userId;
    /** 收藏时间 */
    private Date favoriteTime;
    /** 删除标志（0存在 2删除） */
    private String delFlag;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPromptId() { return promptId; }
    public void setPromptId(String promptId) { this.promptId = promptId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Date getFavoriteTime() { return favoriteTime; }
    public void setFavoriteTime(Date favoriteTime) { this.favoriteTime = favoriteTime; }

    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }
}