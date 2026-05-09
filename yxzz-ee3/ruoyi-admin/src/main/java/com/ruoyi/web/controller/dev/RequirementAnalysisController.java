package com.ruoyi.web.controller.dev;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.RequirementAnalysis;
import com.ruoyi.dev.domain.RequirementAnalysisSolution;

import com.ruoyi.dev.service.IRequirementAnalysisService;
import com.ruoyi.dev.service.IRequirementAnalysisSolutionService;
import com.ruoyi.dev.service.IAnalysisRequirementRelationService;
import com.ruoyi.dev.domain.dto.BatchCreateSolutionsRequest;
import com.ruoyi.dev.domain.dto.AiAnalyzeRequest;
import com.ruoyi.dev.domain.dto.ReviewRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

/**
 * 需求分析Controller
 *
 * 提供需求分析的分页、创建、详情、更新、删除、AI 分析、评审接口
 */
@RestController
@RequestMapping("/api/requirement-analyses")
public class RequirementAnalysisController extends BaseController {

    @Autowired
    private IRequirementAnalysisService analysisService;

    @Autowired
    private IRequirementAnalysisSolutionService solutionService;

    @Autowired
    private IAnalysisRequirementRelationService analysisRequirementRelationService;

    /**
     * 分页查询需求分析
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:list')")
    @GetMapping("/page")
    public TableDataInfo page(@RequestParam Map<String, Object> query) {
        startPage();
        List<RequirementAnalysis> list = analysisService.page(query);
        return getDataTable(list);
    }

    /**
     * 创建需求分析
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:add')")
    @Log(title = "需求分析", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody RequirementAnalysis body) {
        Long analysisId = analysisService.create(body);
        
        // 批量保存关联需求（包括需求名称）- 创建时不删除已有关联
        analysisRequirementRelationService.batchSaveAnalysisRequirements(analysisId, body.getRelatedRequirements(), false);

        return AjaxResult.success();
    }

    /**
     * 获取需求分析详情
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:query')")
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("analysisId") Long analysisId) {
        return AjaxResult.success(analysisService.detail(analysisId));
    }

    /**
     * 更新需求分析
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:edit')")
    @Log(title = "需求分析", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody RequirementAnalysis body) {
        int result = analysisService.update(body);
        
        // 批量保存关联需求（先删除后新增，包括需求名称）- 更新时先删除已有关联
        analysisRequirementRelationService.batchSaveAnalysisRequirements(body.getId(), body.getRelatedRequirements(), true);

        return toAjax(result);
    }

    /**
     * 删除需求分析
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:remove')")
    @Log(title = "需求分析", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestParam("analysisId") Long analysisId) {
        return toAjax(analysisService.remove(analysisId));
    }

    /**
     * AI 分析需求
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:ai')")
    @Log(title = "需求分析-AI分析", businessType = BusinessType.OTHER)
    @PostMapping("/ai-analyze")
    public AjaxResult aiAnalyze(@RequestBody AiAnalyzeRequest request) {
        return AjaxResult.success(analysisService.aiAnalyze(request));
    }

    /**
     * 评审需求分析
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:review')")
    @Log(title = "需求分析-评审", businessType = BusinessType.UPDATE)
    @PostMapping("/review")
    public AjaxResult review(@RequestBody ReviewRequest request) {
        return toAjax(analysisService.review(request.getAnalysisId(), request));
    }

    // ==================== 解决方案相关接口 ====================

    /**
     * 获取解决方案列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:solution:list')")
    @GetMapping("/solutions")
    public AjaxResult solutions(@RequestParam("analysisId") Long analysisId) {
        Map<String, Object> query = new java.util.HashMap<>();
        query.put("analysisId", analysisId);
        List<RequirementAnalysisSolution> list = solutionService.list(query);
        return AjaxResult.success(list);
    }

    /**
     * 创建解决方案
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:solution:add')")
    @Log(title = "需求分析解决方案", businessType = BusinessType.INSERT)
    @PostMapping("/solutions/create")
    public AjaxResult createSolution(@RequestBody RequirementAnalysisSolution solution) {
        solutionService.create(solution);
        return AjaxResult.success();
    }

    /**
     * 批量创建解决方案
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:solution:add')")
    @Log(title = "需求分析解决方案-批量创建", businessType = BusinessType.INSERT)
    @PostMapping("/solutions/batch-create")
    public AjaxResult batchCreateSolutions(@RequestBody BatchCreateSolutionsRequest request) {
        List<Long> solutionIds = solutionService.batchCreate(request.getAnalysisId(), request.getSolutions());
        return AjaxResult.success(solutionIds);
    }

    /**
     * 获取解决方案详情
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:solution:query')")
    @GetMapping("/solutions/detail")
    public AjaxResult solutionDetail(@RequestParam("solutionId") Long solutionId) {
        return AjaxResult.success(solutionService.detail(solutionId));
    }

    /**
     * 更新解决方案
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:solution:edit')")
    @Log(title = "需求分析解决方案", businessType = BusinessType.UPDATE)
    @PutMapping("/solutions/update")
    public AjaxResult updateSolution(@RequestBody RequirementAnalysisSolution solution) {
        return toAjax(solutionService.update(solution));
    }

    /**
     * 删除解决方案
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:solution:remove')")
    @Log(title = "需求分析解决方案", businessType = BusinessType.DELETE)
    @DeleteMapping("/solutions/remove")
    public AjaxResult removeSolution(@RequestParam("solutionId") Long solutionId) {
        return toAjax(solutionService.remove(solutionId));
    }
}