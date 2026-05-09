package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.dev.domain.Problem;
import com.ruoyi.dev.service.IProblemService;

/**
 * 问题清单管理Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/problems")
public class ProblemController extends BaseController
{
    @Autowired
    private IProblemService problemService;

    /**
     * 获取问题清单列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:problem:list')")
    @GetMapping("/list")
    public TableDataInfo list(Problem problem)
    {
        startPage();
        List<Problem> list = problemService.page(problem);
        return getDataTable(list);
    }

    /**
     * 获取问题详情
     */
    // @PreAuthorize("@ss.hasPermi('dev:problem:query')")
    @GetMapping("/detail")
    public AjaxResult getInfo(@RequestParam Long id)
    {
        try {
            Problem problem = problemService.selectProblemDetailById(id);
            if (problem == null) {
                return error("问题不存在");
            }
            return success(problem);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 新增问题
     */
    // @PreAuthorize("@ss.hasPermi('dev:problem:add')")
    @Log(title = "问题清单管理", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult add(@RequestBody Problem problem)
    {
        try {
            problemService.insertProblem(problem);
            return AjaxResult.success("创建成功");
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 修改问题
     */
    // @PreAuthorize("@ss.hasPermi('dev:problem:edit')")
    @Log(title = "问题清单管理", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult edit(@RequestBody Problem problem)
    {
        try {
            problemService.updateProblem(problem);
            return AjaxResult.success("更新成功");
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 删除问题
     */
    // @PreAuthorize("@ss.hasPermi('dev:problem:remove')")
    @Log(title = "问题清单管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete")
    public AjaxResult remove(@RequestParam Long id)
    {
        try {
            Map<String, Object> result = problemService.deleteProblemById(id);
            return AjaxResult.success("删除成功", result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 批量删除问题
     */
    // @PreAuthorize("@ss.hasPermi('dev:problem:remove')")
    @Log(title = "问题清单管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/batch-delete")
    public AjaxResult removeBatch(@RequestParam String ids)
    {
        try {
            if (StringUtils.isEmpty(ids)) {
                return error("请选择要删除的问题");
            }
            
            String[] idArray = ids.split(",");
            Long[] idList = new Long[idArray.length];
            for (int i = 0; i < idArray.length; i++) {
                idList[i] = Long.parseLong(idArray[i].trim());
            }
            
            Map<String, Object> result = problemService.deleteProblemByIds(idList);
            return AjaxResult.success("批量删除成功", result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 拆分问题
     */
    // @PreAuthorize("@ss.hasPermi('dev:problem:edit')")
    @Log(title = "问题清单管理", businessType = BusinessType.UPDATE)
    @PostMapping("/split")
    public AjaxResult splitProblem(@RequestBody Map<String, Object> params)
    {
        try {
            Long parentId = Long.valueOf(params.get("parentId").toString());
            
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> subProblemMaps = (List<Map<String, Object>>) params.get("subProblems");
            
            List<Problem> subProblems = convertToProblems(subProblemMaps);
            
            Map<String, Object> result = problemService.splitProblem(parentId, subProblems);
            return AjaxResult.success("拆分成功", result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 获取子问题列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:problem:query')")
    @GetMapping("/children")
    public AjaxResult getChildren(@RequestParam Long parentId,
                                  @RequestParam(required = false) String status,
                                  @RequestParam(required = false) String assignUserName)
    {
        try {
            Map<String, Object> result = problemService.selectChildrenList(parentId, status, assignUserName);
            return AjaxResult.success("查询成功", result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 导出问题清单
     */
    // @PreAuthorize("@ss.hasPermi('dev:problem:export')")
    @Log(title = "问题清单管理", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public void export(HttpServletResponse response,
                       @RequestParam Long projectId,
                       @RequestParam(required = false) String ids,
                       @RequestParam(required = false) String menuId,
                       @RequestParam(required = false) String status,
                       @RequestParam(required = false) String problemType,
                       @RequestParam(required = false, defaultValue = "true") Boolean includeSubProblems,
                       @RequestParam(required = false, defaultValue = "true") Boolean includeDescription)
    {
        Assert.notNull(projectId, "项目ID不能为空");
        try {
            // 组装查询条件
            Problem query = new Problem();
            query.setProjectId(projectId);
            query.setMenuId(menuId);
            query.setStatus(status);
            query.setProblemType(problemType);
            if (Boolean.FALSE.equals(includeSubProblems)) {
                if (query.getParams() == null) {
                    query.setParams(new java.util.HashMap<>());
                }
                query.getParams().put("onlyParent", true);
            }

            // 查询数据
            List<Problem> list = problemService.selectProblemList(query);

            // 若指定了ids，则仅导出这些ID
            if (StringUtils.isNotEmpty(ids)) {
                java.util.Set<Long> idSet = java.util.Arrays.stream(ids.split(","))
                        .map(s -> s.trim())
                        .filter(s -> s.length() > 0)
                        .map(Long::valueOf)
                        .collect(Collectors.toSet());
                list = list.stream().filter(p -> p.getId() != null && idSet.contains(p.getId())).collect(Collectors.toList());
            }

            // 提出时间取createTime（已在Mapper映射为submitTime；若为空则回填）
            for (Problem p : list) {
                if (p.getSubmitTime() == null) {
                    p.setSubmitTime(p.getCreateTime());
                }
            }

            ExcelUtil<Problem> util = new ExcelUtil<>(Problem.class);
            // 隐藏不需要的列
            util.hideColumn("id", "projectId", "menuId", "isBranch");
            if (Boolean.FALSE.equals(includeDescription)) {
                util.hideColumn("description");
            }
            util.exportExcel(response, list, "问题清单");
        } catch (Exception e) {
            // 发生异常时，返回统一错误响应
            // 注意：此处为下载接口，若发生异常通过AjaxResult写回JSON
            try {
                response.reset();
                response.setContentType("application/json;charset=UTF-8");
                String msg = com.ruoyi.common.utils.StringUtils.format("{\"code\":500,\"msg\":\"{}\"}", e.getMessage().replace("\"", "'"));
                response.getWriter().write(msg);
            } catch (Exception ignored) {}
        }
    }

    /**
     * 获取问题统计
     */
    // @PreAuthorize("@ss.hasPermi('dev:problem:query')")
    @GetMapping("/statistics")
    public AjaxResult getStatistics(@RequestParam Long projectId,
                                   @RequestParam(required = false) String menuId,
                                   @RequestParam(required = false, defaultValue = "30d") String timeRange)
    {
        try {
            Map<String, Object> statistics = problemService.selectProblemStatistics(projectId, menuId, timeRange);
            return AjaxResult.success("查询成功", statistics);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }

    /**
     * 检查问题标题唯一性
     */
    // @PreAuthorize("@ss.hasPermi('dev:problem:query')")
    @GetMapping("/check-title-unique")
    public AjaxResult checkTitleUnique(@RequestParam Long projectId,
                                      @RequestParam String problemTitle,
                                      @RequestParam(required = false) Long excludeId)
    {
        try {
            Problem problem = new Problem();
            problem.setId(excludeId);
            problem.setProjectId(projectId);
            problem.setProblemTitle(problemTitle);
            
            boolean isUnique = problemService.checkProblemTitleUnique(problem);
            
            Map<String, Object> result = new HashMap<>();
            result.put("isUnique", isUnique);
            result.put("message", isUnique ? "标题可用" : "标题已存在");
            
            return AjaxResult.success("检查完成", result);
        } catch (Exception e) {
            return error(e.getMessage());
        }
    }


    private List<Problem> convertToProblems(List<Map<String, Object>> subProblemMaps) {
        List<Problem> subProblems = new java.util.ArrayList<>();
        if (subProblemMaps != null) {
            for (Map<String, Object> map : subProblemMaps) {
                Problem subProblem = new Problem();
                subProblem.setProblemTitle(map.get("problemTitle") != null ? map.get("problemTitle").toString() : null);
                subProblem.setAssignUserName(map.get("assignUserName") != null ? map.get("assignUserName").toString() : null);
                subProblem.setProblemType(map.get("problemType") != null ? map.get("problemType").toString() : null);
                subProblem.setProblemSource(map.get("problemSource") != null ? map.get("problemSource").toString() : null);
                if (map.get("planStartDate") != null) {
                    subProblem.setPlanStartDate(new java.util.Date(Long.parseLong(map.get("planStartDate").toString())));
                }
                if (map.get("planEndDate") != null) {
                    subProblem.setPlanEndDate(new java.util.Date(Long.parseLong(map.get("planEndDate").toString())));
                }
                if (map.get("realityEndDate") != null) {
                    subProblem.setRealityEndDate(new java.util.Date(Long.parseLong(map.get("realityEndDate").toString())));
                }
                subProblem.setStatus(map.get("status") != null ? map.get("status").toString() : null);
                subProblem.setDescription(map.get("description") != null ? map.get("description").toString() : null);
                subProblems.add(subProblem);
            }
        }
        return subProblems;
    }
}
