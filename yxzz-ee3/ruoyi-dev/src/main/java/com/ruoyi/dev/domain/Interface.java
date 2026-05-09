package com.ruoyi.dev.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 接口管理对象 interfaces
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
public class Interface extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 接口ID */
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID")
    private Long projectId;

    /** 平台ID */
    @Excel(name = "平台ID")
    private Long platformId;

    /** 模块ID */
    @Excel(name = "模块ID")
    private Long moduleId;

    /** 菜单ID */
    @Excel(name = "菜单ID")
    private Long menuId;

    /** 功能清单ID */
    @Excel(name = "功能清单ID")
    private Long functionListId;

    /** 接口名称 */
    @Excel(name = "接口名称")
    private String name;

    /** 接口路径 */
    @Excel(name = "接口路径")
    private String path;

    /** 完整请求URL */
    @Excel(name = "完整请求URL")
    private String requestUrl;

    /** 请求方法(GET/POST/PUT/DELETE/PATCH) */
    @Excel(name = "请求方法", readConverterExp = "G=GET,P=POST,P=PUT,D=DELETE,P=PATCH")
    private String method;

    /** 接口状态(developing/completed/tested/deprecated) */
    @Excel(name = "接口状态", readConverterExp = "d=developing,c=completed,t=tested,d=deprecated")
    private String status;

    /** 接口描述 */
    @Excel(name = "接口描述")
    private String description;

    /** 请求头JSON字符串 */
    private String requestHeaders;

    /** 请求参数JSON字符串 */
    private String requestParams;

    /** 请求体JSON字符串 */
    private String requestBody;

    /** 响应示例JSON */
    private String responseExample;

    /** BPMN逻辑图XML */
    private String bpmnXml;

    /** 删除标志（0代表存在 1代表删除） */
    private String delFlag;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setProjectId(Long projectId) 
    {
        this.projectId = projectId;
    }

    public Long getProjectId() 
    {
        return projectId;
    }
    public void setPlatformId(Long platformId) 
    {
        this.platformId = platformId;
    }

    public Long getPlatformId() 
    {
        return platformId;
    }
    public void setModuleId(Long moduleId) 
    {
        this.moduleId = moduleId;
    }

    public Long getModuleId() 
    {
        return moduleId;
    }
    public void setMenuId(Long menuId) 
    {
        this.menuId = menuId;
    }

    public Long getMenuId() 
    {
        return menuId;
    }
    public void setFunctionListId(Long functionListId) 
    {
        this.functionListId = functionListId;
    }

    public Long getFunctionListId() 
    {
        return functionListId;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setPath(String path) 
    {
        this.path = path;
    }

    public String getPath() 
    {
        return path;
    }
    public void setRequestUrl(String requestUrl) 
    {
        this.requestUrl = requestUrl;
    }

    public String getRequestUrl() 
    {
        return requestUrl;
    }
    public void setMethod(String method) 
    {
        this.method = method;
    }

    public String getMethod() 
    {
        return method;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }
    public void setRequestHeaders(String requestHeaders) 
    {
        this.requestHeaders = requestHeaders;
    }

    public String getRequestHeaders() 
    {
        return requestHeaders;
    }
    public void setRequestParams(String requestParams) 
    {
        this.requestParams = requestParams;
    }

    public String getRequestParams() 
    {
        return requestParams;
    }
    public void setRequestBody(String requestBody) 
    {
        this.requestBody = requestBody;
    }

    public String getRequestBody() 
    {
        return requestBody;
    }
    public void setResponseExample(String responseExample) 
    {
        this.responseExample = responseExample;
    }

    public String getResponseExample() 
    {
        return responseExample;
    }
    public void setBpmnXml(String bpmnXml) 
    {
        this.bpmnXml = bpmnXml;
    }

    public String getBpmnXml() 
    {
        return bpmnXml;
    }
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("platformId", getPlatformId())
            .append("moduleId", getModuleId())
            .append("menuId", getMenuId())
            .append("functionListId", getFunctionListId())
            .append("name", getName())
            .append("path", getPath())
            .append("requestUrl", getRequestUrl())
            .append("method", getMethod())
            .append("status", getStatus())
            .append("description", getDescription())
            .append("requestHeaders", getRequestHeaders())
            .append("requestParams", getRequestParams())
            .append("requestBody", getRequestBody())
            .append("responseExample", getResponseExample())
            .append("bpmnXml", getBpmnXml())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
