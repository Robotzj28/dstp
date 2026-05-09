package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.Prototype;
import java.util.List;
import java.util.Map;

/**
 * 原型文件Service接口
 * 提供原型文件的查询、上传、预览、更新、删除等能力。
 */
public interface IPrototypeService {
    /**
     * 按条件查询原型列表
     * @param query 查询条件（项目、类型、关键词等）
     * @return 原型列表
     */
    List<Prototype> list(Map<String, Object> query);

    /**
     * 上传原型文件
     * @param prototype 原型元数据
     * @return 生成的原型ID
     */
    Long upload(Prototype prototype);

    /**
     * 查询原型详情
     * @param prototypeId 原型ID
     * @return 原型详情
     */
    Prototype detail(Long prototypeId);

    /**
     * 更新原型信息
     * @param prototype 原型实体
     * @return 影响行数
     */
    int update(Prototype prototype);

    /**
     * 删除原型
     * @param prototypeId 原型ID
     * @return 影响行数
     */
    int remove(Long prototypeId);

    /**
     * 获取预览地址
     * @param prototypeId 原型ID
     * @return 预览URL
     */
    String previewUrl(Long prototypeId);
} 