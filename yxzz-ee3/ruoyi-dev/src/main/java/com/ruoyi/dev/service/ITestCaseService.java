package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.TestCase;
import com.ruoyi.dev.domain.dto.BatchCreateCaseRequest;

/**
 * 测试用例管理Service接口
 * 
 * @author ruoyi
 */
public interface ITestCaseService 
{
    /**
     * 分页查询测试用例列表
     * 
     * @param testCase 查询条件
     * @return 测试用例列表（分页由Controller层startPage()处理）
     */
    public List<TestCase> page(TestCase testCase);

    /**
     * 查询测试用例
     * 
     * @param id 测试用例主键
     * @return 测试用例
     */
    public TestCase selectTestCaseById(Long id);

    /**
     * 查询测试用例列表
     * 
     * @param testCase 测试用例
     * @return 测试用例集合
     */
    public List<TestCase> selectTestCaseList(TestCase testCase);

    /**
     * 新增测试用例
     * 
     * @param testCase 测试用例
     * @return 生成的主键ID
     */
    public Long insertTestCase(TestCase testCase);

    /**
     * 修改测试用例
     * 
     * @param testCase 测试用例
     * @return 影响行数
     */
    public int updateTestCase(TestCase testCase);

    /**
     * 批量删除测试用例
     * 
     * @param ids 需要删除的测试用例主键集合
     * @return 结果
     */
    public int deleteTestCaseByIds(Long[] ids);

    /**
     * 删除测试用例信息
     * 
     * @param id 测试用例主键
     * @return 结果
     */
    public int deleteTestCaseById(Long id);

    /**
     * 批量导入测试用例
     * 
     * @param targetMenuId 目标菜单ID
     * @param importType 导入类型
     * @param fileData 导入文件数据
     * @param overwriteMode 覆盖模式
     * @return 导入结果
     */
    public Map<String, Object> batchImportTestCases(Long targetMenuId, String importType, 
                                                   String fileData, String overwriteMode);

    /**
     * 导出测试用例
     * 
     * @param ids 测试用例ID列表
     * @param menuId 菜单ID
     * @param exportFormat 导出格式
     * @param includeTestSteps 是否包含测试步骤
     * @return 导出结果
     */
    public Map<String, Object> exportTestCases(String ids, Long menuId, String exportFormat, 
                                              Boolean includeTestSteps);

    /**
     * 检查功能点名称在同一菜单下是否重复
     * 
     * @param functionPoints 功能点名称
     * @param menuId 菜单ID
     * @param excludeId 排除的测试用例ID（用于更新时排除自身）
     * @return 是否重复
     */
    public boolean checkFunctionPointsDuplicate(String functionPoints, Long menuId, Long excludeId);

    void batchAdd(BatchCreateCaseRequest request);
}
