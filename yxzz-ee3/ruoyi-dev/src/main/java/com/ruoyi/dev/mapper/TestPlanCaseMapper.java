package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.TestPlanCase;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 测试计划用例关联Mapper接口
 * 
 * @author ruoyi
 */
public interface TestPlanCaseMapper 
{
    /**
     * 查询测试计划用例关联
     * 
     * @param id 测试计划用例关联主键
     * @return 测试计划用例关联
     */
    public TestPlanCase selectTestPlanCaseById(Long id);

    /**
     * 查询测试计划用例关联列表
     * 
     * @param testPlanCase 测试计划用例关联
     * @return 测试计划用例关联集合
     */
    public List<TestPlanCase> selectTestPlanCaseList(TestPlanCase testPlanCase);

    /**
     * 根据测试计划ID查询关联的测试用例
     * 
     * @param testPlanId 测试计划ID
     * @return 测试计划用例关联集合
     */
    public List<TestPlanCase> selectTestPlanCasesByPlanId(@Param("testPlanId") Long testPlanId);

    /**
     * 新增测试计划用例关联
     * 
     * @param testPlanCase 测试计划用例关联
     * @return 结果
     */
    public int insertTestPlanCase(TestPlanCase testPlanCase);

    /**
     * 批量新增测试计划用例关联
     * 
     * @param testPlanCases 测试计划用例关联列表
     * @return 结果
     */
    public int insertTestPlanCaseBatch(@Param("testPlanCases") List<TestPlanCase> testPlanCases);

    /**
     * 修改测试计划用例关联
     * 
     * @param testPlanCase 测试计划用例关联
     * @return 结果
     */
    public int updateTestPlanCase(TestPlanCase testPlanCase);

    /**
     * 删除测试计划用例关联
     * 
     * @param id 测试计划用例关联主键
     * @return 结果
     */
    public int deleteTestPlanCaseById(Long id);

    /**
     * 批量删除测试计划用例关联
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTestPlanCaseByIds(Long[] ids);

    /**
     * 根据测试计划ID删除关联关系
     * 
     * @param testPlanId 测试计划ID
     * @return 结果
     */
    public int deleteTestPlanCaseByPlanId(@Param("testPlanId") Long testPlanId);

    /**
     * 删除指定测试计划的指定测试用例关联
     * 
     * @param testPlanId 测试计划ID
     * @param testCaseIds 测试用例ID数组
     * @return 结果
     */
    public int deleteTestPlanCaseByPlanIdAndCaseIds(@Param("testPlanId") Long testPlanId, 
                                                   @Param("testCaseIds") Long[] testCaseIds);

    /**
     * 检查测试计划用例关联是否存在
     * 
     * @param testPlanId 测试计划ID
     * @param testCaseId 测试用例ID
     * @return 存在数量
     */
    public int checkTestPlanCaseExists(@Param("testPlanId") Long testPlanId, 
                                     @Param("testCaseId") Long testCaseId);
}
