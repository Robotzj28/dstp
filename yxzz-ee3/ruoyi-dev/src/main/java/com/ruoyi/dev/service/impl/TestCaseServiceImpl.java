package com.ruoyi.dev.service.impl;

import java.util.*;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.dev.domain.dto.BatchCreateCaseRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.dev.mapper.TestCaseMapper;
import com.ruoyi.dev.domain.TestCase;
import com.ruoyi.dev.domain.TestStep;
import com.ruoyi.dev.service.ITestCaseService;
import com.ruoyi.dev.service.ITestStepService;
import static com.ruoyi.dev.service.impl.BaseServiceUtils.*;

/**
 * 测试用例管理Service业务层处理
 * 
 * @author ruoyi
 */
@Service
@Transactional
public class TestCaseServiceImpl implements ITestCaseService 
{
    @Autowired
    private TestCaseMapper testCaseMapper;

    @Autowired
    private ITestStepService testStepService;

    /**
     * 分页查询测试用例列表
     * 
     * @param projectId 项目ID
     * @param functionPoints 功能点名称
     * @param menuName 菜单名称
     * @param testType 测试类型
     * @param status 状态
     * @param operateUserName 维护人姓名
     * @return 测试用例列表（分页由Controller层startPage()处理）
     */
    @Override
    public List<TestCase> page(TestCase testCase)
    {
        return testCaseMapper.selectTestCaseList(testCase);
    }

    /**
     * 查询测试用例
     * 
     * @param id 测试用例主键
     * @return 测试用例
     */
    @Override
    public TestCase selectTestCaseById(Long id)
    {
        requireNonNull(id, "id");
        TestCase testCase = testCaseMapper.selectTestCaseById(id);
        
        // 查询测试步骤信息
        if (testCase != null) {
            List<TestStep> testSteps = testStepService.selectTestStepsByTestCaseId(id);
            testCase.setTestSteps(testSteps);
        }
        
        return testCase;
    }

    /**
     * 查询测试用例列表
     * 
     * @param testCase 测试用例
     * @return 测试用例
     */
    @Override
    public List<TestCase> selectTestCaseList(TestCase testCase)
    {
        return testCaseMapper.selectTestCaseList(testCase);
    }

    /**
     * 新增测试用例
     * 
     * @param testCase 测试用例
     * @return 生成的主键ID
     */
    @Override
    @Transactional
    public Long insertTestCase(TestCase testCase)
    {
        if (testCase == null) {
            throw new IllegalArgumentException("测试用例不能为空");
        }

        // 设置默认值
        if (isBlank(testCase.getStatus())) {
            testCase.setStatus("0"); // 默认待测试
        }

        // 设置BaseEntity字段
        testCase.setDelFlag("0");
        testCase.setCreateBy(SecurityUtils.getNickName());
        testCase.setCreateTime(DateUtils.getNowDate());

        // 插入测试用例
        testCaseMapper.insertTestCase(testCase);
        Long testCaseId = testCase.getId();

        // 批量保存测试步骤
        if (testCase.getTestSteps() != null && !testCase.getTestSteps().isEmpty()) {
            testStepService.batchSaveTestSteps(testCaseId, testCase.getTestSteps());
        }

        return testCaseId;
    }

    /**
     * 批量新增
     * @param request
     */
    @Override
    public void batchAdd(BatchCreateCaseRequest request) {
        if (request == null) {
            throw new ServiceException("请求参数不能为空");
        }
        List<TestCase> testCaseList = request.getTestCaseList();
        if (testCaseList == null) {
            throw new ServiceException("测试用例不能为空");
        }
        Long projectId = request.getProjectId();
        if (projectId == null) {
            throw new ServiceException("项目ID不能为空");
        }

        try {
            for (TestCase testCase:testCaseList
            ) {
                // 设置默认值
                if (isBlank(testCase.getStatus())) {
                    testCase.setStatus("0"); // 默认待测试
                }
                // 设置BaseEntity字段
                testCase.setProjectId(projectId);
                testCase.setDelFlag("0");
                testCase.setCreateBy(SecurityUtils.getNickName());
                testCase.setCreateTime(DateUtils.getNowDate());

                // 插入测试用例
                testCaseMapper.insertTestCase(testCase);
                Long testCaseId = testCase.getId();

                // 批量保存测试步骤
                if (testCase.getTestSteps() != null && !testCase.getTestSteps().isEmpty()) {
                    testStepService.batchSaveTestSteps(testCaseId, testCase.getTestSteps());
                }
            }
        }catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * 修改测试用例
     * 
     * @param testCase 测试用例
     * @return 影响行数
     */
    @Override
    @Transactional
    public int updateTestCase(TestCase testCase)
    {
        if (testCase == null || testCase.getId() == null) {
            throw new IllegalArgumentException("测试用例ID不能为空");
        }

        // 设置BaseEntity字段
        testCase.setUpdateBy(SecurityUtils.getNickName());
        testCase.setUpdateTime(DateUtils.getNowDate());

        // 如果包含测试步骤信息，批量维护测试步骤
        if (testCase.getTestSteps() != null) {
            Long testCaseId = testCase.getId();
            
            // 先删除原有的测试步骤
            testStepService.deleteTestStepsByTestCaseId(testCaseId);
            
            // 批量新增新的测试步骤
            if (!testCase.getTestSteps().isEmpty()) {
                testStepService.batchSaveTestSteps(testCaseId, testCase.getTestSteps());
            }
        }

        return testCaseMapper.updateTestCase(testCase);
    }

    /**
     * 批量删除测试用例
     * 
     * @param ids 需要删除的测试用例主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteTestCaseByIds(Long[] ids)
    {
        if (ids == null || ids.length == 0) {
            throw new IllegalArgumentException("删除ID列表不能为空");
        }

        // 删除关联的测试步骤
        for (Long id : ids) {
            testStepService.deleteTestStepsByTestCaseId(id);
        }

        return testCaseMapper.deleteTestCaseByIds(ids);
    }

    /**
     * 删除测试用例信息
     * 
     * @param id 测试用例主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteTestCaseById(Long id)
    {
        requireNonNull(id, "id");

        // 删除关联的测试步骤
        testStepService.deleteTestStepsByTestCaseId(id);

        return testCaseMapper.deleteTestCaseById(id);
    }

    /**
     * 批量导入测试用例
     * 
     * @param targetMenuId 目标菜单ID
     * @param importType 导入类型
     * @param fileData 导入文件数据
     * @param overwriteMode 覆盖模式
     * @return 导入结果
     */
    @Override
    public Map<String, Object> batchImportTestCases(Long targetMenuId, String importType, 
                                                   String fileData, String overwriteMode)
    {
        requireNonNull(targetMenuId, "targetMenuId");
        requireNonBlank(importType, "importType");
        requireNonBlank(fileData, "fileData");

        Map<String, Object> result = new HashMap<>();
        
        // TODO: 实现具体的导入逻辑
        // 根据importType解析不同格式的测试用例定义文件
        // 验证导入数据的格式和完整性
        // 根据overwriteMode处理重复的测试用例
        // 批量创建测试用例记录
        
        result.put("totalCount", 0);
        result.put("successCount", 0);
        result.put("skipCount", 0);
        result.put("failCount", 0);
        result.put("failDetails", new ArrayList<>());
        
        return result;
    }

    /**
     * 导出测试用例
     * 
     * @param ids 测试用例ID列表
     * @param menuId 菜单ID
     * @param exportFormat 导出格式
     * @param includeTestSteps 是否包含测试步骤
     * @return 导出结果
     */
    @Override
    public Map<String, Object> exportTestCases(String ids, Long menuId, String exportFormat, 
                                              Boolean includeTestSteps)
    {
        requireNonBlank(exportFormat, "exportFormat");

        Map<String, Object> result = new HashMap<>();
        
        // TODO: 实现具体的导出逻辑
        // 根据筛选条件查询测试用例列表
        // 根据exportFormat生成不同格式的文档
        // 生成下载文件并返回下载链接
        
        result.put("downloadUrl", "");
        result.put("fileName", "");
        result.put("fileSize", 0);
        result.put("expireTime", "");
        
        return result;
    }

    /**
     * 检查功能点名称在同一菜单下是否重复
     * 
     * @param functionPoints 功能点名称
     * @param menuId 菜单ID
     * @param excludeId 排除的测试用例ID（用于更新时排除自身）
     * @return 是否重复
     */
    @Override
    public boolean checkFunctionPointsDuplicate(String functionPoints, Long menuId, Long excludeId)
    {
        requireNonBlank(functionPoints, "functionPoints");
        requireNonNull(menuId, "menuId");
        
        int count = testCaseMapper.checkFunctionPointsDuplicate(functionPoints, menuId, excludeId);
        return count > 0;
    }


}
