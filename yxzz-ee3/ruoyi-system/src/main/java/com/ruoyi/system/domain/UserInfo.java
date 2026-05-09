package com.ruoyi.system.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.function.Supplier;

/**
 * 用户信息对象 user_info
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public class UserInfo extends BaseEntity
{
    public static final int SALT_LEN = 8;
    private static final long serialVersionUID = 1L;

    /** id */
    private String id;

    /** 数据创建时间 */
    @Excel(name = "数据创建时间")
    private Long createTimeMillis;

    /** 数据修改时间 */
    @Excel(name = "数据修改时间")
    private Long modifyTimeMillis;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifyUser;

    /** 创建人 */
    @Excel(name = "创建人")
    private String parent;

    /** 昵称 */
    @Excel(name = "昵称")
    private String name;

    /** 是否为系统管理员 {1，是，0 否(默认)} */
    @Excel(name = "是否为系统管理员", readConverterExp = "1=是,0=否")
    private Integer systemUser;

    /** 密码 */
    private String password;

    /** 盐值 */
    private String salt;

    /** 密码错误次数 */
    @Excel(name = "密码错误次数")
    private Integer pwdErrorCount;

    /** 最后登录失败时间 */
    @Excel(name = "最后登录失败时间")
    private Long lastPwdErrorTime;

    /** 锁定时长 */
    @Excel(name = "锁定时长")
    private Long lockTime;

    /** 邮箱地址 */
    @Excel(name = "邮箱地址")
    private String email;

    /** 钉钉地址 */
    @Excel(name = "钉钉地址")
    private String dingDing;

    /** 企业微信地址 */
    @Excel(name = "企业微信地址")
    private String workWx;

    /** 两步验证 */
    private String twoFactorAuthKey;

    /** 状态 0 禁用  null、1 启用 */
    @Excel(name = "状态", readConverterExp = "0=禁用,1=启用")
    private Integer status;

    /** 权限组 */
    @Excel(name = "权限组")
    private String permissionGroup;

    /** 账号来源 */
    @Excel(name = "账号来源")
    private String source;

    public static final String SYSTEM_OCCUPY_NAME = "YXZZEE";
    public static final String SYSTEM_WORK = "sys";

    public void setId(String id)
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }
    public void setCreateTimeMillis(Long createTimeMillis) 
    {
        this.createTimeMillis = createTimeMillis;
    }

    public Long getCreateTimeMillis() 
    {
        return createTimeMillis;
    }
    public void setModifyTimeMillis(Long modifyTimeMillis) 
    {
        this.modifyTimeMillis = modifyTimeMillis;
    }

    public Long getModifyTimeMillis() 
    {
        return modifyTimeMillis;
    }
    public void setModifyUser(String modifyUser) 
    {
        this.modifyUser = modifyUser;
    }

    public String getModifyUser() 
    {
        return modifyUser;
    }
    public void setParent(String parent) 
    {
        this.parent = parent;
    }

    public String getParent() 
    {
        return parent;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setSystemUser(Integer systemUser) 
    {
        this.systemUser = systemUser;
    }

    public Integer getSystemUser() 
    {
        return systemUser;
    }
    public void setPassword(String password) 
    {
        this.password = password;
    }

    public String getPassword() 
    {
        return password;
    }
    public void setSalt(String salt) 
    {
        this.salt = salt;
    }

    public String getSalt() 
    {
        return salt;
    }
    public void setPwdErrorCount(Integer pwdErrorCount) 
    {
        this.pwdErrorCount = pwdErrorCount;
    }

    public Integer getPwdErrorCount() 
    {
        return pwdErrorCount;
    }
    public void setLastPwdErrorTime(Long lastPwdErrorTime) 
    {
        this.lastPwdErrorTime = lastPwdErrorTime;
    }

    public Long getLastPwdErrorTime() 
    {
        return lastPwdErrorTime;
    }
    public void setLockTime(Long lockTime) 
    {
        this.lockTime = lockTime;
    }

    public Long getLockTime() 
    {
        return lockTime;
    }
    public void setEmail(String email) 
    {
        this.email = email;
    }

    public String getEmail() 
    {
        return email;
    }
    public void setDingDing(String dingDing) 
    {
        this.dingDing = dingDing;
    }

    public String getDingDing() 
    {
        return dingDing;
    }
    public void setWorkWx(String workWx) 
    {
        this.workWx = workWx;
    }

    public String getWorkWx() 
    {
        return workWx;
    }
    public void setTwoFactorAuthKey(String twoFactorAuthKey) 
    {
        this.twoFactorAuthKey = twoFactorAuthKey;
    }

    public String getTwoFactorAuthKey() 
    {
        return twoFactorAuthKey;
    }
    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }
    public void setPermissionGroup(String permissionGroup) 
    {
        this.permissionGroup = permissionGroup;
    }

    public String getPermissionGroup() 
    {
        return permissionGroup;
    }
    public void setSource(String source) 
    {
        this.source = source;
    }

    public String getSource() 
    {
        return source;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("createTimeMillis", getCreateTimeMillis())
            .append("modifyTimeMillis", getModifyTimeMillis())
            .append("modifyUser", getModifyUser())
            .append("parent", getParent())
            .append("name", getName())
            .append("systemUser", getSystemUser())
            .append("password", getPassword())
            .append("salt", getSalt())
            .append("pwdErrorCount", getPwdErrorCount())
            .append("lastPwdErrorTime", getLastPwdErrorTime())
            .append("lockTime", getLockTime())
            .append("email", getEmail())
            .append("dingDing", getDingDing())
            .append("workWx", getWorkWx())
            .append("twoFactorAuthKey", getTwoFactorAuthKey())
            .append("status", getStatus())
            .append("permissionGroup", getPermissionGroup())
            .append("source", getSource())
            .toString();
    }
}
