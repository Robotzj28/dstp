package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.Problem;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * 问题清单管理Mapper接口
 * 
 * @author ruoyi
 */
public interface ProblemMapper 
{
    /**
     * 查询问题清单
     * 
     * @param id 问题清单主键
     * @return 问题清单
     */
    public Problem selectProblemById(Long id);

    /**
     * 查询问题清单列表
     * 
     * @param problem 问题清单
     * @return 问题清单集合
     */
    public List<Problem> selectProblemList(Problem problem);

    /**
     * 查询问题清单详情（包含子问题）
     * 
     * @param id 问题清单主键
     * @return 问题清单详情
     */
    public Problem selectProblemDetailById(Long id);

    /**
     * 查询子问题列表
     * 
     * @param parentId 父问题ID
     * @return 子问题列表
     */
    public List<Problem> selectChildrenByParentId(Long parentId);

    /**
     * 新增问题清单
     * 
     * @param problem 问题清单
     * @return 结果
     */
    public int insertProblem(Problem problem);

    /**
     * 修改问题清单
     * 
     * @param problem 问题清单
     * @return 结果
     */
    public int updateProblem(Problem problem);

    /**
     * 删除问题清单
     * 
     * @param id 问题清单主键
     * @return 结果
     */
    public int deleteProblemById(Long id);

    /**
     * 批量删除问题清单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProblemByIds(Long[] ids);

    /**
     * 根据项目ID查询问题清单列表
     * 
     * @param projectId 项目ID
     * @return 问题清单列表
     */
    public List<Problem> selectProblemsByProjectId(@Param("projectId") Long projectId);

    /**
     * 检查问题标题在同一项目下是否重复
     * 
     * @param problemTitle 问题标题
     * @param projectId 项目ID
     * @param excludeId 排除的问题ID（用于更新时排除自身）
     * @return 重复数量
     */
    public int checkProblemTitleUnique(@Param("problemTitle") String problemTitle, 
                                       @Param("projectId") Long projectId, 
                                       @Param("excludeId") Long excludeId);

    /**
     * 更新父问题的hasChildren状态
     * 
     * @param parentId 父问题ID
     * @param hasChildren 是否有子问题
     * @return 结果
     */
    public int updateParentHasChildren(@Param("parentId") Long parentId, 
                                       @Param("hasChildren") Boolean hasChildren);

    /**
     * 统计子问题数量
     * 
     * @param parentId 父问题ID
     * @return 子问题数量
     */
    public int countChildrenByParentId(Long parentId);

    /**
     * 批量插入子问题
     * 
     * @param problems 子问题列表
     * @return 结果
     */
    public int insertProblems(@Param("problems") List<Problem> problems);

    /**
     * 获取问题统计数据
     * 
     * @param params 统计参数
     * @return 统计结果
     */
    public Map<String, Object> selectProblemStatistics(@Param("params") Map<String, Object> params);

    /**
     * 获取状态统计
     * 
     * @param projectId 项目ID
     * @param menuId 菜单ID
     * @return 状态统计
     */
    public List<Map<String, Object>> selectStatusStatistics(@Param("projectId") Long projectId, 
                                                             @Param("menuId") String menuId);

    /**
     * 获取类型统计
     * 
     * @param projectId 项目ID
     * @param menuId 菜单ID
     * @return 类型统计
     */
    public List<Map<String, Object>> selectTypeStatistics(@Param("projectId") Long projectId, 
                                                           @Param("menuId") String menuId);

    /**
     * 获取来源统计
     * 
     * @param projectId 项目ID
     * @param menuId 菜单ID
     * @return 来源统计
     */
    public List<Map<String, Object>> selectSourceStatistics(@Param("projectId") Long projectId, 
                                                             @Param("menuId") String menuId);

    /**
     * 获取菜单统计
     * 
     * @param projectId 项目ID
     * @return 菜单统计
     */
    public List<Map<String, Object>> selectMenuStatistics(@Param("projectId") Long projectId);

    /**
     * 获取趋势数据
     * 
     * @param projectId 项目ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 趋势数据
     */
    public List<Map<String, Object>> selectTrendData(@Param("projectId") Long projectId, 
                                                     @Param("startDate") String startDate, 
                                                     @Param("endDate") String endDate);
}
