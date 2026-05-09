package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.service.IBusinessFlowService;
import com.ruoyi.dev.domain.BusinessFlow;
import com.ruoyi.dev.mapper.BusinessFlowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 业务流程Service业务层处理
 *
 * 提供业务流程的列表、创建、详情、更新、删除、AI 生成与数据保存等能力。
 */
@Service
public class BusinessFlowServiceImpl implements IBusinessFlowService {

    @Autowired
    private BusinessFlowMapper flowMapper;

    /**
     * 查询业务流程列表
     *
     * @param query 查询参数，需包含 projectId，可选 category、keyword、sortBy、sortOrder
     * @return 业务流程列表
     */
    @Override
    public List<BusinessFlow> list(Map<String, Object> query) {
        Long projectId = toLong(query == null ? null : query.get("projectId"));
        if (projectId == null) throw new IllegalArgumentException("projectId is required");
        BusinessFlow filter = new BusinessFlow();
        filter.setProjectId(projectId);
        Map<String, Object> params = new HashMap<>();
        params.put("category", strOrNull(query.get("category")));
        String sortBy = String.valueOf(query.getOrDefault("sortBy", "update_time"));
        String sortOrder = String.valueOf(query.getOrDefault("sortOrder", "desc"));
        if (!Arrays.asList("create_time", "update_time", "name").contains(sortBy)) sortBy = "update_time";
        sortOrder = ("asc".equalsIgnoreCase(sortOrder) ? "asc" : "desc");
        params.put("orderBy", sortBy + " " + sortOrder);
        params.put("keyword", strOrNull(query.get("keyword")));
        return flowMapper.selectBusinessFlowListWithParams(filter, params);
    }

    /**
     * 创建业务流程
     *
     * @param flow 业务流程实体，需包含 projectId、name
     * @return 生成的主键ID
     */
    @Override
    public Long create(BusinessFlow flow) {
        if (flow == null || flow.getProjectId() == null) throw new IllegalArgumentException("projectId is required");
        if (isBlank(flow.getName())) throw new IllegalArgumentException("name is required");
        flow.setDelFlag("0");
        flowMapper.insertBusinessFlow(flow);
        return flow.getId();
    }

    /**
     * 获取业务流程详情
     *
     * @param flowId 业务流程ID
     * @return 业务流程详情
     */
    @Override
    public BusinessFlow detail(Long flowId) {
        if (flowId == null) throw new IllegalArgumentException("flowId is required");
        return flowMapper.selectBusinessFlowById(flowId);
    }

    /**
     * 更新业务流程
     *
     * @param flow 业务流程实体，需包含 id
     * @return 影响行数
     */
    @Override
    public int update(BusinessFlow flow) {
        if (flow == null || flow.getId() == null) throw new IllegalArgumentException("id is required");
        return flowMapper.updateBusinessFlow(flow);
    }

    /**
     * 删除业务流程
     *
     * @param flowId 业务流程ID
     * @return 影响行数
     */
    @Override
    public int remove(Long flowId) {
        if (flowId == null) throw new IllegalArgumentException("flowId is required");
        return flowMapper.deleteBusinessFlowById(flowId);
    }

    /**
     * AI 生成业务流程数据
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
     * 保存业务流程数据
     *
     * @param flowId 业务流程ID
     * @param data 待保存数据（示例字段：xml、previewSvg）
     * @return 影响行数
     */
    @Override
    public int saveData(Long flowId, Map<String, Object> data) {
        if (flowId == null) throw new IllegalArgumentException("flowId is required");
        if (data == null || data.isEmpty()) throw new IllegalArgumentException("data is required");
        BusinessFlow patch = new BusinessFlow();
        patch.setId(flowId);
        patch.setXml(strOrNull(data.get("xml")));
        patch.setPreviewSvg(strOrNull(data.get("previewSvg")));
        return flowMapper.updateBusinessFlow(patch);
    }

    private static boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
    private static Long toLong(Object v) { return v == null ? null : (v instanceof Number ? ((Number) v).longValue() : parseLong(String.valueOf(v))); }
    private static Long parseLong(String s) { try { return Long.parseLong(s); } catch (Exception e) { return null; } }
    private static String strOrNull(Object v) { return v == null ? null : String.valueOf(v); }
} 