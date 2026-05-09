package com.ruoyi.common.core.domain.model;

/**
 * 用户注册对象
 * 
 * @author ruoyi
 */
public class RegisterBody extends LoginBody
{
    /**
     * 用户密码
     */
    private String jpomPassword;

    private String dstpPassword;

    public String getJpomPassword() {
        return jpomPassword;
    }

    public void setJpomPassword(String jpomPassword) {
        this.jpomPassword = jpomPassword;
    }


    public String getDstpPassword() {
        return dstpPassword;
    }

    public void setDstpPassword(String dstpPassword) {
        this.dstpPassword = dstpPassword;
    }
}
