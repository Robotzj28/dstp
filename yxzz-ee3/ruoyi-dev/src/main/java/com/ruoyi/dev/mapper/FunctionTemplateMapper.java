package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.FunctionTemplate;
import java.util.List;
import java.util.Map;

/**
 * 功能模板Mapper接口
 */
public interface FunctionTemplateMapper {
    /**
     * 查询功能模板列表
     */
    List<FunctionTemplate> selectFunctionTemplateList(Map<String, Object> query);

    /**
     * 根据ID查询功能模板
     */
    FunctionTemplate selectFunctionTemplateById(Long id);

    /**
     * 新增功能模板
     */
    int insertFunctionTemplate(FunctionTemplate functionTemplate);

    /**
     * 修改功能模板
     */
    int updateFunctionTemplate(FunctionTemplate functionTemplate);

    /**
     * 删除功能模板
     */
    int deleteFunctionTemplateById(Long id);

    /**
     * 更新使用次数
     */
    int updateUsageCount(Long id);
}
