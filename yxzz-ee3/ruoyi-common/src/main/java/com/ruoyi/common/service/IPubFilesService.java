package com.ruoyi.common.service;

import com.ruoyi.common.domain.PubFiles;

/**
 * 公共文件存储服务接口
 */
public interface IPubFilesService {
    
    /**
     * 保存文件信息
     * 
     * @param pubFiles 文件信息实体
     * @return 保存后的文件信息实体
     */
    PubFiles save(PubFiles pubFiles);
    
    /**
     * 根据ID获取文件信息
     * 
     * @param id 文件ID
     * @return 文件信息实体
     */
    PubFiles getById(Long id);
    
    /**
     * 根据文件URL获取文件信息
     * 
     * @param fileUrl 文件URL
     * @return 文件信息实体
     */
    PubFiles getByFileUrl(String fileUrl);
    
    /**
     * 根据文件名获取最近上传的文件记录
     * 
     * @param fileName 文件名（原始文件名）
     * @return 最近的文件记录，找不到返回 null
     */
    PubFiles getLatestByFileName(String fileName);
}