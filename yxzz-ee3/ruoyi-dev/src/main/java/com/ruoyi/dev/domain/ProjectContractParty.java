package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 合同签约方对象 project_contract_party
 *
 * @author yxzz
 */
@Data
public class ProjectContractParty implements Serializable {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;
    
    /** 合同ID */
    private Long contractId;
    
    /** 签约方类型(A:甲方/B:乙方) */
    private String partyType;
    
    /** 单位名称 */
    private String name;
    
    /** 统一社会信用代码 */
    private String creditCode;
    
    /** 法定代表人 */
    private String legalRep;
    
    /** 联系人 */
    private String contact;
    
    /** 联系电话 */
    private String phone;
    
    /** 通讯地址 */
    private String address;
    
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    
    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    
    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;
    
    // 显式添加getter和setter方法以解决lombok可能的问题
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getCreditCode() {
        return creditCode;
    }
    
    public void setCreditCode(String creditCode) {
        this.creditCode = creditCode;
    }
    
    public String getLegalRep() {
        return legalRep;
    }
    
    public void setLegalRep(String legalRep) {
        this.legalRep = legalRep;
    }
    
    public String getContact() {
        return contact;
    }
    
    public void setContact(String contact) {
        this.contact = contact;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public void setPartyType(String partyType) {
        this.partyType = partyType;
    }
    
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
    
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}