package com.ruoyi.web.controller.dev;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.RequirementDocument;
import com.ruoyi.dev.service.IRequirementDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 需求文档Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/requirement-documents")
public class RequirementDocumentController extends BaseController {
    
    @Autowired
    private IRequirementDocumentService requirementDocumentService;

    /**
     * 获取文档列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirementDocument:list')")
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam Long projectId,
                              @RequestParam Long functionListId,
                              @RequestParam(required = false) Integer type) {
        
        try {
            startPage();
            
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("projectId", projectId);
            params.put("functionListId", functionListId);
            if (type != null) {
                params.put("type", type);
            }
            List<RequirementDocument> list = requirementDocumentService.selectRequirementDocumentListWithParams(params);
            return getDataTable(list);
            
        } catch (Exception e) {
            logger.error("获取需求文档列表失败", e);
            return getDataTable(null);
        }
    }

    /**
     * 创建文档
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirementDocument:add')")
    @Log(title = "需求文档", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody RequirementDocument requirementDocument) {
        
        try {
            // 参数验证
            if (requirementDocument.getProjectId() == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            
            if (requirementDocument.getFunctionListId() == null) {
                return AjaxResult.error("功能清单ID不能为空");
            }
            
            if (requirementDocument.getType() == null) {
                return AjaxResult.error("类型不能为空");
            }
            
            if (requirementDocument.getType() < 1 || requirementDocument.getType() > 4) {
                return AjaxResult.error("类型值无效，请选择1-4之间的值（1端、2模块、3菜单、4功能清单）");
            }
            
            int result = requirementDocumentService.insertRequirementDocument(requirementDocument);
            
            if (result > 0) {
                Map<String, Object> data = new HashMap<>();
                data.put("id", requirementDocument.getId());
                return AjaxResult.success("创建成功", data);
            } else {
                return AjaxResult.error("创建失败");
            }
            
        } catch (Exception e) {
            logger.error("创建需求文档失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 文档详情
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirementDocument:query')")
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam Long projectId,
                             @RequestParam Long functionListId,
                             @RequestParam(required = false) Integer type) {
        
        try {
            // 参数验证
            if (projectId == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            
            if (functionListId == null) {
                return AjaxResult.error("功能清单ID不能为空");
            }
            
            RequirementDocument document = requirementDocumentService.selectRequirementDocumentByAuth(projectId, functionListId, type);
            if (document == null) {
                return AjaxResult.error("文档不存在或无权限访问");
            }
            
            return AjaxResult.success(document);
            
        } catch (Exception e) {
            logger.error("获取需求文档详情失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 更新文档
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirementDocument:edit')")
    @Log(title = "需求文档", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody RequirementDocument requirementDocument) {
        
        try {
            // 参数验证
            if (requirementDocument.getProjectId() == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            
            if (requirementDocument.getFunctionListId() == null) {
                return AjaxResult.error("功能清单ID不能为空");
            }
            
            if (requirementDocument.getType() != null && (requirementDocument.getType() < 1 || requirementDocument.getType() > 4)) {
                return AjaxResult.error("类型值无效，请选择1-4之间的值（1端、2模块、3菜单、4功能清单）");
            }
            
            // 验证文档是否存在
            RequirementDocument existing = requirementDocumentService.selectRequirementDocumentByAuth(
                requirementDocument.getProjectId(), requirementDocument.getFunctionListId(), requirementDocument.getType());
            if (existing == null) {
                return AjaxResult.error("文档不存在或无权限访问");
            }
            
            // 设置ID用于更新
            requirementDocument.setId(existing.getId());

            int result = requirementDocumentService.updateRequirementDocument(requirementDocument);
            
            if (result > 0) {
                return AjaxResult.success("更新成功");
            } else {
                return AjaxResult.error("更新失败");
            }
            
        } catch (Exception e) {
            logger.error("更新需求文档失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 删除文档
     */
    // @PreAuthorize("@ss.hasPermi('dev:requirementDocument:remove')")
    @Log(title = "需求文档", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestParam Long projectId, 
                           @RequestParam Long functionListId, 
                           @RequestParam(required = false) Integer type) {
        
        try {
            // 参数验证
            if (projectId == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            
            if (functionListId == null) {
                return AjaxResult.error("功能清单ID不能为空");
            }
            
            // 验证文档是否存在并属于指定项目和功能清单
            RequirementDocument existing = requirementDocumentService.selectRequirementDocumentByAuth(projectId, functionListId, type);
            if (existing == null) {
                return AjaxResult.error("文档不存在或无权限访问");
            }
            
            int result = requirementDocumentService.deleteRequirementDocumentById(existing.getId());
            
            if (result > 0) {
                return AjaxResult.success("删除成功");
            } else {
                return AjaxResult.error("删除失败");
            }
            
        } catch (Exception e) {
            logger.error("删除需求文档失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }
}