package com.ruoyi.dev.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 库表关系图管理表 table_relations
 * 
 * @author ruoyi
 */
public class TableRelation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @Excel(name = "关系图ID", cellType = ColumnType.NUMERIC)
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID", cellType = ColumnType.NUMERIC)
    private Long projectId;

    /** 端ID */
    @Excel(name = "端ID", cellType = ColumnType.NUMERIC)
    private Long endpointId;

    /** 模块ID */
    @Excel(name = "模块ID", cellType = ColumnType.NUMERIC)
    private Long moduleId;

    /** 菜单ID */
    @Excel(name = "菜单ID", cellType = ColumnType.NUMERIC)
    private Long menuId;

    /** 功能点ID */
    @Excel(name = "功能点ID", cellType = ColumnType.NUMERIC)
    private Long functionId;

    /** 关系图类型 */
    @Excel(name = "关系图类型", readConverterExp = "project=项目级,endpoint=端级,module=模块级,menu=菜单级,function=功能点级")
    private String type;

    /** 文件名称 */
    @Excel(name = "文件名称")
    @NotBlank(message = "文件名称不能为空")
    @Size(min = 0, max = 255, message = "文件名称不能超过255个字符")
    private String fileName;

    /** 文件URL */
    @Excel(name = "文件URL")
    @Size(min = 0, max = 500, message = "文件URL不能超过500个字符")
    private String fileUrl;

    /** 文件大小(字节) */
    @Excel(name = "文件大小", cellType = ColumnType.NUMERIC)
    private Long fileSize;

    /** 关系图数据JSON */
    private String dataJson;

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

    public Long getEndpointId()
    {
        return endpointId;
    }

    public void setEndpointId(Long endpointId)
    {
        this.endpointId = endpointId;
    }

    public Long getModuleId()
    {
        return moduleId;
    }

    public void setModuleId(Long moduleId)
    {
        this.moduleId = moduleId;
    }

    public Long getMenuId()
    {
        return menuId;
    }

    public void setMenuId(Long menuId)
    {
        this.menuId = menuId;
    }

    public Long getFunctionId()
    {
        return functionId;
    }

    public void setFunctionId(Long functionId)
    {
        this.functionId = functionId;
    }

    public String getType()
    {
        return type;
    }

    public void setType(String type)
    {
        this.type = type;
    }

    public String getFileName()
    {
        return fileName;
    }

    public void setFileName(String fileName)
    {
        this.fileName = fileName;
    }

    public String getFileUrl()
    {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl)
    {
        this.fileUrl = fileUrl;
    }

    public Long getFileSize()
    {
        return fileSize;
    }

    public void setFileSize(Long fileSize)
    {
        this.fileSize = fileSize;
    }

    public String getDataJson()
    {
        return dataJson;
    }

    public void setDataJson(String dataJson)
    {
        this.dataJson = dataJson;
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
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("endpointId", getEndpointId())
            .append("moduleId", getModuleId())
            .append("menuId", getMenuId())
            .append("functionId", getFunctionId())
            .append("type", getType())
            .append("fileName", getFileName())
            .append("fileUrl", getFileUrl())
            .append("fileSize", getFileSize())
            .append("dataJson", getDataJson())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("delFlag", getDelFlag())
            .append("createUserId", getCreateUserId())
            .append("updateUserId", getUpdateUserId())
            .toString();
    }
}
