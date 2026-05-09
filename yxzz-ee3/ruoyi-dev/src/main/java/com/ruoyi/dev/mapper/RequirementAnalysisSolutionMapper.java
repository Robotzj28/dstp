package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.RequirementAnalysisSolution;
import java.util.List;
import java.util.Map;

/**
 * 需求分析解决方案Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public interface RequirementAnalysisSolutionMapper {
    /**
     * 查询需求分析解决方案列表
     * 
     * @param solution 需求分析解决方案
     * @param params 查询参数
     * @return 需求分析解决方案集合
     */
    public List<RequirementAnalysisSolution> selectSolutionListWithParams(RequirementAnalysisSolution solution, Map<String, Object> params);

    /**
     * 查询需求分析解决方案
     * 
     * @param id 需求分析解决方案主键
     * @return 需求分析解决方案
     */
    public RequirementAnalysisSolution selectSolutionById(Long id);

    /**
     * 新增需求分析解决方案
     * 
     * @param solution 需求分析解决方案
     * @return 结果
     */
    public int insertSolution(RequirementAnalysisSolution solution);

    /**
     * 修改需求分析解决方案
     * 
     * @param solution 需求分析解决方案
     * @return 结果
     */
    public int updateSolution(RequirementAnalysisSolution solution);

    /**
     * 删除需求分析解决方案
     * 
     * @param id 需求分析解决方案主键
     * @return 结果
     */
    public int deleteSolutionById(Long id);

    /**
     * 批量删除需求分析解决方案
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSolutionByIds(Long[] ids);
}
