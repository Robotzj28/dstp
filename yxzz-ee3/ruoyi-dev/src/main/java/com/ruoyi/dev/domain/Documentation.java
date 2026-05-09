package com.ruoyi.dev.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 操作说明文档对象
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
@Data
public class Documentation
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 文件名 */
    private String fileName;

    /** 文件路径 */
    private String filePath;

    /** 文件URL */
    private String fileUrl;

    /** 文件大小(字节) */
    private Long fileSize;

    /** 文档类型编码 */
    private String type;

    /** 文档类型名称 */
    private String typeName;

    /** 文档描述 */
    private String description;

    /** 创建者 */
    private String createBy;

    /** 创建者ID */
    private Long createUserId;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 更新者 */
    private String updateBy;

    /** 更新者ID */
    private Long updateUserId;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /** 删除标志(0:正常,1:删除) */
    private Integer delFlag;
}