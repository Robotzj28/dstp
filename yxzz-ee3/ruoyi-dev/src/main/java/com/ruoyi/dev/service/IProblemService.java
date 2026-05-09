package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.Problem;

/**
 * 问题清单管理Service接口
 * 
 * @author ruoyi
 */
public interface IProblemService 
{
    /**
     * 分页查询问题清单列表
     * 
     * @param problem 查询条件
     * @return 问题清单列表（分页由Controller层startPage()处理）
     */
    public List<Problem> page(Problem problem);

    /**
     * 查询问题清单
     * 
     * @param id 问题清单主键
     * @return 问题清单
     */
    public Problem selectProblemById(Long id);

    /**
     * 查询问题清单详情（包含子问题）
     * 
     * @param id 问题清单主键
     * @return 问题清单详情
     */
    public Problem selectProblemDetailById(Long id);

    /**
     * 查询问题清单列表
     * 
     * @param problem 问题清单
     * @return 问题清单集合
     */
    public List<Problem> selectProblemList(Problem problem);

    /**
     * 查询子问题列表
     * 
     * @param parentId 父问题ID
     * @param status 状态筛选
     * @param assignUserName 责任人筛选
     * @return 子问题列表
     */
    public Map<String, Object> selectChildrenList(Long parentId, String status, String assignUserName);

    /**
     * 新增问题清单
     * 
     * @param problem 问题清单
     * @return 生成的主键ID
     */
    public Long insertProblem(Problem problem);

    /**
     * 修改问题清单
     * 
     * @param problem 问题清单
     * @return 影响行数
     */
    public int updateProblem(Problem problem);

    /**
     * 批量删除问题清单
     * 
     * @param ids 需要删除的问题清单主键集合
     * @return 删除结果统计
     */
    public Map<String, Object> deleteProblemByIds(Long[] ids);

    /**
     * 删除问题清单信息
     * 
     * @param id 问题清单主键
     * @return 删除结果统计
     */
    public Map<String, Object> deleteProblemById(Long id);

    /**
     * 拆分问题
     * 
     * @param parentId 父问题ID
     * @param subProblems 子问题列表
     * @return 拆分结果
     */
    public Map<String, Object> splitProblem(Long parentId, List<Problem> subProblems);

    /**
     * 获取问题统计数据
     * 
     * @param projectId 项目ID
     * @param menuId 菜单ID筛选
     * @param timeRange 时间范围
     * @return 统计数据
     */
    public Map<String, Object> selectProblemStatistics(Long projectId, String menuId, String timeRange);

    /**
     * 检查问题标题唯一性
     * 
     * @param problem 问题清单
     * @return 检查结果
     */
    public boolean checkProblemTitleUnique(Problem problem);
}
