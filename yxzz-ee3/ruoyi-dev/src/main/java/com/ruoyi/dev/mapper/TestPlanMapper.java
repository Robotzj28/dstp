package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.TestPlan;
import com.ruoyi.dev.domain.TestCase;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * 测试计划管理Mapper接口
 * 
 * @author ruoyi
 */
public interface TestPlanMapper 
{
    /**
     * 查询测试计划
     * 
     * @param id 测试计划主键
     * @return 测试计划
     */
    public TestPlan selectTestPlanById(Long id);

    /**
     * 查询测试计划列表
     * 
     * @param testPlan 测试计划
     * @return 测试计划集合
     */
    public List<TestPlan> selectTestPlanList(TestPlan testPlan);

    /**
     * 查询测试计划详情（包含关联的测试用例）
     * 
     * @param id 测试计划主键
     * @return 测试计划详情
     */
    public TestPlan selectTestPlanDetailById(Long id);

    /**
     * 新增测试计划
     * 
     * @param testPlan 测试计划
     * @return 结果
     */
    public int insertTestPlan(TestPlan testPlan);

    /**
     * 修改测试计划
     * 
     * @param testPlan 测试计划
     * @return 结果
     */
    public int updateTestPlan(TestPlan testPlan);

    /**
     * 删除测试计划
     * 
     * @param id 测试计划主键
     * @return 结果
     */
    public int deleteTestPlanById(Long id);

    /**
     * 批量删除测试计划
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTestPlanByIds(Long[] ids);

    /**
     * 根据项目ID查询测试计划列表
     * 
     * @param projectId 项目ID
     * @return 测试计划列表
     */
    public List<TestPlan> selectTestPlansByProjectId(@Param("projectId") Long projectId);

    /**
     * 检查计划名称在同一项目下是否重复
     * 
     * @param planName 计划名称
     * @param projectId 项目ID
     * @param excludeId 排除的测试计划ID（用于更新时排除自身）
     * @return 重复数量
     */
    public int checkPlanNameDuplicate(@Param("planName") String planName, 
                                    @Param("projectId") Long projectId, 
                                    @Param("excludeId") Long excludeId);

    /**
     * 获取可关联的测试用例列表
     * 
     * @param projectId 项目ID
     * @param testPlanId 测试计划ID（如果提供，排除已关联的用例）
     * @param testCase 查询条件
     * @return 测试用例列表
     */
    public List<TestCase> selectAvailableTestCases(@Param("projectId") Long projectId,
                                                  @Param("testPlanId") Long testPlanId,
                                                  @Param("testCase") TestCase testCase);

    /**
     * 查询测试计划关联的测试用例列表
     * 
     * @param testPlanId 测试计划ID
     * @return 测试用例列表
     */
    public List<TestCase> selectTestCasesByPlanId(@Param("testPlanId") Long testPlanId);

    /**
     * 统计测试计划关联的测试用例数量
     * 
     * @param testPlanId 测试计划ID
     * @return 统计信息
     */
    public Map<String, Integer> selectTestPlanStatistics(@Param("testPlanId") Long testPlanId);
}
