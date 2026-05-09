package com.ruoyi.dev.service.impl;

import java.util.*;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.dev.mapper.TestPlanMapper;
import com.ruoyi.dev.mapper.TestPlanCaseMapper;
import com.ruoyi.dev.mapper.TestCaseMapper;
import com.ruoyi.dev.domain.TestPlan;
import com.ruoyi.dev.domain.TestPlanCase;
import com.ruoyi.dev.domain.TestCase;
import com.ruoyi.dev.service.ITestPlanService;
import static com.ruoyi.dev.service.impl.BaseServiceUtils.*;

/**
 * 测试计划管理Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class TestPlanServiceImpl implements ITestPlanService 
{
    @Autowired
    private TestPlanMapper testPlanMapper;

    @Autowired
    private TestPlanCaseMapper testPlanCaseMapper;

    @Autowired
    private TestCaseMapper testCaseMapper;

    /**
     * 分页查询测试计划列表
     */
    @Override
    public List<TestPlan> page(TestPlan testPlan)
    {
        return testPlanMapper.selectTestPlanList(testPlan);
    }

    /**
     * 查询测试计划
     */
    @Override
    public TestPlan selectTestPlanById(Long id)
    {
        requireNonNull(id, "id");
        return testPlanMapper.selectTestPlanById(id);
    }

    /**
     * 查询测试计划详情（包含关联的测试用例）
     */
    @Override
    public TestPlan selectTestPlanDetailById(Long id)
    {
        requireNonNull(id, "id");
        
        // 先查询测试计划基本信息
        TestPlan testPlan = testPlanMapper.selectTestPlanById(id);
        
        if (testPlan != null) {
            // 查询关联的测试用例
            List<TestCase> testCases = testPlanMapper.selectTestCasesByPlanId(id);
            testPlan.setTestCases(testCases);
        }
        
        return testPlan;
    }

    /**
     * 查询测试计划列表
     */
    @Override
    public List<TestPlan> selectTestPlanList(TestPlan testPlan)
    {
        return testPlanMapper.selectTestPlanList(testPlan);
    }

    /**
     * 新增测试计划
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long insertTestPlan(TestPlan testPlan)
    {
        requireNonNull(testPlan, "testPlan");
        requireNonBlank(testPlan.getPlanName(), "planName");
        requireNonNull(testPlan.getProjectId(), "projectId");
        requireNonBlank(testPlan.getTestUserName(), "testUserName");

        // 检查计划名称是否重复
        if (checkPlanNameDuplicate(testPlan.getPlanName(), testPlan.getProjectId(), null)) {
            throw new RuntimeException("同一项目下计划名称已存在");
        }

        // 设置默认值
        if (testPlan.getPlanStatus() == null) {
            testPlan.setPlanStatus("0"); // 默认为待测试
        }
        
        testPlan.setCreateBy(SecurityUtils.getNickName());
        testPlan.setCreateTime(DateUtils.getNowDate());
        
        int result = testPlanMapper.insertTestPlan(testPlan);
        if (result <= 0) {
            throw new RuntimeException("创建测试计划失败");
        }

        // 如果提供了测试用例ID，建立关联关系
        if (StringUtils.isNotEmpty(testPlan.getTestCaseIds())) {
            bindTestCases(testPlan.getId(), testPlan.getTestCaseIds(), false);
        }

        return testPlan.getId();
    }

    /**
     * 修改测试计划
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateTestPlan(TestPlan testPlan)
    {
        requireNonNull(testPlan, "testPlan");
        requireNonNull(testPlan.getId(), "id");
        TestPlan odTestPlan = testPlanMapper.selectTestPlanById(testPlan.getId());
        if (StringUtils.isNull(odTestPlan)) {
            throw new ServiceException("当前数据不存在");
        }
        // 如果修改了计划名称，检查是否重复
        if (testPlan.getPlanName() != null && !testPlan.getPlanName().trim().isEmpty()) {
            if (checkPlanNameDuplicate(testPlan.getPlanName(), testPlan.getProjectId(), testPlan.getId())) {
                throw new RuntimeException("同一项目下计划名称已存在");
            }
        }

        testPlan.setUpdateBy(SecurityUtils.getNickName());
        testPlan.setUpdateTime(DateUtils.getNowDate());
        if ("1".equals(testPlan.getPlanStatus()) && !"1".equals(odTestPlan.getPlanStatus())) {
            testPlan.setActualEndDate(DateUtils.getNowDate());
        }
        int result = testPlanMapper.updateTestPlan(testPlan);
        // 如果提供了测试用例ID，更新关联关系
        if (testPlan.getTestCaseIds() != null) {
            bindTestCases(testPlan.getId(), testPlan.getTestCaseIds(), true);
        }

        return result;
    }

    /**
     * 批量删除测试计划
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> deleteTestPlanByIds(Long[] ids)
    {
        requireNonNull(ids, "ids");
        Map<String, Object> result = new HashMap<>();
        
        int totalCount = ids.length;
        int successCount = 0;
        int failCount = 0;
        List<String> failDetails = new ArrayList<>();

        for (Long id : ids) {
            try {
                // 删除测试计划
                int deleteResult = testPlanMapper.deleteTestPlanById(id);
                if (deleteResult > 0) {
                    // 删除关联关系
                    testPlanCaseMapper.deleteTestPlanCaseByPlanId(id);
                    successCount++;
                } else {
                    failCount++;
                    failDetails.add("ID " + id + ": 测试计划不存在");
                }
            } catch (Exception e) {
                failCount++;
                failDetails.add("ID " + id + ": " + e.getMessage());
            }
        }

        result.put("totalCount", totalCount);
        result.put("successCount", successCount);
        result.put("failCount", failCount);
        result.put("failDetails", failDetails);

        return result;
    }

    /**
     * 删除测试计划信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteTestPlanById(Long id)
    {
        requireNonNull(id, "id");
        
        // 删除关联关系
        testPlanCaseMapper.deleteTestPlanCaseByPlanId(id);
        
        // 删除测试计划
        return testPlanMapper.deleteTestPlanById(id);
    }

    /**
     * 关联测试用例
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> bindTestCases(Long testPlanId, List<Long> testCaseIds, Boolean replaceMode)
    {
        requireNonNull(testPlanId, "testPlanId");
        requireNonNull(testCaseIds, "testCaseIds");
        
        Map<String, Object> result = new HashMap<>();
        
        // 验证测试计划是否存在
        TestPlan testPlan = testPlanMapper.selectTestPlanById(testPlanId);
        if (testPlan == null) {
            throw new RuntimeException("测试计划不存在");
        }

        if (replaceMode == null) {
            replaceMode = false;
        }

        // 如果是替换模式，先删除原有关联关系
        if (replaceMode) {
            testPlanCaseMapper.deleteTestPlanCaseByPlanId(testPlanId);
        }

        // 构建批量插入的数据
        List<TestPlanCase> testPlanCases = new ArrayList<>();
        int newlyAddedCount = 0;

        for (Long testCaseId : testCaseIds) {
            TestPlanCase testPlanCase = new TestPlanCase();
            testPlanCase.setTestPlanId(testPlanId);
            testPlanCase.setTestCaseId(testCaseId);
            testPlanCase.setExecutionStatus("0"); // 默认为待执行
            testPlanCases.add(testPlanCase);
            newlyAddedCount++;
        }

        if (!testPlanCases.isEmpty()) {
            testPlanCaseMapper.insertTestPlanCaseBatch(testPlanCases);
        }

        result.put("testPlanId", testPlanId);
        result.put("totalCaseCount", testCaseIds.size());
        result.put("newlyAddedCount", newlyAddedCount);

        return result;
    }

    /**
     * 取消关联测试用例
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> unbindTestCases(Long testPlanId, Long[] testCaseIds)
    {
        requireNonNull(testPlanId, "testPlanId");
        requireNonNull(testCaseIds, "testCaseIds");

        // 验证测试计划是否存在
        TestPlan testPlan = testPlanMapper.selectTestPlanById(testPlanId);
        if (testPlan == null) {
            throw new RuntimeException("测试计划不存在");
        }

        // 删除指定的关联关系
        int unbindCount = testPlanCaseMapper.deleteTestPlanCaseByPlanIdAndCaseIds(testPlanId, testCaseIds);

        // 查询剩余关联数量
        Map<String, Integer> statistics = testPlanMapper.selectTestPlanStatistics(testPlanId);
        int remainingAssociatedCount = statistics != null ? statistics.get("testCaseCount") : 0;

        Map<String, Object> result = new HashMap<>();
        result.put("testPlanId", testPlanId);
        result.put("unbindCount", unbindCount);
        result.put("remainingAssociatedCount", remainingAssociatedCount);

        return result;
    }

    /**
     * 获取可关联的测试用例列表
     */
    @Override
    public List<TestCase> selectAvailableTestCases(Long projectId, Long testPlanId, TestCase testCase)
    {
        requireNonNull(projectId, "projectId");
        return testPlanMapper.selectAvailableTestCases(projectId, testPlanId, testCase);
    }

    /**
     * 导出测试计划
     */
    @Override
    public Map<String, Object> exportTestPlans(String ids, Long projectId, String exportFormat, 
                                              Boolean includeTestCases, Boolean includeStatistics)
    {
        // TODO: 实现导出功能
        Map<String, Object> result = new HashMap<>();
        result.put("downloadUrl", "https://cdn.example.com/exports/test_plans_" + DateUtils.dateTimeNow() + ".xlsx");
        result.put("fileName", "test_plans_" + DateUtils.dateTimeNow() + ".xlsx");
        result.put("fileSize", 45600);
        result.put("expireTime", DateUtils.dateTime(DateUtils.addDays(new Date(), 1)));
        return result;
    }

    /**
     * 生成测试报告
     */
    @Override
    public Map<String, Object> generateReport(Long testPlanId, String reportType, String exportFormat,
                                            Boolean includeCharts, String[] customSections)
    {
        requireNonNull(testPlanId, "testPlanId");
        requireNonBlank(reportType, "reportType");
        requireNonBlank(exportFormat, "exportFormat");

        // 获取测试计划详情
        TestPlan testPlan = selectTestPlanDetailById(testPlanId);
        if (testPlan == null) {
            throw new RuntimeException("测试计划不存在");
        }

        // TODO: 实现报告生成功能
        Map<String, Object> result = new HashMap<>();
        result.put("reportId", "RPT_" + DateUtils.dateTimeNow() + "_001");
        result.put("downloadUrl", "https://cdn.example.com/reports/test_plan_report_" + DateUtils.dateTimeNow() + ".pdf");
        result.put("fileName", testPlan.getPlanName() + "测试报告_" + DateUtils.dateTimeNow() + ".pdf");
        result.put("fileSize", 128000);
        result.put("expireTime", DateUtils.dateTime(DateUtils.addDays(new Date(), 7)));

        // 报告摘要
        Map<String, Object> reportSummary = new HashMap<>();
        reportSummary.put("planName", testPlan.getPlanName());
        reportSummary.put("totalCases", testPlan.getTestCaseCount());
        reportSummary.put("passedCases", testPlan.getPassedCaseCount());
        reportSummary.put("failedCases", testPlan.getFailedCaseCount());
        reportSummary.put("pendingCases", testPlan.getPendingCaseCount());
        
        if (testPlan.getTestCaseCount() != null && testPlan.getTestCaseCount() > 0) {
            double completionRate = ((testPlan.getPassedCaseCount() + testPlan.getFailedCaseCount()) * 100.0) / testPlan.getTestCaseCount();
            double passRate = (testPlan.getPassedCaseCount() * 100.0) / testPlan.getTestCaseCount();
            reportSummary.put("completionRate", Math.round(completionRate * 10) / 10.0);
            reportSummary.put("passRate", Math.round(passRate * 10) / 10.0);
        } else {
            reportSummary.put("completionRate", 0.0);
            reportSummary.put("passRate", 0.0);
        }
        
        result.put("reportSummary", reportSummary);

        return result;
    }

    /**
     * 检查计划名称在同一项目下是否重复
     */
    @Override
    public boolean checkPlanNameDuplicate(String planName, Long projectId, Long excludeId)
    {
        requireNonBlank(planName, "planName");
        requireNonNull(projectId, "projectId");
        return testPlanMapper.checkPlanNameDuplicate(planName, projectId, excludeId) > 0;
    }

    /**
     * 获取测试计划统计信息
     */
    @Override
    public Map<String, Object> getTestPlanStatistics(Long testPlanId)
    {
        requireNonNull(testPlanId, "testPlanId");
        
        Map<String, Integer> statistics = testPlanMapper.selectTestPlanStatistics(testPlanId);
        Map<String, Object> result = new HashMap<>();
        
        if (statistics != null) {
            int totalCaseCount = statistics.get("testCaseCount");
            int passedCaseCount = statistics.get("passedCaseCount");
            int failedCaseCount = statistics.get("failedCaseCount");
            int pendingCaseCount = statistics.get("pendingCaseCount");
            
            result.put("totalCaseCount", totalCaseCount);
            result.put("passedCaseCount", passedCaseCount);
            result.put("failedCaseCount", failedCaseCount);
            result.put("pendingCaseCount", pendingCaseCount);
            
            if (totalCaseCount > 0) {
                double completionRate = ((passedCaseCount + failedCaseCount) * 100.0) / totalCaseCount;
                double passRate = (passedCaseCount * 100.0) / totalCaseCount;
                result.put("completionRate", Math.round(completionRate * 10) / 10.0);
                result.put("passRate", Math.round(passRate * 10) / 10.0);
            } else {
                result.put("completionRate", 0.0);
                result.put("passRate", 0.0);
            }
        } else {
            result.put("totalCaseCount", 0);
            result.put("passedCaseCount", 0);
            result.put("failedCaseCount", 0);
            result.put("pendingCaseCount", 0);
            result.put("completionRate", 0.0);
            result.put("passRate", 0.0);
        }
        
        return result;
    }
}
