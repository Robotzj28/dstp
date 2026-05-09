package com.ruoyi.dev.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.dev.mapper.TestStepMapper;
import com.ruoyi.dev.domain.TestStep;
import com.ruoyi.dev.service.ITestStepService;
import static com.ruoyi.dev.service.impl.BaseServiceUtils.*;

/**
 * 测试步骤Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class TestStepServiceImpl implements ITestStepService 
{
    @Autowired
    private TestStepMapper testStepMapper;

    /**
     * 查询测试步骤
     * 
     * @param id 测试步骤主键
     * @return 测试步骤
     */
    @Override
    public TestStep selectTestStepById(Long id)
    {
        requireNonNull(id, "id");
        return testStepMapper.selectTestStepById(id);
    }

    /**
     * 查询测试步骤列表
     * 
     * @param testStep 测试步骤
     * @return 测试步骤
     */
    @Override
    public List<TestStep> selectTestStepList(TestStep testStep)
    {
        return testStepMapper.selectTestStepList(testStep);
    }

    /**
     * 根据测试用例ID查询测试步骤列表
     * 
     * @param testCaseId 测试用例ID
     * @return 测试步骤集合
     */
    @Override
    public List<TestStep> selectTestStepsByTestCaseId(Long testCaseId)
    {
        requireNonNull(testCaseId, "testCaseId");
        return testStepMapper.selectTestStepsByTestCaseId(testCaseId);
    }

    /**
     * 新增测试步骤
     * 
     * @param testStep 测试步骤
     * @return 结果
     */
    @Override
    public int insertTestStep(TestStep testStep)
    {
        if (testStep == null) {
            throw new IllegalArgumentException("测试步骤不能为空");
        }
        requireNonNull(testStep.getTestCaseId(), "testCaseId");
        requireNonNull(testStep.getStepNumber(), "stepNumber");
        requireNonBlank(testStep.getAction(), "action");
        requireNonBlank(testStep.getExpected(), "expected");

        testStep.setCreateTime(new Date());
        testStep.setUpdateTime(new Date());
        
        return testStepMapper.insertTestStep(testStep);
    }

    /**
     * 批量保存测试步骤
     * 
     * @param testCaseId 测试用例ID
     * @param testSteps 测试步骤列表
     * @return 保存的步骤数量
     */
    @Override
    @Transactional
    public int batchSaveTestSteps(Long testCaseId, List<TestStep> testSteps)
    {
        requireNonNull(testCaseId, "testCaseId");
        
        if (testSteps == null || testSteps.isEmpty()) {
            return 0;
        }

        // 设置测试用例ID和时间戳
        Date now = new Date();
        for (TestStep testStep : testSteps) {
            testStep.setTestCaseId(testCaseId);
            if (testStep.getCreateTime() == null) {
                testStep.setCreateTime(now);
            }
            testStep.setUpdateTime(now);
        }

        return testStepMapper.batchInsertTestSteps(testSteps);
    }

    /**
     * 修改测试步骤
     * 
     * @param testStep 测试步骤
     * @return 结果
     */
    @Override
    public int updateTestStep(TestStep testStep)
    {
        if (testStep == null || testStep.getId() == null) {
            throw new IllegalArgumentException("id is required");
        }

        testStep.setUpdateTime(new Date());
        return testStepMapper.updateTestStep(testStep);
    }

    /**
     * 批量删除测试步骤
     * 
     * @param ids 需要删除的测试步骤主键
     * @return 结果
     */
    @Override
    public int deleteTestStepByIds(Long[] ids)
    {
        if (ids == null || ids.length == 0) {
            throw new IllegalArgumentException("删除ID列表不能为空");
        }
        return testStepMapper.deleteTestStepByIds(ids);
    }

    /**
     * 删除测试步骤信息
     * 
     * @param id 测试步骤主键
     * @return 结果
     */
    @Override
    public int deleteTestStepById(Long id)
    {
        requireNonNull(id, "id");
        return testStepMapper.deleteTestStepById(id);
    }

    /**
     * 根据测试用例ID删除测试步骤
     * 
     * @param testCaseId 测试用例ID
     * @return 结果
     */
    @Override
    public int deleteTestStepsByTestCaseId(Long testCaseId)
    {
        requireNonNull(testCaseId, "testCaseId");
        return testStepMapper.deleteTestStepsByTestCaseId(testCaseId);
    }
}
