package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 需求分析解决方案实体
 * 用于管理需求分析相关的解决方案信息。
 */
public class RequirementAnalysisSolution extends BaseEntity {
    /** 主键ID */
    private Long id;
    /** 分析ID */
    private Long analysisId;
    /** 方案标题 */
    private String title;
    /** 方案类型（technical/product/operation） */
    private String type;
    /** 方案概述 */
    private String summary;
    /** 详细内容（Markdown格式） */
    private String content;
    /** 实现难度（1-5分制） */
    private Integer difficulty;
    /** 预期收益（1-5分制） */
    private Integer benefit;
    /** 状态（draft/active/archived） */
    private String status;
    /** 删除标志（0存在 2删除） */
    private String delFlag;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAnalysisId() {
        return analysisId;
    }

    public void setAnalysisId(Long analysisId) {
        this.analysisId = analysisId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Integer difficulty) {
        this.difficulty = difficulty;
    }

    public Integer getBenefit() {
        return benefit;
    }

    public void setBenefit(Integer benefit) {
        this.benefit = benefit;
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
        return "RequirementAnalysisSolution{" +
                "id=" + id +
                ", analysisId=" + analysisId +
                ", title='" + title + '\'' +
                ", type='" + type + '\'' +
                ", summary='" + summary + '\'' +
                ", content='" + content + '\'' +
                ", difficulty=" + difficulty +
                ", benefit=" + benefit +
                ", status='" + status + '\'' +
                ", delFlag='" + delFlag + '\'' +
                '}';
    }
}
