package com.ruoyi.dev.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 项目文件信息
 */
@Data
public class ProjectFile {
    /** 文件ID */
    private String userFileId;

    /** 文件名称 */
    private String fileName;

    /** 上传时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String uploadTime;
} 