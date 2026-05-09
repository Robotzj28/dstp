package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 业务流程图实体
 * 用于保存项目业务流程建模相关的图形化数据与元信息。
 */
public class BusinessFlow extends BaseEntity {
    /** 主键ID */
    private Long id;
    /** 所属项目ID */
    private Long projectId;
    /** 流程名称 */
    private String name;
    /** 流程分类（如模块/业务域） */
    private String category;
    /** 流程XML数据（BPMN/自定义） */
    private String xml;
    /** 预览SVG内容 */
    private String previewSvg;
    /** 版本号 */
    private String version;
    /** 删除标志（0存在 2删除） */
    private String delFlag;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getXml() { return xml; }
    public void setXml(String xml) { this.xml = xml; }

    public String getPreviewSvg() { return previewSvg; }
    public void setPreviewSvg(String previewSvg) { this.previewSvg = previewSvg; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getDelFlag() { return delFlag; }
    public void setDelFlag(String delFlag) { this.delFlag = delFlag; }
} 