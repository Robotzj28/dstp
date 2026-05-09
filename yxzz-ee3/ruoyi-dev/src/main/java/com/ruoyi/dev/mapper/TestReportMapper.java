package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.TestReport;
import java.util.List;
import java.util.Map;

public interface TestReportMapper {
    /**
     * 根据ID查询测试报告
     */
    TestReport selectTestReportById(Long id);

    /**
     * 查询测试报告列表（带查询参数）
     */
    List<TestReport> selectTestReportList(Map<String, Object> params);

    /**
     * 新增测试报告
     */
    int insertTestReport(TestReport report);

    /**
     * 更新测试报告
     */
    int updateTestReport(TestReport report);

    /**
     * 逻辑删除单个测试报告
     */
    int deleteTestReportById(Long id);

    /**
     * 批量逻辑删除测试报告
     */
    int deleteTestReportByIds(Long[] ids);
}