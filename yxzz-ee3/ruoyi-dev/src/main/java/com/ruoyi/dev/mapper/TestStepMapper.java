package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.TestStep;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 测试步骤Mapper接口
 * 
 * @author ruoyi
 */
public interface TestStepMapper 
{
    /**
     * 查询测试步骤
     * 
     * @param id 测试步骤主键
     * @return 测试步骤
     */
    public TestStep selectTestStepById(Long id);

    /**
     * 查询测试步骤列表
     * 
     * @param testStep 测试步骤
     * @return 测试步骤集合
     */
    public List<TestStep> selectTestStepList(TestStep testStep);

    /**
     * 根据测试用例ID查询测试步骤列表
     * 
     * @param testCaseId 测试用例ID
     * @return 测试步骤集合
     */
    public List<TestStep> selectTestStepsByTestCaseId(@Param("testCaseId") Long testCaseId);

    /**
     * 新增测试步骤
     * 
     * @param testStep 测试步骤
     * @return 结果
     */
    public int insertTestStep(TestStep testStep);

    /**
     * 批量新增测试步骤
     * 
     * @param testSteps 测试步骤列表
     * @return 结果
     */
    public int batchInsertTestSteps(@Param("testSteps") List<TestStep> testSteps);

    /**
     * 修改测试步骤
     * 
     * @param testStep 测试步骤
     * @return 结果
     */
    public int updateTestStep(TestStep testStep);

    /**
     * 删除测试步骤
     * 
     * @param id 测试步骤主键
     * @return 结果
     */
    public int deleteTestStepById(Long id);

    /**
     * 批量删除测试步骤
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTestStepByIds(Long[] ids);

    /**
     * 根据测试用例ID删除测试步骤
     * 
     * @param testCaseId 测试用例ID
     * @return 结果
     */
    public int deleteTestStepsByTestCaseId(@Param("testCaseId") Long testCaseId);
}
