package com.ruoyi.dev.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 项目操作日志表 project_operation_logs
 * 
 * @author ruoyi
 */
public class ProjectOperationLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @Excel(name = "日志ID", cellType = ColumnType.NUMERIC)
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID", cellType = ColumnType.NUMERIC)
    private Long projectId;

    /** 操作类型 项目状态修改active completed  paused  draft  项目创建create 项目信息修改update */
    @Excel(name = "操作类型")
    private String operationType;

    /** 操作描述 */
    @Excel(name = "操作描述")
    private String operationDesc;

    /** 操作对象 */
    @Excel(name = "操作对象")
    private String operationTarget;

    /** 操作对象ID */
    @Excel(name = "操作对象ID", cellType = ColumnType.NUMERIC)
    private Long operationTargetId;

    /** 操作结果 */
    @Excel(name = "操作结果", readConverterExp = "success=成功,failed=失败")
    private String operationResult;

    /** 错误信息 */
    @Excel(name = "错误信息")
    private String errorMessage;

    /** IP地址 */
    @Excel(name = "IP地址")
    private String ipAddress;

    /** 用户代理 */
    @Excel(name = "用户代理")
    private String userAgent;

    /** 操作人ID */
    @Excel(name = "操作人ID", cellType = ColumnType.NUMERIC)
    private Long operatorId;

    /** 操作时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date operationTime;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 创建者用户ID */
    private String createUserId;

    /** 更新者用户ID */
    private String updateUserId;

    /** 操作时间 */
    private String beginTime;

    private String endTime;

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

    @NotBlank(message = "操作类型不能为空")
    @Size(min = 0, max = 50, message = "操作类型长度不能超过50个字符")
    public String getOperationType()
    {
        return operationType;
    }

    public void setOperationType(String operationType)
    {
        this.operationType = operationType;
    }

    @NotBlank(message = "操作描述不能为空")
    @Size(min = 0, max = 500, message = "操作描述长度不能超过500个字符")
    public String getOperationDesc()
    {
        return operationDesc;
    }

    public void setOperationDesc(String operationDesc)
    {
        this.operationDesc = operationDesc;
    }

    @Size(min = 0, max = 200, message = "操作对象长度不能超过200个字符")
    public String getOperationTarget()
    {
        return operationTarget;
    }

    public void setOperationTarget(String operationTarget)
    {
        this.operationTarget = operationTarget;
    }

    public Long getOperationTargetId()
    {
        return operationTargetId;
    }

    public void setOperationTargetId(Long operationTargetId)
    {
        this.operationTargetId = operationTargetId;
    }

    @NotBlank(message = "操作结果不能为空")
    @Size(min = 0, max = 20, message = "操作结果长度不能超过20个字符")
    public String getOperationResult()
    {
        return operationResult;
    }

    public void setOperationResult(String operationResult)
    {
        this.operationResult = operationResult;
    }

    @Size(min = 0, max = 1000, message = "错误信息长度不能超过1000个字符")
    public String getErrorMessage()
    {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage)
    {
        this.errorMessage = errorMessage;
    }

    @Size(min = 0, max = 50, message = "IP地址长度不能超过50个字符")
    public String getIpAddress()
    {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress)
    {
        this.ipAddress = ipAddress;
    }

    @Size(min = 0, max = 500, message = "用户代理长度不能超过500个字符")
    public String getUserAgent()
    {
        return userAgent;
    }

    public void setUserAgent(String userAgent)
    {
        this.userAgent = userAgent;
    }

    public Long getOperatorId()
    {
        return operatorId;
    }

    public void setOperatorId(Long operatorId)
    {
        this.operatorId = operatorId;
    }

    public Date getOperationTime()
    {
        return operationTime;
    }

    public void setOperationTime(Date operationTime)
    {
        this.operationTime = operationTime;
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
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("operationType", getOperationType())
            .append("operationDesc", getOperationDesc())
            .append("operationTarget", getOperationTarget())
            .append("operationTargetId", getOperationTargetId())
            .append("operationResult", getOperationResult())
            .append("errorMessage", getErrorMessage())
            .append("ipAddress", getIpAddress())
            .append("userAgent", getUserAgent())
            .append("operatorId", getOperatorId())
            .append("operationTime", getOperationTime())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createUserId", getCreateUserId())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateUserId", getUpdateUserId())
            .append("updateTime", getUpdateTime())
            .toString();
    }


    public String getBeginTime() {
        return beginTime;
    }

    public void setBeginTime(String beginTime) {
        this.beginTime = beginTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
}