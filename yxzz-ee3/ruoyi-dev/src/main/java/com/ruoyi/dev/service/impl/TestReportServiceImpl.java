package com.ruoyi.dev.service.impl;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.TestCase;
import com.ruoyi.dev.domain.TestReport;
import com.ruoyi.dev.mapper.TestReportMapper;
import com.ruoyi.dev.service.ITestCaseService;
import com.ruoyi.dev.service.ITestReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@Transactional
public class TestReportServiceImpl implements ITestReportService {

    @Autowired
    private TestReportMapper testReportMapper;

    @Autowired
    private ITestCaseService testCaseService;

    @Override
    public List<TestReport> list(Map<String, Object> query) {
        return testReportMapper.selectTestReportList(query);
    }

    @Override
    public TestReport detail(Long id) {
        if (id == null) {
            throw new ServiceException("ID不能为空", 61001);
        }
        return testReportMapper.selectTestReportById(id);
    }

    @Override
    public Long create(TestReport report) {
        if (report == null) {
            throw new ServiceException("请求体不能为空");
        }
        if (report.getProjectId() == null) {
            throw new ServiceException("项目ID不能为空", 61005);
        }
        if (report.getTestCaseId() == null) {
            throw new ServiceException("测试用例不存在", 61002);
        }
        report.setCreateBy(SecurityUtils.getUsername());
        report.setCreateTime(DateUtils.getNowDate());
        report.setUpdateBy(SecurityUtils.getUsername());
        report.setUpdateTime(DateUtils.getNowDate());
        report.setDelFlag("0");
        testReportMapper.insertTestReport(report);
        return report.getId();
    }

    @Override
    public void update(TestReport report) {
        if (report == null || report.getId() == null) {
            throw new ServiceException("ID不能为空", 61001);
        }
        report.setUpdateBy(SecurityUtils.getUsername());
        report.setUpdateTime(DateUtils.getNowDate());
        testReportMapper.updateTestReport(report);
    }

    @Override
    public int remove(Long id) {
        if (id == null) {
            throw new ServiceException("ID不能为空", 61001);
        }
        return testReportMapper.deleteTestReportById(id);
    }

    @Override
    public int removeByIds(Long[] ids) {
        if (ids == null || ids.length == 0) {
            return 0;
        }
        return testReportMapper.deleteTestReportByIds(ids);
    }
}