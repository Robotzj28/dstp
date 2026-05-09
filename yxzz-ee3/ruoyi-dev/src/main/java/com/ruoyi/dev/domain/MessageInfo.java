package com.ruoyi.dev.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 消息信息实体，对应表 crm_message_info
 */
public class MessageInfo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 项目ID */
    private Long projectId;

    /** 消息类型：1系统消息、2短信消息、3公众号消息 */
    private Integer messageType;

    /** 标题 */
    private String title;

    /** 唯一code */
    private String appCode;

    /** 链接地址 */
    private String linkUrl;

    /** 公众号/短信服务商名称 */
    private String serviceName;

    /** app_key */
    private String appKey;

    /** app_secret */
    private String appSecret;

    /** 模板code */
    private String tempCode;

    /** 安全域名地址 */
    private String redirectUri;

    /** 创建人 */
    private String createUserId;

    /** 修改人 */
    private String updateUserId;

    /** 创建时间 */
    private Date gmtCreate;

    /** 修改时间 */
    private Date gmtModified;

    /** 是否已删除 0-否 1-是 */
    private Integer isDeleted;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    public Integer getMessageType() { return messageType; }
    public void setMessageType(Integer messageType) { this.messageType = messageType; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAppCode() { return appCode; }
    public void setAppCode(String appCode) { this.appCode = appCode; }

    public String getLinkUrl() { return linkUrl; }
    public void setLinkUrl(String linkUrl) { this.linkUrl = linkUrl; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public String getAppKey() { return appKey; }
    public void setAppKey(String appKey) { this.appKey = appKey; }

    public String getAppSecret() { return appSecret; }
    public void setAppSecret(String appSecret) { this.appSecret = appSecret; }

    public String getTempCode() { return tempCode; }
    public void setTempCode(String tempCode) { this.tempCode = tempCode; }

    public String getRedirectUri() { return redirectUri; }
    public void setRedirectUri(String redirectUri) { this.redirectUri = redirectUri; }

    public String getCreateUserId() { return createUserId; }
    public void setCreateUserId(String createUserId) { this.createUserId = createUserId; }

    public String getUpdateUserId() { return updateUserId; }
    public void setUpdateUserId(String updateUserId) { this.updateUserId = updateUserId; }

    public Date getGmtCreate() { return gmtCreate; }
    public void setGmtCreate(Date gmtCreate) { this.gmtCreate = gmtCreate; }

    public Date getGmtModified() { return gmtModified; }
    public void setGmtModified(Date gmtModified) { this.gmtModified = gmtModified; }

    public Integer getIsDeleted() { return isDeleted; }
    public void setIsDeleted(Integer isDeleted) { this.isDeleted = isDeleted; }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", id)
                .append("projectId", projectId)
                .append("messageType", messageType)
                .append("title", title)
                .append("appCode", appCode)
                .append("linkUrl", linkUrl)
                .append("serviceName", serviceName)
                .append("appKey", appKey)
                .append("appSecret", appSecret)
                .append("tempCode", tempCode)
                .append("redirectUri", redirectUri)
                .append("createUserId", createUserId)
                .append("updateUserId", updateUserId)
                .append("gmtCreate", gmtCreate)
                .append("gmtModified", gmtModified)
                .append("isDeleted", isDeleted)
                .toString();
    }
}