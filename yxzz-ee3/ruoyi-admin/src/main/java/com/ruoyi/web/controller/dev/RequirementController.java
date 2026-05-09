package com.ruoyi.web.controller.dev;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.Requirement;
import com.ruoyi.dev.domain.dto.BatchCreateRequest;
import com.ruoyi.dev.service.IRequirementService;
import com.ruoyi.dev.enums.RequirementResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import org.springframework.web.multipart.MultipartFile;

/**
 * 需求管理Controller
 *
 * 提供需求分页、创建、详情、更新、删除、AI 生成、导入、导出接口
 */
@RestController
@RequestMapping("/api/requirements")
public class RequirementController extends BaseController {

    @Autowired
    private IRequirementService requirementService;

    /**
     * 分页查询需求
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:list')")
    @GetMapping("/page")
    public TableDataInfo page(@RequestParam Map<String, Object> query) {
        startPage();
        List<Requirement> list = requirementService.page(query);
        return getDataTable(list);
    }

    /**
     * 创建需求
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:add')")
    @Log(title = "需求", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody Requirement requirement) {
        Long id = requirementService.create(requirement);
        java.util.Map<String, Object> data = new java.util.HashMap<>();
        data.put("id", id);
        return AjaxResult.success(data);
    }

    /**
     * 批量创建需求
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:add')")
    @Log(title = "需求-批量创建", businessType = BusinessType.INSERT)
    @PostMapping("/batch-create")
    public AjaxResult batchCreate(@RequestBody BatchCreateRequest request) {
        try {
            requirementService.batchCreate(request.getProjectId(), request.getRequirements());
            return AjaxResult.success("批量创建成功");
        } catch (Exception e) {
            return AjaxResult.error("批量创建失败：" + e.getMessage());
        }
    }

    /**
     * 获取需求详情
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:query')")
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("id") Long id) {
        return AjaxResult.success(requirementService.detail(id));
    }

    /**
     * 更新需求
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:edit')")
    @Log(title = "需求", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody Requirement requirement) {
        return toAjax(requirementService.update(requirement));
    }

    /**
     * 删除需求
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:remove')")
    @Log(title = "需求", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestParam("id") Long id) {
        return toAjax(requirementService.remove(id));
    }

    /**
     * AI 生成需求
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:ai')")
    @Log(title = "需求-AI生成", businessType = BusinessType.OTHER)
    @PostMapping("/ai-generate")
    public AjaxResult aiGenerate(@RequestBody Map<String, Object> request) {
        return AjaxResult.success(requirementService.aiGenerate(request));
    }

    /**
     * 导入需求数据
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:import')")
    @Log(title = "需求-导入", businessType = BusinessType.IMPORT)
    @PostMapping("/import")
    public AjaxResult importData(@RequestParam("projectId") Long projectId,
                               @RequestParam("file") MultipartFile file) {
        return toAjax(requirementService.importData(projectId, file));
    }

    /**
     * 导出需求数据
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:export')")
    @Log(title = "需求-导出", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(@RequestParam Map<String, Object> query) {
        return AjaxResult.success(requirementService.exportData(query));
    }

    /**
     * 获取处理结果枚举列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:list')")
    @GetMapping("/result-options")
    public AjaxResult getResultOptions() {
        List<Map<String, Object>> options = new ArrayList<>();
        for (RequirementResult result : RequirementResult.values()) {
            Map<String, Object> option = new HashMap<>();
            option.put("code", result.getCode());
            option.put("label", result.getInfo());
            option.put("value", result.getCode());
            options.add(option);
        }
        return AjaxResult.success(options);
    }

    /**
     * 批量更新需求处理结果
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirement:edit')")
    @Log(title = "需求-批量更新处理结果", businessType = BusinessType.UPDATE)
    @PutMapping("/batch-update-result")
    public AjaxResult batchUpdateResult(@RequestBody Map<String, Object> request) {
        try {
            @SuppressWarnings("unchecked")
            List<Long> ids = (List<Long>) request.get("ids");
            String result = (String) request.get("result");
            
            if (ids == null || ids.isEmpty()) {
                return error("请选择需要更新的需求");
            }
            
            if (result == null || result.trim().isEmpty()) {
                return error("请选择处理结果");
            }
            
            // 验证处理结果枚举值
            RequirementResult resultEnum = RequirementResult.getByCode(result);
            if (resultEnum == null) {
                return error("无效的处理结果");
            }
            
            int updatedCount = 0;
            for (Long id : ids) {
                Requirement requirement = new Requirement();
                requirement.setId(id);
                requirement.setResult(result);
                
                int updateResult = requirementService.update(requirement);
                if (updateResult > 0) {
                    updatedCount++;
                }
            }
            
            Map<String, Object> data = new HashMap<>();
            data.put("updatedCount", updatedCount);
            data.put("totalCount", ids.size());
            
            return AjaxResult.success("批量更新成功", data);
        } catch (Exception e) {
            return error("批量更新失败：" + e.getMessage());
        }
    }
    
    /**
     * 批量创建需求请求体
     */
    public static class BatchCreateRequest {
        private Long projectId;
        private List<Requirement> requirements;
        
        public Long getProjectId() {
            return projectId;
        }
        
        public void setProjectId(Long projectId) {
            this.projectId = projectId;
        }
        
        public List<Requirement> getRequirements() {
            return requirements;
        }
        
        public void setRequirements(List<Requirement> requirements) {
            this.requirements = requirements;
        }
    }
}