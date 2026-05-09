package com.ruoyi.dev.service.impl;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.dev.mapper.ProblemMapper;
import com.ruoyi.dev.domain.Problem;
import com.ruoyi.dev.service.IProblemService;
import static com.ruoyi.dev.service.impl.BaseServiceUtils.*;

/**
 * 问题清单管理Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class ProblemServiceImpl implements IProblemService 
{
    @Autowired
    private ProblemMapper problemMapper;

    /**
     * 分页查询问题清单列表
     */
    @Override
    public List<Problem> page(Problem problem)
    {
        return problemMapper.selectProblemList(problem);
    }

    /**
     * 查询问题清单
     */
    @Override
    public Problem selectProblemById(Long id)
    {
        requireNonNull(id, "id");
        return problemMapper.selectProblemById(id);
    }

    /**
     * 查询问题清单详情（包含子问题）
     */
    @Override
    public Problem selectProblemDetailById(Long id)
    {
        requireNonNull(id, "id");
        
        // 先查询问题基本信息
        Problem problem = problemMapper.selectProblemById(id);
        
        if (problem != null) {
            // 查询子问题列表
            List<Problem> children = problemMapper.selectChildrenByParentId(id);
            problem.setChildren(children);
        }
        
        return problem;
    }

    /**
     * 查询问题清单列表
     */
    @Override
    public List<Problem> selectProblemList(Problem problem)
    {
        return problemMapper.selectProblemList(problem);
    }

    /**
     * 查询子问题列表
     */
    @Override
    public Map<String, Object> selectChildrenList(Long parentId, String status, String assignUserName)
    {
        requireNonNull(parentId, "parentId");
        
        // 获取父问题信息
        Problem parentProblem = problemMapper.selectProblemById(parentId);
        if (parentProblem == null) {
            throw new IllegalArgumentException("父问题不存在");
        }
        
        // 构造查询条件
        Problem queryCondition = new Problem();
        queryCondition.setParentId(parentId);
        if (isNotBlank(status)) {
            queryCondition.setStatus(status);
        }
        if (isNotBlank(assignUserName)) {
            queryCondition.setAssignUserName(assignUserName);
        }
        
        List<Problem> children = problemMapper.selectProblemList(queryCondition);
        
        Map<String, Object> result = new HashMap<>();
        result.put("parentId", parentId);
        result.put("parentTitle", parentProblem.getProblemTitle());
        result.put("children", children);
        
        return result;
    }

    /**
     * 新增问题清单
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long insertProblem(Problem problem)
    {
        requireNonNull(problem, "problem");
        requireNonNull(problem.getProjectId(), "projectId");
        requireNonBlank(problem.getMenuName(), "menuName");
        requireNonBlank(problem.getProblemTitle(), "problemTitle");
        requireNonBlank(problem.getAssignUserName(), "assignUserName");
        requireNonBlank(problem.getProblemType(), "problemType");
        requireNonBlank(problem.getProblemSource(), "problemSource");
        
        // 设置创建信息
        problem.setCreateBy(String.valueOf(SecurityUtils.getUserId()));
        problem.setCreateByName(SecurityUtils.getNickName());
        problem.setCreateTime(DateUtils.getNowDate());
        
        // 设置默认值
        if (isBlank(problem.getStatus())) {
            problem.setStatus("0"); // 默认待测试
        }
        
        // 处理父子关系
        if (problem.getParentId() != null) {
            // 这是子问题
            problem.setIsBranch("1");
            
            // 验证父问题存在且为主问题
            Problem parentProblem = problemMapper.selectProblemById(problem.getParentId());
            if (parentProblem == null) {
                throw new IllegalArgumentException("父问题不存在");
            }
            if ("1".equals(parentProblem.getIsBranch())) {
                throw new IllegalArgumentException("子问题不能再次拆分");
            }
            
            // 继承父问题的项目信息
            problem.setProjectId(parentProblem.getProjectId());
            if (isBlank(problem.getMenuId())) {
                problem.setMenuId(parentProblem.getMenuId());
            }
            if (isBlank(problem.getMenuName())) {
                problem.setMenuName(parentProblem.getMenuName());
            }
            if (isBlank(problem.getProblemType())) {
                problem.setProblemType(parentProblem.getProblemType());
            }
            if (isBlank(problem.getProblemSource())) {
                problem.setProblemSource(parentProblem.getProblemSource());
            }
        } else {
            // 这是主问题
            problem.setIsBranch("0");
        }
        
        problemMapper.insertProblem(problem);
        
        // 如果是子问题，更新父问题的hasChildren状态
        if (problem.getParentId() != null) {
            problemMapper.updateParentHasChildren(problem.getParentId(), true);
        }
        
        return problem.getId();
    }

    /**
     * 修改问题清单
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateProblem(Problem problem)
    {
        requireNonNull(problem, "problem");
        requireNonNull(problem.getId(), "id");
        
        // 设置更新信息
        problem.setUpdateBy(SecurityUtils.getNickName());
        problem.setUpdateTime(DateUtils.getNowDate());
        
        // 如果状态变更为通过，自动设置实际完成时间
        if ("1".equals(problem.getStatus()) && problem.getRealityEndDate() == null) {
            problem.setRealityEndDate(DateUtils.getNowDate());
        }
        
        return problemMapper.updateProblem(problem);
    }

    /**
     * 批量删除问题清单
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> deleteProblemByIds(Long[] ids)
    {
        requireNonNull(ids, "ids");
        
        int totalCount = ids.length;
        int successCount = 0;
        int failCount = 0;
        int deletedSubProblemsCount = 0;
        List<String> failDetails = new ArrayList<>();
        
        for (Long id : ids) {
            try {
                Map<String, Object> deleteResult = deleteProblemById(id);
                successCount++;
                deletedSubProblemsCount += (Integer) deleteResult.getOrDefault("deletedSubProblemsCount", 0);
            } catch (Exception e) {
                failCount++;
                failDetails.add("ID " + id + ": " + e.getMessage());
            }
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("totalCount", totalCount);
        result.put("successCount", successCount);
        result.put("failCount", failCount);
        result.put("deletedSubProblemsCount", deletedSubProblemsCount);
        result.put("failDetails", failDetails);
        
        return result;
    }

    /**
     * 删除问题清单信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> deleteProblemById(Long id)
    {
        requireNonNull(id, "id");
        
        Problem problem = problemMapper.selectProblemById(id);
        if (problem == null) {
            throw new IllegalArgumentException("问题不存在");
        }
        
        int deletedSubProblemsCount = 0;
        
        // 如果是主问题且有子问题，先删除所有子问题
        if ("0".equals(problem.getIsBranch()) && Boolean.TRUE.equals(problem.getHasChildren())) {
            List<Problem> children = problemMapper.selectChildrenByParentId(id);
            for (Problem child : children) {
                problemMapper.deleteProblemById(child.getId());
                deletedSubProblemsCount++;
            }
        }
        
        // 删除主问题
        problemMapper.deleteProblemById(id);
        
        // 如果是子问题，检查父问题是否还有其他子问题
        if (problem.getParentId() != null) {
            int siblingCount = problemMapper.countChildrenByParentId(problem.getParentId());
            if (siblingCount == 0) {
                problemMapper.updateParentHasChildren(problem.getParentId(), false);
            }
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("deletedCount", 1);
        result.put("deletedSubProblemsCount", deletedSubProblemsCount);
        
        return result;
    }

    /**
     * 拆分问题
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> splitProblem(Long parentId, List<Problem> subProblems)
    {
        requireNonNull(parentId, "parentId");
        requireNonNull(subProblems, "subProblems");
        
        if (subProblems.isEmpty()) {
            throw new IllegalArgumentException("子问题列表不能为空");
        }
        
        // 验证父问题
        Problem parentProblem = problemMapper.selectProblemById(parentId);
        if (parentProblem == null) {
            throw new IllegalArgumentException("父问题不存在");
        }
        if ("1".equals(parentProblem.getIsBranch())) {
            throw new IllegalArgumentException("子问题不能再次拆分");
        }
        
        List<Long> subProblemIds = new ArrayList<>();
        
        // 批量创建子问题
        for (Problem subProblem : subProblems) {
            requireNonBlank(subProblem.getProblemTitle(), "子问题标题不能为空");
            requireNonBlank(subProblem.getAssignUserName(), "子问题责任人不能为空");
            
            // 设置子问题属性
            subProblem.setParentId(parentId);
            subProblem.setIsBranch("1");
            subProblem.setProjectId(parentProblem.getProjectId());
            subProblem.setMenuId(parentProblem.getMenuId());
            subProblem.setMenuName(parentProblem.getMenuName());
            
            // 继承父问题的类型和来源（如果未设置）
            if (isBlank(subProblem.getProblemType())) {
                subProblem.setProblemType(parentProblem.getProblemType());
            }
            if (isBlank(subProblem.getProblemSource())) {
                subProblem.setProblemSource(parentProblem.getProblemSource());
            }
            
            // 设置默认状态
            if (isBlank(subProblem.getStatus())) {
                subProblem.setStatus("0");
            }
            
            // 设置创建信息
            subProblem.setCreateBy(SecurityUtils.getNickName());
            subProblem.setCreateByName(SecurityUtils.getLoginUser().getUser().getNickName());
            subProblem.setCreateTime(DateUtils.getNowDate());
            
            problemMapper.insertProblem(subProblem);
            subProblemIds.add(subProblem.getId());
        }
        
        // 更新父问题的hasChildren状态
        problemMapper.updateParentHasChildren(parentId, true);
        
        Map<String, Object> result = new HashMap<>();
        result.put("parentId", parentId);
        result.put("createdSubProblemsCount", subProblems.size());
        result.put("subProblemIds", subProblemIds);
        
        return result;
    }

    /**
     * 导出问题清单
     */


    /**
     * 获取问题统计数据
     */
    @Override
    public Map<String, Object> selectProblemStatistics(Long projectId, String menuId, String timeRange)
    {
        requireNonNull(projectId, "projectId");
        
        Map<String, Object> result = new HashMap<>();
        
        // 状态统计
        List<Map<String, Object>> statusStats = problemMapper.selectStatusStatistics(projectId, menuId);
        Map<String, Integer> statusStatistics = new HashMap<>();
        statusStatistics.put("pending", 0);
        statusStatistics.put("passed", 0);
        statusStatistics.put("failed", 0);
        statusStatistics.put("suspended", 0);
        statusStatistics.put("notStarted", 0);
        statusStatistics.put("inProgress", 0);
        
        int totalCount = 0;
        for (Map<String, Object> stat : statusStats) {
            String status = (String) stat.get("status");
            Integer count = (Integer) stat.get("count");
            totalCount += count;
            
            switch (status) {
                case "0": statusStatistics.put("pending", count); break;
                case "1": statusStatistics.put("passed", count); break;
                case "2": statusStatistics.put("failed", count); break;
                case "3": statusStatistics.put("suspended", count); break;
                case "4": statusStatistics.put("notStarted", count); break;
                case "5": statusStatistics.put("inProgress", count); break;
            }
        }
        
        // 类型统计
        List<Map<String, Object>> typeStats = problemMapper.selectTypeStatistics(projectId, menuId);
        Map<String, Integer> typeStatistics = new HashMap<>();
        typeStatistics.put("bug", 0);
        typeStatistics.put("optimization", 0);
        
        for (Map<String, Object> stat : typeStats) {
            String type = (String) stat.get("problemType");
            Integer count = (Integer) stat.get("count");
            
            switch (type) {
                case "1": typeStatistics.put("bug", count); break;
                case "2": typeStatistics.put("optimization", count); break;
            }
        }
        
        // 来源统计
        List<Map<String, Object>> sourceStats = problemMapper.selectSourceStatistics(projectId, menuId);
        Map<String, Integer> sourceStatistics = new HashMap<>();
        sourceStatistics.put("customer", 0);
        sourceStatistics.put("internal", 0);
        
        for (Map<String, Object> stat : sourceStats) {
            String source = (String) stat.get("problemSource");
            Integer count = (Integer) stat.get("count");
            
            switch (source) {
                case "1": sourceStatistics.put("customer", count); break;
                case "2": sourceStatistics.put("internal", count); break;
            }
        }
        
        // 菜单统计
        List<Map<String, Object>> menuStatistics = problemMapper.selectMenuStatistics(projectId);
        
        // 趋势数据
        String startDate = "";
        String endDate = DateUtils.getDate();
        if ("7d".equals(timeRange)) {
            startDate = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, DateUtils.addDays(DateUtils.getNowDate(), -7));
        } else if ("90d".equals(timeRange)) {
            startDate = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, DateUtils.addDays(DateUtils.getNowDate(), -90));
        } else {
            // 默认30d
            startDate = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, DateUtils.addDays(DateUtils.getNowDate(), -30));
        }
        
        List<Map<String, Object>> trendData = problemMapper.selectTrendData(projectId, startDate, endDate);
        
        result.put("totalCount", totalCount);
        result.put("statusStatistics", statusStatistics);
        result.put("typeStatistics", typeStatistics);
        result.put("sourceStatistics", sourceStatistics);
        result.put("menuStatistics", menuStatistics);
        result.put("trendData", trendData);
        
        return result;
    }

    /**
     * 检查问题标题唯一性
     */
    @Override
    public boolean checkProblemTitleUnique(Problem problem)
    {
        requireNonNull(problem, "problem");
        requireNonNull(problem.getProjectId(), "projectId");
        requireNonBlank(problem.getProblemTitle(), "problemTitle");
        
        Long excludeId = problem.getId();
        int count = problemMapper.checkProblemTitleUnique(problem.getProblemTitle(), problem.getProjectId(), excludeId);
        return count == 0;
    }
}
