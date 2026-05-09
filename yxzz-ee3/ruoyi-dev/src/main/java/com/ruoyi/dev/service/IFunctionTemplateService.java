package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.FunctionTemplate;
import java.util.List;
import java.util.Map;

/**
 * 功能模板Service接口
 */
public interface IFunctionTemplateService {
    /**
     * 查询功能模板列表
     */
    List<FunctionTemplate> list(Map<String, Object> query);

    /**
     * 应用功能模板
     */
    Map<String, Object> apply(Map<String, Object> request);
}
