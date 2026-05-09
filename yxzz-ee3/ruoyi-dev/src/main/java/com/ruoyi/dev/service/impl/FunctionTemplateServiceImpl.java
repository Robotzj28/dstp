package com.ruoyi.dev.service.impl;

import com.ruoyi.dev.domain.FunctionTemplate;
import com.ruoyi.dev.mapper.FunctionTemplateMapper;
import com.ruoyi.dev.service.IFunctionTemplateService;
import com.ruoyi.dev.utils.BaseServiceUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.DateUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 功能模板Service业务层处理
 */
@Service
public class FunctionTemplateServiceImpl implements IFunctionTemplateService {

    @Autowired
    private FunctionTemplateMapper templateMapper;

    @Override
    public List<FunctionTemplate> list(Map<String, Object> query) {
        return templateMapper.selectFunctionTemplateList(query);
    }

    @Override
    public Map<String, Object> apply(Map<String, Object> request) {
        // 验证必要参数
        BaseServiceUtils.requireNonNull(request.get("projectId"), "项目ID不能为空");
        BaseServiceUtils.requireNonNull(request.get("templateId"), "模板ID不能为空");
        
        Long templateId = ((Number) request.get("templateId")).longValue();
        
        // 获取模板信息
        FunctionTemplate template = templateMapper.selectFunctionTemplateById(templateId);
        if (template == null) {
            throw new RuntimeException("模板不存在");
        }
        
        // 解析模板数据并应用到项目
        // 这里简化处理，实际应该解析template.getTemplateData()中的JSON数据
        int appliedCount = 0;
        
        // TODO: 实现完整的模板应用逻辑
        // 1. 解析模板数据（JSON格式）
        // 2. 根据选择项应用模板
        // 3. 处理编码和名称前缀
        // 4. 创建功能项、模块、菜单等
        
        // 更新模板使用次数
        template.setUsageCount(template.getUsageCount() + 1);
        template.setUpdateTime(DateUtils.getNowDate());
        templateMapper.updateFunctionTemplate(template);
        
        Map<String, Object> result = new HashMap<>();
        result.put("appliedCount", appliedCount);
        result.put("createdIds", new ArrayList<>());
        result.put("skippedCount", 0);
        result.put("mapping", new HashMap<>());
        
        return result;
    }
}