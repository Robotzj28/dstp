package com.ruoyi.dev.service.project;

import com.ruoyi.common.core.domain.R;
import org.springframework.web.multipart.MultipartFile;

/**
 * 文件服务
 * 
 * @author ruoyi
 */
public interface RemoteFileService
{
    /**
     * 上传文件
     *
     * @param file 文件信息
     * @return 结果
     */
    public R<?> upload(MultipartFile file);
}
