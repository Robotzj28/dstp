package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.TestReport;
import java.util.List;
import java.util.Map;

public interface ITestReportService {
    /** 列表查询 */
    List<TestReport> list(Map<String, Object> query);

    /** 详情 */
    TestReport detail(Long id);

    /** 创建 */
    Long create(TestReport report);

    /** 更新 */
    void update(TestReport report);

    /** 删除单个 */
    int remove(Long id);

    /** 批量删除 */
    int removeByIds(Long[] ids);
}