package com.ruoyi.system.domain;

import java.util.Date;
import jakarta.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户扩展信息对象 user_profile_ext
 * 
 * @author ruoyi
 * @date 2024-01-19
 */
public class UserProfileExt extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 扩展信息ID */
    private Long id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 职业 */
    @Excel(name = "职业")
    private String profession;

    /** 个人简介 */
    @Excel(name = "个人简介")
    private String bio;

    /** 个人网站 */
    @Excel(name = "个人网站")
    private String website;

    /** 生日 */
    @Excel(name = "生日", width = 30, dateFormat = "yyyy-MM-dd")
    private Date birthday;

    /** 省份 */
    @Excel(name = "省份")
    private String locationProvince;

    /** 城市 */
    @Excel(name = "城市")
    private String locationCity;

    /** 区县 */
    @Excel(name = "区县")
    private String locationDistrict;

    /** 微博用户名 */
    @Excel(name = "微博用户名")
    private String socialWeibo;

    /** GitHub用户名 */
    @Excel(name = "GitHub用户名")
    private String socialGithub;

    /** 知乎用户名 */
    @Excel(name = "知乎用户名")
    private String socialZhihu;

    /** 是否认证用户 */
    @Excel(name = "是否认证用户")
    private Boolean isVerified;

    /** 微信OpenID */
    @Excel(name = "微信OpenID")
    private String openId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }
    public void setProfession(String profession) 
    {
        this.profession = profession;
    }

    @Size(max = 50, message = "职业长度不能超过50个字符")
    public String getProfession() 
    {
        return profession;
    }
    public void setBio(String bio) 
    {
        this.bio = bio;
    }

    @Size(max = 500, message = "个人简介长度不能超过500个字符")
    public String getBio() 
    {
        return bio;
    }
    public void setWebsite(String website) 
    {
        this.website = website;
    }

    @Size(max = 200, message = "个人网站长度不能超过200个字符")
    public String getWebsite() 
    {
        return website;
    }
    public void setBirthday(Date birthday) 
    {
        this.birthday = birthday;
    }

    public Date getBirthday() 
    {
        return birthday;
    }
    public void setLocationProvince(String locationProvince) 
    {
        this.locationProvince = locationProvince;
    }

    @Size(max = 50, message = "省份长度不能超过50个字符")
    public String getLocationProvince() 
    {
        return locationProvince;
    }
    public void setLocationCity(String locationCity) 
    {
        this.locationCity = locationCity;
    }

    @Size(max = 50, message = "城市长度不能超过50个字符")
    public String getLocationCity() 
    {
        return locationCity;
    }
    public void setLocationDistrict(String locationDistrict) 
    {
        this.locationDistrict = locationDistrict;
    }

    @Size(max = 50, message = "区县长度不能超过50个字符")
    public String getLocationDistrict() 
    {
        return locationDistrict;
    }
    public void setSocialWeibo(String socialWeibo) 
    {
        this.socialWeibo = socialWeibo;
    }

    @Size(max = 100, message = "微博用户名长度不能超过100个字符")
    public String getSocialWeibo() 
    {
        return socialWeibo;
    }
    public void setSocialGithub(String socialGithub) 
    {
        this.socialGithub = socialGithub;
    }

    @Size(max = 100, message = "GitHub用户名长度不能超过100个字符")
    public String getSocialGithub() 
    {
        return socialGithub;
    }
    public void setSocialZhihu(String socialZhihu) 
    {
        this.socialZhihu = socialZhihu;
    }

    @Size(max = 100, message = "知乎用户名长度不能超过100个字符")
    public String getSocialZhihu() 
    {
        return socialZhihu;
    }
    public void setIsVerified(Boolean isVerified) 
    {
        this.isVerified = isVerified;
    }

    public Boolean getIsVerified() 
    {
        return isVerified;
    }
    public void setOpenId(String openId) 
    {
        this.openId = openId;
    }

    @Size(max = 100, message = "微信OpenID长度不能超过100个字符")
    public String getOpenId() 
    {
        return openId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("profession", getProfession())
            .append("bio", getBio())
            .append("website", getWebsite())
            .append("birthday", getBirthday())
            .append("locationProvince", getLocationProvince())
            .append("locationCity", getLocationCity())
            .append("locationDistrict", getLocationDistrict())
            .append("socialWeibo", getSocialWeibo())
            .append("socialGithub", getSocialGithub())
            .append("socialZhihu", getSocialZhihu())
            .append("isVerified", getIsVerified())
            .append("openId", getOpenId())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
