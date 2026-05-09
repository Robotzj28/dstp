package com.ruoyi.web.controller.dev;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.BusinessFlowDiagram;
import com.ruoyi.dev.service.IBusinessFlowDiagramService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 业务流程图Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/business-flows")
public class BusinessFlowDiagramController extends BaseController {
    
    @Autowired
    private IBusinessFlowDiagramService businessFlowDiagramService;

    /**
     * 获取流程图列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:businessFlowDiagram:list')")
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam Long projectId,
                              @RequestParam(required = false) Long functionListId) {
        
        try {
            startPage();
            
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("projectId", projectId);
            params.put("functionListId", functionListId);
            List<BusinessFlowDiagram> list = businessFlowDiagramService.selectBusinessFlowDiagramListWithParams(params);
            return getDataTable(list);
            
        } catch (Exception e) {
            logger.error("获取业务流程图列表失败", e);
            return getDataTable(null);
        }
    }

    /**
     * 创建流程图
     */
    // @PreAuthorize("@ss.hasPermi('dev:businessFlowDiagram:add')")
    @Log(title = "业务流程图", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody BusinessFlowDiagram businessFlowDiagram) {
        
        try {
            // 参数验证
            if (businessFlowDiagram.getProjectId() == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            
            if (businessFlowDiagram.getFileName() == null || businessFlowDiagram.getFileName().trim().isEmpty()) {
                return AjaxResult.error("文件名称不能为空");
            }
            int result = businessFlowDiagramService.insertBusinessFlowDiagram(businessFlowDiagram);
            
            if (result > 0) {
                Map<String, Object> data = new HashMap<>();
                data.put("id", businessFlowDiagram.getId());
                return AjaxResult.success("创建成功", data);
            } else {
                return AjaxResult.error("创建失败");
            }
            
        } catch (Exception e) {
            logger.error("创建业务流程图失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 流程图详情
     */
    // @PreAuthorize("@ss.hasPermi('dev:businessFlowDiagram:query')")
    @GetMapping("/detail")
    public AjaxResult detail(
                             @RequestParam Long projectId,
                             @RequestParam Long functionListId) {
        
        try {
            if (projectId == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            
            if (functionListId == null) {
                return AjaxResult.error("功能清单ID不能为空");
            }
            
            BusinessFlowDiagram diagram = businessFlowDiagramService.selectBusinessFlowDiagramByIdAndAuth(projectId, functionListId);
            if (diagram == null) {
                return AjaxResult.error("流程图不存在或无权限访问");
            }
            
            return AjaxResult.success(diagram);
            
        } catch (Exception e) {
            logger.error("获取业务流程图详情失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 更新流程图
     */
    // @PreAuthorize("@ss.hasPermi('dev:businessFlowDiagram:edit')")
    @Log(title = "业务流程图", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody BusinessFlowDiagram businessFlowDiagram) {
        
        try {
            // 参数验证
            if (businessFlowDiagram.getId() == null) {
                return AjaxResult.error("流程图ID不能为空");
            }
            
            if (businessFlowDiagram.getProjectId() == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            
            int result = businessFlowDiagramService.updateBusinessFlowDiagram(businessFlowDiagram);
            
            if (result > 0) {
                Map<String, Object> data = new HashMap<>();
                data.put("id", businessFlowDiagram.getId());
                return AjaxResult.success("更新成功", data);
            } else {
                return AjaxResult.error("更新失败");
            }
            
        } catch (Exception e) {
            logger.error("更新业务流程图失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 删除流程图
     */
    // @PreAuthorize("@ss.hasPermi('dev:businessFlowDiagram:remove')")
    @Log(title = "业务流程图", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestBody Map<String, Object> params) {
        
        try {
            // 参数验证
            Long projectId = params.get("projectId") != null ? Long.valueOf(params.get("projectId").toString()) : null;
            Long functionListId = params.get("functionListId") != null ? Long.valueOf(params.get("functionListId").toString()) : null;

            if (projectId == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            
            if (functionListId == null) {
                return AjaxResult.error("功能清单ID不能为空");
            }
            
            // 验证流程图是否存在并属于指定项目和功能清单
            BusinessFlowDiagram existing = businessFlowDiagramService.selectBusinessFlowDiagramByIdAndAuth(projectId, functionListId);
            if (existing == null) {
                return AjaxResult.error("流程图不存在或无权限访问");
            }
            
            int result = businessFlowDiagramService.deleteBusinessFlowDiagramById(existing.getId());
            
            if (result > 0) {
                return AjaxResult.success("删除成功");
            } else {
                return AjaxResult.error("删除失败");
            }
            
        } catch (Exception e) {
            logger.error("删除业务流程图失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }
}
