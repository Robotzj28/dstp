package com.ruoyi.dev.service;

import java.util.List;
import com.ruoyi.dev.domain.TestStep;

/**
 * 测试步骤Service接口
 * 
 * @author ruoyi
 */
public interface ITestStepService 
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
    public List<TestStep> selectTestStepsByTestCaseId(Long testCaseId);

    /**
     * 新增测试步骤
     * 
     * @param testStep 测试步骤
     * @return 结果
     */
    public int insertTestStep(TestStep testStep);

    /**
     * 批量保存测试步骤
     * 
     * @param testCaseId 测试用例ID
     * @param testSteps 测试步骤列表
     * @return 保存的步骤数量
     */
    public int batchSaveTestSteps(Long testCaseId, List<TestStep> testSteps);

    /**
     * 修改测试步骤
     * 
     * @param testStep 测试步骤
     * @return 结果
     */
    public int updateTestStep(TestStep testStep);

    /**
     * 批量删除测试步骤
     * 
     * @param ids 需要删除的测试步骤主键集合
     * @return 结果
     */
    public int deleteTestStepByIds(Long[] ids);

    /**
     * 删除测试步骤信息
     * 
     * @param id 测试步骤主键
     * @return 结果
     */
    public int deleteTestStepById(Long id);

    /**
     * 根据测试用例ID删除测试步骤
     * 
     * @param testCaseId 测试用例ID
     * @return 结果
     */
    public int deleteTestStepsByTestCaseId(Long testCaseId);
}
