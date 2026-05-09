package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.annotation.Excel;
import java.util.Date;

/**
 * 业务逻辑图对象 logic_diagrams
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public class LogicDiagram extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 图表ID */
    private String id;

    /** 场景ID */
    @Excel(name = "场景ID")
    private Long scenarioId;

    /** 项目ID */
    @Excel(name = "项目ID")
    private Long projectId;

    /** 图表名称 */
    @Excel(name = "图表名称")
    private String name;

    /** 图表URL */
    @Excel(name = "图表URL")
    private String url;

    /** 文件大小（字节） */
    @Excel(name = "文件大小")
    private Long size;

    /** 业务描述内容 */
    @Excel(name = "业务描述")
    private String description;

    /** JSON文本数据 */
    private String jsonText;

    /** 上传时间 */
    @Excel(name = "上传时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date uploadTime;

    /** 上传者ID */
    private String uploaderId;

    /** 上传者姓名 */
    @Excel(name = "上传者")
    private String uploaderName;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Long getScenarioId() {
        return scenarioId;
    }

    public void setScenarioId(Long scenarioId) {
        this.scenarioId = scenarioId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Long getSize() {
        return size;
    }

    public void setSize(Long size) {
        this.size = size;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getJsonText() {
        return jsonText;
    }

    public void setJsonText(String jsonText) {
        this.jsonText = jsonText;
    }

    public Date getUploadTime() {
        return uploadTime;
    }

    public void setUploadTime(Date uploadTime) {
        this.uploadTime = uploadTime;
    }

    public String getUploaderId() {
        return uploaderId;
    }

    public void setUploaderId(String uploaderId) {
        this.uploaderId = uploaderId;
    }

    public String getUploaderName() {
        return uploaderName;
    }

    public void setUploaderName(String uploaderName) {
        this.uploaderName = uploaderName;
    }

    @Override
    public String toString() {
        return new org.apache.commons.lang3.builder.ToStringBuilder(this, org.apache.commons.lang3.builder.ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("scenarioId", getScenarioId())
            .append("projectId", getProjectId())
            .append("name", getName())
            .append("url", getUrl())
            .append("size", getSize())
            .append("description", getDescription())
            .append("jsonText", getJsonText())
            .append("uploadTime", getUploadTime())
            .append("uploaderId", getUploaderId())
            .append("uploaderName", getUploaderName())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
