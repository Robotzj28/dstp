package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IPrototypeService;
import com.ruoyi.dev.domain.Prototype;
import com.ruoyi.dev.mapper.PrototypeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;

/**
 * 原型文件Service业务层处理
 *
 * 提供原型文件的查询、上传、详情、更新、删除、预览URL生成等能力。
 */
@Service
public class PrototypeServiceImpl implements IPrototypeService {
    
    @Autowired
    private PrototypeMapper prototypeMapper;
    
    /**
     * 查询原型文件列表
     *
     * @param query 查询参数，需包含 projectId，可选 fileType、keyword、sortBy、sortOrder
     * @return 原型文件列表
     */
    @Override
    public List<Prototype> list(Map<String, Object> query) {
        Long projectId = toLong(query == null ? null : query.get("projectId"));
        if (projectId == null) {
            throw new IllegalArgumentException("projectId is required");
        }
        
        Prototype filter = new Prototype();
        filter.setProjectId(projectId);
        
        Map<String, Object> params = new HashMap<>();
        params.put("fileType", strOrNull(query.get("fileType")));
        params.put("keyword", strOrNull(query.get("keyword")));
        
        String sortBy = String.valueOf(query.getOrDefault("sortBy", "upload_time"));
        String sortOrder = String.valueOf(query.getOrDefault("sortOrder", "desc"));
        if (!Arrays.asList("upload_time", "create_time", "file_name", "file_size").contains(sortBy)) {
            sortBy = "upload_time";
        }
        sortOrder = ("asc".equalsIgnoreCase(sortOrder) ? "asc" : "desc");
        params.put("orderBy", sortBy + " " + sortOrder);
        
        return prototypeMapper.selectPrototypeListWithParams(filter, params);
    }
    
    /**
     * 上传原型文件
     *
     * @param prototype 原型文件实体，需包含 projectId、fileName
     * @return 生成的主键ID
     */
    @Override
    public Long upload(Prototype prototype) {
        if (prototype == null || prototype.getProjectId() == null) {
            throw new IllegalArgumentException("projectId is required");
        }
        if (isBlank(prototype.getFileName())) {
            throw new IllegalArgumentException("fileName is required");
        }
        
        // 设置默认值
        if (prototype.getIsExternal() == null) {
            prototype.setIsExternal(false);
        }
        if (prototype.getUploadTime() == null) {
            prototype.setUploadTime(new Date());
        }
        
        // 设置BaseEntity字段
        prototype.setCreateBy(SecurityUtils.getNickName());
        prototype.setCreateTime(DateUtils.getNowDate());
        prototype.setDelFlag("0");
        prototypeMapper.insertPrototype(prototype);
        return prototype.getId();
    }
    
    /**
     * 获取原型文件详情
     *
     * @param prototypeId 原型文件ID
     * @return 原型文件详情
     */
    @Override
    public Prototype detail(Long prototypeId) {
        if (prototypeId == null) {
            throw new IllegalArgumentException("prototypeId is required");
        }
        return prototypeMapper.selectPrototypeById(prototypeId);
    }
    
    /**
     * 更新原型文件
     *
     * @param prototype 原型文件实体，需包含 id
     * @return 影响行数
     */
    @Override
    public int update(Prototype prototype) {
        if (prototype == null || prototype.getId() == null) {
            throw new IllegalArgumentException("id is required");
        }
        
        // 设置BaseEntity字段
        prototype.setUpdateBy(SecurityUtils.getNickName());
        prototype.setUpdateTime(DateUtils.getNowDate());
        return prototypeMapper.updatePrototype(prototype);
    }
    
    /**
     * 删除原型文件
     *
     * @param prototypeId 原型文件ID
     * @return 影响行数
     */
    @Override
    public int remove(Long prototypeId) {
        if (prototypeId == null) {
            throw new IllegalArgumentException("prototypeId is required");
        }
        return prototypeMapper.deletePrototypeById(prototypeId);
    }
    
    /**
     * 获取原型预览URL
     *
     * @param prototypeId 原型文件ID
     * @return 预览URL
     */
    @Override
    public String previewUrl(Long prototypeId) {
        if (prototypeId == null) {
            throw new IllegalArgumentException("prototypeId is required");
        }
        
        Prototype prototype = prototypeMapper.selectPrototypeById(prototypeId);
        if (prototype == null) {
            throw new IllegalArgumentException("Prototype not found");
        }
        
        // 如果已有预览URL，直接返回
        if (!isBlank(prototype.getPreviewUrl())) {
            return prototype.getPreviewUrl();
        }
        
        // 如果是外部链接，返回文件URL
        if (Boolean.TRUE.equals(prototype.getIsExternal()) && !isBlank(prototype.getFileUrl())) {
            return prototype.getFileUrl();
        }
        
        // 生成默认预览URL
        return "/api/prototypes/preview/" + prototypeId;
    }
    
    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
    
    private static Long toLong(Object v) {
        return v == null ? null : (v instanceof Number ? ((Number) v).longValue() : parseLong(String.valueOf(v)));
    }
    
    private static Long parseLong(String s) {
        try {
            return Long.parseLong(s);
        } catch (Exception e) {
            return null;
        }
    }
    
    private static String strOrNull(Object v) {
        return v == null ? null : String.valueOf(v);
    }
} 