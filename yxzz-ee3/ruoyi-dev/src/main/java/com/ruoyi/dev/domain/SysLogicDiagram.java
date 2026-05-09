package com.ruoyi.dev.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 系统开发-逻辑图对象 dev_logic_diagrams
 */
public class SysLogicDiagram extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID")
    private Long projectId;

    /** 模块类型(1产品设计/2系统开发) */
    @Excel(name = "模块类型")
    private Integer moduleType;

    /** 逻辑图类型(1逻辑架构图/2部署架构图/3集成架构图/4数据架构图/5开发架构图) */
    @Excel(name = "逻辑图类型")
    private Integer diagramType;

    /** 逻辑图名称 */
    @Excel(name = "逻辑图名称")
    private String diagramName;

    /** 逻辑图URL */
    @Excel(name = "逻辑图URL")
    private String fileUrl;

    /** 逻辑图大小(字节) */
    @Excel(name = "逻辑图大小")
    private Long fileSize;

    /** 逻辑图JSON字符串 */
    private String jsonData;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Integer getModuleType() {
        return moduleType;
    }

    public void setModuleType(Integer moduleType) {
        this.moduleType = moduleType;
    }

    public Integer getDiagramType() {
        return diagramType;
    }

    public void setDiagramType(Integer diagramType) {
        this.diagramType = diagramType;
    }

    public String getDiagramName() {
        return diagramName;
    }

    public void setDiagramName(String diagramName) {
        this.diagramName = diagramName;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getJsonData() {
        return jsonData;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }
}