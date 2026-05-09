package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.TestCase;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * 测试用例管理Mapper接口
 * 
 * @author ruoyi
 */
public interface TestCaseMapper 
{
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
     * 查询测试用例列表（带参数）
     * 
     * @param testCase 测试用例
     * @param params 查询参数
     * @return 测试用例集合
     */
    public List<TestCase> selectTestCaseListWithParams(@Param("testCase") TestCase testCase, 
                                                      @Param("params") Map<String, Object> params);

    /**
     * 新增测试用例
     * 
     * @param testCase 测试用例
     * @return 结果
     */
    public int insertTestCase(TestCase testCase);

    /**
     * 修改测试用例
     * 
     * @param testCase 测试用例
     * @return 结果
     */
    public int updateTestCase(TestCase testCase);

    /**
     * 删除测试用例
     * 
     * @param id 测试用例主键
     * @return 结果
     */
    public int deleteTestCaseById(Long id);

    /**
     * 批量删除测试用例
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTestCaseByIds(Long[] ids);

    /**
     * 根据项目ID查询测试用例列表
     * 
     * @param projectId 项目ID
     * @return 测试用例列表
     */
    public List<TestCase> selectTestCasesByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据菜单ID查询测试用例列表
     * 
     * @param menuId 菜单ID
     * @return 测试用例列表
     */
    public List<TestCase> selectTestCasesByMenuId(@Param("menuId") Long menuId);

    /**
     * 检查功能点名称在同一菜单下是否重复
     * 
     * @param functionPoints 功能点名称
     * @param menuId 菜单ID
     * @param excludeId 排除的测试用例ID（用于更新时排除自身）
     * @return 重复数量
     */
    public int checkFunctionPointsDuplicate(@Param("functionPoints") String functionPoints, 
                                          @Param("menuId") Long menuId, 
                                          @Param("excludeId") Long excludeId);
}
