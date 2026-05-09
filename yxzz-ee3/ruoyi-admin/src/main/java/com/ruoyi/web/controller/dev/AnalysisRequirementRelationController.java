package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.dev.domain.AnalysisRequirementRelation;
import com.ruoyi.dev.service.IAnalysisRequirementRelationService;

/**
 * 分析需求关联Controller
 * 
 * @author ruoyi
 * @date 2025-01-19
 */
@RestController
@RequestMapping("/api/requirement-analyses")
public class AnalysisRequirementRelationController extends BaseController
{
    @Autowired
    private IAnalysisRequirementRelationService analysisRequirementRelationService;

    /**
     * 查询分析需求关联列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:list')")
    @GetMapping("/relations")
    public TableDataInfo list(AnalysisRequirementRelation analysisRequirementRelation)
    {
        startPage();
        List<AnalysisRequirementRelation> list = analysisRequirementRelationService.selectAnalysisRequirementRelationList(analysisRequirementRelation);
        return getDataTable(list);
    }

    /**
     * 获取指定分析的关联需求列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:query')")
    @GetMapping("/requirements")
    public AjaxResult getAnalysisRequirements(@RequestParam("analysisId") Long analysisId)
    {
        List<AnalysisRequirementRelation> relations = analysisRequirementRelationService.selectByAnalysisId(analysisId);
        return AjaxResult.success("查询成功", relations);
    }

    /**
     * 获取指定需求关联的分析列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:query')")
    @GetMapping("/analyses")
    public AjaxResult getRequirementAnalyses(@RequestParam("requirementId") Long requirementId)
    {
        List<AnalysisRequirementRelation> relations = analysisRequirementRelationService.selectByRequirementId(requirementId);
        return AjaxResult.success("查询成功", relations);
    }

    /**
     * 获取分析需求关联详细信息
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:query')")
    @GetMapping("/relations/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(analysisRequirementRelationService.selectAnalysisRequirementRelationById(id));
    }

    /**
     * 新增分析需求关联
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:add')")
    @Log(title = "分析需求关联", businessType = BusinessType.INSERT)
    @PostMapping("/relations")
    public AjaxResult add(@RequestBody AnalysisRequirementRelation analysisRequirementRelation)
    {
        return toAjax(analysisRequirementRelationService.insertAnalysisRequirementRelation(analysisRequirementRelation));
    }

    /**
     * 批量维护分析的关联需求
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:edit')")
    @Log(title = "维护分析关联需求", businessType = BusinessType.UPDATE)
    @PostMapping("/maintain-requirements")
    public AjaxResult maintainAnalysisRequirements(@RequestBody Map<String, Object> params)
    {
        Long analysisId = Long.valueOf(params.get("analysisId").toString());
        
        @SuppressWarnings("unchecked")
        List<Long> requirementIdsList = (List<Long>) params.get("requirementIds");
        Long[] requirementIds = requirementIdsList != null ? 
            requirementIdsList.toArray(new Long[0]) : new Long[0];
        
        boolean result = analysisRequirementRelationService.maintainAnalysisRequirements(analysisId, requirementIds);
        
        if (result)
        {
            return AjaxResult.success("维护成功");
        }
        else
        {
            return AjaxResult.error("维护失败");
        }
    }

    /**
     * 修改分析需求关联
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:edit')")
    @Log(title = "分析需求关联", businessType = BusinessType.UPDATE)
    @PutMapping("/relations")
    public AjaxResult edit(@RequestBody AnalysisRequirementRelation analysisRequirementRelation)
    {
        return toAjax(analysisRequirementRelationService.updateAnalysisRequirementRelation(analysisRequirementRelation));
    }

    /**
     * 删除分析需求关联
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:remove')")
    @Log(title = "分析需求关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/relations/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(analysisRequirementRelationService.deleteAnalysisRequirementRelationByIds(ids));
    }

    /**
     * 解除分析和需求的关联关系
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:analysis:edit')")
    @Log(title = "解除分析需求关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/unlink")
    public AjaxResult unlinkAnalysisRequirement(@RequestBody Map<String, Object> params)
    {
        Long analysisId = Long.valueOf(params.get("analysisId").toString());
        Long requirementId = Long.valueOf(params.get("requirementId").toString());
        
        // 查找并删除关联关系
        AnalysisRequirementRelation query = new AnalysisRequirementRelation();
        query.setAnalysisId(analysisId);
        query.setRequirementId(requirementId);
        
        List<AnalysisRequirementRelation> relations = analysisRequirementRelationService.selectAnalysisRequirementRelationList(query);
        
        if (!relations.isEmpty())
        {
            Long[] ids = relations.stream().map(AnalysisRequirementRelation::getId).toArray(Long[]::new);
            int result = analysisRequirementRelationService.deleteAnalysisRequirementRelationByIds(ids);
            return toAjax(result);
        }
        else
        {
            return error("关联关系不存在");
        }
    }
}
