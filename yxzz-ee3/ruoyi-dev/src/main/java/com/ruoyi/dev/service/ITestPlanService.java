package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.TestPlan;
import com.ruoyi.dev.domain.TestCase;

/**
 * 测试计划管理Service接口
 * 
 * @author ruoyi
 */
public interface ITestPlanService 
{
    /**
     * 分页查询测试计划列表
     * 
     * @param testPlan 查询条件
     * @return 测试计划列表（分页由Controller层startPage()处理）
     */
    public List<TestPlan> page(TestPlan testPlan);

    /**
     * 查询测试计划
     * 
     * @param id 测试计划主键
     * @return 测试计划
     */
    public TestPlan selectTestPlanById(Long id);

    /**
     * 查询测试计划详情（包含关联的测试用例）
     * 
     * @param id 测试计划主键
     * @return 测试计划详情
     */
    public TestPlan selectTestPlanDetailById(Long id);

    /**
     * 查询测试计划列表
     * 
     * @param testPlan 测试计划
     * @return 测试计划集合
     */
    public List<TestPlan> selectTestPlanList(TestPlan testPlan);

    /**
     * 新增测试计划
     * 
     * @param testPlan 测试计划
     * @return 生成的主键ID
     */
    public Long insertTestPlan(TestPlan testPlan);

    /**
     * 修改测试计划
     * 
     * @param testPlan 测试计划
     * @return 影响行数
     */
    public int updateTestPlan(TestPlan testPlan);

    /**
     * 批量删除测试计划
     * 
     * @param ids 需要删除的测试计划主键集合
     * @return 删除结果统计
     */
    public Map<String, Object> deleteTestPlanByIds(Long[] ids);

    /**
     * 删除测试计划信息
     * 
     * @param id 测试计划主键
     * @return 结果
     */
    public int deleteTestPlanById(Long id);

    /**
     * 关联测试用例
     * 
     * @param testPlanId 测试计划ID
     * @param testCaseIds 测试用例ID数组
     * @param replaceMode 是否替换模式
     * @return 关联结果
     */
    public Map<String, Object> bindTestCases(Long testPlanId, List<Long> testCaseIds, Boolean replaceMode);

    /**
     * 取消关联测试用例
     * 
     * @param testPlanId 测试计划ID
     * @param testCaseIds 测试用例ID数组
     * @return 取消关联结果
     */
    public Map<String, Object> unbindTestCases(Long testPlanId, Long[] testCaseIds);

    /**
     * 获取可关联的测试用例列表
     * 
     * @param projectId 项目ID
     * @param testPlanId 测试计划ID（如果提供，排除已关联的用例）
     * @param testCase 查询条件
     * @return 测试用例列表
     */
    public List<TestCase> selectAvailableTestCases(Long projectId, Long testPlanId, TestCase testCase);

    /**
     * 导出测试计划
     * 
     * @param ids 测试计划ID列表
     * @param projectId 项目ID
     * @param exportFormat 导出格式
     * @param includeTestCases 是否包含测试用例详情
     * @param includeStatistics 是否包含统计信息
     * @return 导出结果
     */
    public Map<String, Object> exportTestPlans(String ids, Long projectId, String exportFormat, 
                                              Boolean includeTestCases, Boolean includeStatistics);

    /**
     * 生成测试报告
     * 
     * @param testPlanId 测试计划ID
     * @param reportType 报告类型
     * @param exportFormat 导出格式
     * @param includeCharts 是否包含图表
     * @param customSections 自定义包含的报告章节
     * @return 报告生成结果
     */
    public Map<String, Object> generateReport(Long testPlanId, String reportType, String exportFormat,
                                            Boolean includeCharts, String[] customSections);

    /**
     * 检查计划名称在同一项目下是否重复
     * 
     * @param planName 计划名称
     * @param projectId 项目ID
     * @param excludeId 排除的测试计划ID（用于更新时排除自身）
     * @return 是否重复
     */
    public boolean checkPlanNameDuplicate(String planName, Long projectId, Long excludeId);

    /**
     * 获取测试计划统计信息
     * 
     * @param testPlanId 测试计划ID
     * @return 统计信息
     */
    public Map<String, Object> getTestPlanStatistics(Long testPlanId);
}
