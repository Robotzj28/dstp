package com.ruoyi.dev.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 技术设计对象 technical_designs
 * 
 * @author ruoyi
 */
public class TechnicalDesign extends BaseEntity {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID")
    private Long projectId;

    /** 类型（1端、2模块、3菜单、4功能清单） */
    @Excel(name = "类型", readConverterExp = "1=端,2=模块,3=菜单,4=功能清单")
    private Integer type;

    /** 功能清单ID */
    @Excel(name = "功能清单ID")
    private Long functionListId;

    /** 设计名称 */
    @Excel(name = "设计名称")
    private String designName;

    /** 设计类型(architecture/database/interface/deployment) */
    @Excel(name = "设计类型")
    private String designType;

    /** 文件名称 */
    @Excel(name = "文件名称")
    private String fileName;

    /** 文件大小(字节) */
    @Excel(name = "文件大小")
    private Long fileSize;

    /** 文件URL */
    @Excel(name = "文件URL")
    private String fileUrl;

    /** 设计JSON数据 */
    private String jsonData;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setFunctionListId(Long functionListId) {
        this.functionListId = functionListId;
    }

    public Long getFunctionListId() {
        return functionListId;
    }

    public void setDesignName(String designName) {
        this.designName = designName;
    }

    public String getDesignName() {
        return designName;
    }

    public void setDesignType(String designType) {
        this.designType = designType;
    }

    public String getDesignType() {
        return designType;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }

    public String getJsonData() {
        return jsonData;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("functionListId", getFunctionListId())
            .append("designName", getDesignName())
            .append("designType", getDesignType())
            .append("fileName", getFileName())
            .append("fileSize", getFileSize())
            .append("fileUrl", getFileUrl())
            .append("jsonData", getJsonData())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }
}