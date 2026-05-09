package com.ruoyi.common.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.domain.PubFiles;
import com.ruoyi.common.mapper.PubFilesMapper;
import com.ruoyi.common.service.IPubFilesService;

/**
 * 公共文件存储服务实现类
 */
@Service
public class PubFilesServiceImpl implements IPubFilesService {
    
    @Autowired
    private PubFilesMapper pubFilesMapper;
    
    @Override
    public PubFiles save(PubFiles pubFiles) {
        // 实现文件信息保存逻辑
        pubFilesMapper.insertPubFiles(pubFiles);
        // 返回包含文件ID的实体
        return pubFiles;
    }
    
    @Override
    public PubFiles getById(Long id) {
        // 实现根据ID获取文件信息逻辑
        return pubFilesMapper.selectPubFilesById(id);
    }
    
    @Override
    public PubFiles getByFileUrl(String fileUrl) {
        // 实现根据文件URL获取文件信息逻辑
        return pubFilesMapper.selectPubFilesByFileUrl(fileUrl);
    }
    
    @Override
    public PubFiles getLatestByFileName(String fileName) {
        // 实现根据文件名获取最近记录的逻辑
        return pubFilesMapper.selectLatestPubFilesByFileName(fileName);
    }
}