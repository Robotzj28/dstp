package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IFunctionDiagramService;
import com.ruoyi.dev.domain.FunctionDiagram;
import com.ruoyi.dev.mapper.FunctionDiagramMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.*;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;

/**
 * 功能图Service业务层处理
 *
 * 提供功能图的列表、创建、详情、更新、删除、AI 生成与数据保存等能力。
 */
@Service
public class FunctionDiagramServiceImpl implements IFunctionDiagramService {

    @Autowired
    private FunctionDiagramMapper diagramMapper;

    /**
     * 查询功能图列表
     *
     * @param query 查询参数，需包含 projectId，可选 category、keyword、sortBy、sortOrder
     * @return 功能图列表
     */
    @Override
    public List<FunctionDiagram> list(Map<String, Object> query) {
        Long projectId = toLong(query == null ? null : query.get("projectId"));
        if (projectId == null) throw new IllegalArgumentException("projectId is required");
        FunctionDiagram filter = new FunctionDiagram();
        filter.setProjectId(projectId);
        Map<String, Object> params = new HashMap<>();
        params.put("category", strOrNull(query.get("category")));
        String sortBy = String.valueOf(query.getOrDefault("sortBy", "update_time"));
        String sortOrder = String.valueOf(query.getOrDefault("sortOrder", "desc"));
        if (!Arrays.asList("create_time", "update_time", "name").contains(sortBy)) sortBy = "update_time";
        sortOrder = ("asc".equalsIgnoreCase(sortOrder) ? "asc" : "desc");
        params.put("orderBy", sortBy + " " + sortOrder);
        params.put("keyword", strOrNull(query.get("keyword")));
        return diagramMapper.selectFunctionDiagramListWithParams(filter, params);
    }

    /**
     * 创建功能图
     *
     * @param diagram 功能图实体，需包含 projectId、name
     * @return 生成的主键ID
     */
    @Override
    public Long create(FunctionDiagram diagram) {
        if (diagram == null || diagram.getProjectId() == null) throw new IllegalArgumentException("projectId is required");
        if (isBlank(diagram.getName())) throw new IllegalArgumentException("name is required");
        
        // 设置BaseEntity字段
        diagram.setCreateBy(SecurityUtils.getNickName());
        diagram.setCreateTime(DateUtils.getNowDate());
        diagram.setDelFlag("0");
        diagramMapper.insertFunctionDiagram(diagram);
        return diagram.getId();
    }

    /**
     * 获取功能图详情
     *
     * @param diagramId 功能图ID
     * @return 功能图详情
     */
    @Override
    public FunctionDiagram detail(Long diagramId) {
        if (diagramId == null) throw new IllegalArgumentException("diagramId is required");
        return diagramMapper.selectFunctionDiagramById(diagramId);
    }

    /**
     * 更新功能图
     *
     * @param diagram 功能图实体，需包含 id
     * @return 影响行数
     */
    @Override
    public int update(FunctionDiagram diagram) {
        if (diagram == null || diagram.getId() == null) throw new IllegalArgumentException("id is required");
        
        // 设置BaseEntity字段
        diagram.setUpdateBy(SecurityUtils.getNickName());
        diagram.setUpdateTime(DateUtils.getNowDate());
        return diagramMapper.updateFunctionDiagram(diagram);
    }

    /**
     * 删除功能图
     *
     * @param diagramId 功能图ID
     * @return 影响行数
     */
    @Override
    public int remove(Long diagramId) {
        if (diagramId == null) throw new IllegalArgumentException("diagramId is required");
        return diagramMapper.deleteFunctionDiagramById(diagramId);
    }

    /**
     * AI 生成功能图数据
     *
     * @param request 请求参数
     * @return 生成结果（示例字段：xml、previewSvg）
     */
    @Override
    public Map<String, Object> aiGenerate(Map<String, Object> request) {
        if (request == null || request.isEmpty()) throw new IllegalArgumentException("request body is required");
        Map<String, Object> map = new HashMap<>();
        map.put("xml", "<mxGraphModel/>");
        map.put("previewSvg", "<svg></svg>");
        return map;
    }

    /**
     * 保存功能图数据
     *
     * @param diagramId 功能图ID
     * @param data 待保存数据（示例字段：xml、previewSvg）
     * @return 影响行数
     */
    @Override
    public int saveData(Long diagramId, Map<String, Object> data) {
        if (diagramId == null) throw new IllegalArgumentException("diagramId is required");
        if (data == null || data.isEmpty()) throw new IllegalArgumentException("data is required");
        FunctionDiagram patch = new FunctionDiagram();
        patch.setId(diagramId);
        patch.setXml(strOrNull(data.get("xml")));
        patch.setPreviewSvg(strOrNull(data.get("previewSvg")));
        return diagramMapper.updateFunctionDiagram(patch);
    }

    private static boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
    private static Long toLong(Object v) { return v == null ? null : (v instanceof Number ? ((Number) v).longValue() : parseLong(String.valueOf(v))); }
    private static Long parseLong(String s) { try { return Long.parseLong(s); } catch (Exception e) { return null; } }
    private static String strOrNull(Object v) { return v == null ? null : String.valueOf(v); }
} 