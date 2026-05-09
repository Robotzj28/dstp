package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 合同文件对象 project_contract_file
 *
 * @author yxzz
 */
@Data
public class ProjectContractFile {
    
    private static final long serialVersionUID = 1L;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 主键ID */
    private Long id;
    
    /** 合同ID */
    private Long contractId;
    
    /** 文件ID */
    private String fileId;
    
    /** 文件名称 */
    private String name;
    
    /** 版本号 */
    private String version;
    
    /** 文件访问地址 */
    private String fileUrl;
    
    /** 文件大小 */
    private Long fileSize;
    
    /** 文件类型 */
    private String fileType;
    
    /** 创建人 */
    private String creator;
    
    /** 创建人ID */
    private String creatorId;
    
    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 更新者 */
    private String updater;

    /** 更新者ID */
    private String updaterId;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    
    // 显式添加setter方法以解决lombok可能的问题
    public void setName(String name) {
        this.name = name;
    }
    
    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }
    
    public void setFileType(String fileType) {
        this.fileType = fileType;
    }
    
    public void setCreator(String creator) {
        this.creator = creator;
    }
    
    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }
    
    public void setContractId(Long contractId) {
        this.contractId = contractId;
    }
    
    public void setFileId(String fileId) {
        this.fileId = fileId;
    }
    
    public void setVersion(String version) {
        this.version = version;
    }
    
    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }
    
    public void setUpdater(String updater) {
        this.updater = updater;
    }
    
    public void setUpdaterId(String updaterId) {
        this.updaterId = updaterId;
    }
    
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }
}