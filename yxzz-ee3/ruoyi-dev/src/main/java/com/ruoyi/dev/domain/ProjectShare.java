package com.ruoyi.dev.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 项目分享表 project_shares
 * 
 * @author ruoyi
 */
public class ProjectShare extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @Excel(name = "分享ID", cellType = ColumnType.NUMERIC)
    private Long id;

    /** 项目ID */
    @Excel(name = "项目ID", cellType = ColumnType.NUMERIC)
    @NotNull(message = "项目ID不能为空")
    private Long projectId;

    /** 分享消息 */
    @Excel(name = "分享消息")
    @Size(max = 500, message = "分享消息长度不能超过500个字符")
    private String shareMessage;

    /** 分享令牌(唯一标识) */
    @Excel(name = "分享令牌")
    @Size(max = 64, message = "分享令牌长度不能超过64个字符")
    private String shareToken;

    /** 分享者用户ID */
    @Excel(name = "分享者用户ID", cellType = ColumnType.NUMERIC)
    private Long sharerUserId;

    /** 分享者用户名 */
    @Excel(name = "分享者用户名")
    @Size(max = 100, message = "分享者用户名长度不能超过100个字符")
    private String sharerUserName;

    /** 权限类型(view-可查看/edit-可编辑) */
    @Excel(name = "权限类型", readConverterExp = "view=可查看,edit=可编辑")
    @Size(max = 20, message = "权限类型长度不能超过20个字符")
    private String permission;

    /** 分享类型(link-链接分享/qrcode-二维码分享/email-邮件分享/phone-手机分享/user-用户分享) */
    @Excel(name = "分享类型", readConverterExp = "link=链接分享,qrcode=二维码分享,email=邮件分享,phone=手机分享,user=用户分享")
    @Size(max = 20, message = "分享类型长度不能超过20个字符")
    private String shareType;

    /** 分享链接URL */
    @Excel(name = "分享链接")
    @Size(max = 500, message = "分享链接长度不能超过500个字符")
    private String shareUrl;

    /** 创建者用户ID */
    @Size(max = 64, message = "创建者用户ID长度不能超过64个字符")
    private String createUserId;

    /** 更新者用户ID */
    @Size(max = 64, message = "更新者用户ID长度不能超过64个字符")
    private String updateUserId;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 是否已接受(0-未接受/1-已接受) */
    @Excel(name = "是否已接受", readConverterExp = "0=未接受,1=已接受")
    private String isAccept;

    /** 接受时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "接受时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date acceptTime;

    /** 接收人手机号(手机分享时) */
    @Excel(name = "接收人手机号")
    @Size(max = 20, message = "接收人手机号长度不能超过20个字符")
    private String recipientPhone;

    /** 接收人用户ID(内部用户分享时) */
    @Excel(name = "接收人用户ID", cellType = ColumnType.NUMERIC)
    private Long recipientUserId;

    /** 接收人姓名 */
    @Excel(name = "接收人姓名")
    @Size(max = 100, message = "接收人姓名长度不能超过100个字符")
    private String recipientName;

    /** 项目信息 */
    private Project project;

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

    public String getShareMessage()
    {
        return shareMessage;
    }

    public void setShareMessage(String shareMessage)
    {
        this.shareMessage = shareMessage;
    }

    public String getShareToken()
    {
        return shareToken;
    }

    public void setShareToken(String shareToken)
    {
        this.shareToken = shareToken;
    }

    public Long getSharerUserId()
    {
        return sharerUserId;
    }

    public void setSharerUserId(Long sharerUserId)
    {
        this.sharerUserId = sharerUserId;
    }

    public String getSharerUserName()
    {
        return sharerUserName;
    }

    public void setSharerUserName(String sharerUserName)
    {
        this.sharerUserName = sharerUserName;
    }

    public String getPermission()
    {
        return permission;
    }

    public void setPermission(String permission)
    {
        this.permission = permission;
    }

    public String getShareType()
    {
        return shareType;
    }

    public void setShareType(String shareType)
    {
        this.shareType = shareType;
    }

    public String getShareUrl()
    {
        return shareUrl;
    }

    public void setShareUrl(String shareUrl)
    {
        this.shareUrl = shareUrl;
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

    public String getDelFlag()
    {
        return delFlag;
    }

    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    public String getIsAccept()
    {
        return isAccept;
    }

    public void setIsAccept(String isAccept)
    {
        this.isAccept = isAccept;
    }

    public Date getAcceptTime()
    {
        return acceptTime;
    }

    public void setAcceptTime(Date acceptTime)
    {
        this.acceptTime = acceptTime;
    }

    public String getRecipientPhone()
    {
        return recipientPhone;
    }

    public void setRecipientPhone(String recipientPhone)
    {
        this.recipientPhone = recipientPhone;
    }

    public Long getRecipientUserId()
    {
        return recipientUserId;
    }

    public void setRecipientUserId(Long recipientUserId)
    {
        this.recipientUserId = recipientUserId;
    }

    public String getRecipientName()
    {
        return recipientName;
    }

    public void setRecipientName(String recipientName)
    {
        this.recipientName = recipientName;
    }

    public Project getProject()
    {
        return project;
    }

    public void setProject(Project project)
    {
        this.project = project;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("projectId", getProjectId())
            .append("shareMessage", getShareMessage())
            .append("shareToken", getShareToken())
            .append("sharerUserId", getSharerUserId())
            .append("sharerUserName", getSharerUserName())
            .append("permission", getPermission())
            .append("shareType", getShareType())
            .append("shareUrl", getShareUrl())
            .append("createUserId", getCreateUserId())
            .append("updateUserId", getUpdateUserId())
            .append("delFlag", getDelFlag())
            .append("isAccept", getIsAccept())
            .append("acceptTime", getAcceptTime())
            .append("recipientPhone", getRecipientPhone())
            .append("recipientUserId", getRecipientUserId())
            .append("recipientName", getRecipientName())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
} 