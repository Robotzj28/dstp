package com.ruoyi.dev.domain.dto;

/**
 * 接口创建请求对象
 *
 * @author ruoyi
 * @date 2024-01-16
 */
public class InterfaceCreateRequest
{
    /** 项目ID */
    private Long projectId;

    /** 平台ID */
    private Long platformId;

    /** 模块ID */
    private Long moduleId;

    /** 菜单ID */
    private Long menuId;

    /** 功能清单ID */
    private Long functionListId;

    /** 接口名称 */
    private String name;

    /** 接口路径 */
    private String path;

    /** 完整请求URL */
    private String requestUrl;

    /** 请求方法 */
    private String method;

    /** 接口状态 */
    private String status = "developing";

    /** 接口描述 */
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

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getPlatformId() {
        return platformId;
    }

    public void setPlatformId(Long platformId) {
        this.platformId = platformId;
    }

    public Long getModuleId() {
        return moduleId;
    }

    public void setModuleId(Long moduleId) {
        this.moduleId = moduleId;
    }

    public Long getMenuId() {
        return menuId;
    }

    public void setMenuId(Long menuId) {
        this.menuId = menuId;
    }

    public Long getFunctionListId() {
        return functionListId;
    }

    public void setFunctionListId(Long functionListId) {
        this.functionListId = functionListId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getRequestUrl() {
        return requestUrl;
    }

    public void setRequestUrl(String requestUrl) {
        this.requestUrl = requestUrl;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRequestHeaders() {
        return requestHeaders;
    }

    public void setRequestHeaders(String requestHeaders) {
        this.requestHeaders = requestHeaders;
    }

    public String getRequestParams() {
        return requestParams;
    }

    public void setRequestParams(String requestParams) {
        this.requestParams = requestParams;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    public String getResponseExample() {
        return responseExample;
    }

    public void setResponseExample(String responseExample) {
        this.responseExample = responseExample;
    }

    public String getBpmnXml() {
        return bpmnXml;
    }

    public void setBpmnXml(String bpmnXml) {
        this.bpmnXml = bpmnXml;
    }
}
