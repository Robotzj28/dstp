package com.ruoyi.web.controller.dev;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.FunctionLogicDiagram;
import com.ruoyi.dev.service.IFunctionLogicDiagramService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 功能逻辑图Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/function-diagrams")
public class FunctionLogicDiagramController extends BaseController {
    
    @Autowired
    private IFunctionLogicDiagramService functionLogicDiagramService;

    /**
     * 获取功能逻辑图列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:functionLogicDiagram:list')")
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam Long projectId,
                              @RequestParam Long functionListId) {
        
        try {
            startPage();
            
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("projectId", projectId);
            params.put("functionListId", functionListId);
            List<FunctionLogicDiagram> list = functionLogicDiagramService.selectFunctionLogicDiagramListWithParams(params);
            return getDataTable(list);
            
        } catch (Exception e) {
            logger.error("获取功能逻辑图列表失败", e);
            // 返回空列表而不是null
            return getDataTable(new ArrayList<>());
        }
    }

    /**
     * 创建功能逻辑图
     */
    // @PreAuthorize("@ss.hasPermi('dev:functionLogicDiagram:add')")
    @Log(title = "功能逻辑图", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody FunctionLogicDiagram functionLogicDiagram,
                             @RequestParam(required = false) MultipartFile file) {
        
        try {
            // 参数验证
            if (functionLogicDiagram.getProjectId() == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            
            if (functionLogicDiagram.getFunctionListId() == null) {
                return AjaxResult.error("功能清单ID不能为空");
            }
            int result = functionLogicDiagramService.insertFunctionLogicDiagram(functionLogicDiagram);
            
            if (result > 0) {
                Map<String, Object> data = new HashMap<>();
                data.put("id", functionLogicDiagram.getId());
                return AjaxResult.success("创建成功", data);
            } else {
                return AjaxResult.error("创建失败");
            }
            
        } catch (Exception e) {
            logger.error("创建功能逻辑图失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 获取功能逻辑图详情
     */
    // @PreAuthorize("@ss.hasPermi('dev:functionLogicDiagram:query')")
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
            
            FunctionLogicDiagram diagram = functionLogicDiagramService.selectFunctionLogicDiagramByIdAndAuth(projectId, functionListId);
            if (diagram == null) {
                return AjaxResult.error("图形不存在或无权限访问");
            }
            
            return AjaxResult.success(diagram);
            
        } catch (Exception e) {
            logger.error("获取功能逻辑图详情失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 更新功能逻辑图
     */
    // @PreAuthorize("@ss.hasPermi('dev:functionLogicDiagram:edit')")
    @Log(title = "功能逻辑图", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody FunctionLogicDiagram functionLogicDiagram,
                             @RequestParam(required = false) MultipartFile file) {
        
        try {
            // 参数验证
            if (functionLogicDiagram.getId() == null) {
                return AjaxResult.error("图ID不能为空");
            }
            
            if (functionLogicDiagram.getProjectId() == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            
            if (functionLogicDiagram.getFunctionListId() == null) {
                return AjaxResult.error("功能清单ID不能为空");
            }
            
            // 如果有文件上传，处理文件
            if (file != null && !file.isEmpty()) {
                // TODO: 实现文件上传逻辑
                functionLogicDiagram.setFileSize(file.getSize());
                functionLogicDiagram.setFileUrl("https://cdn.example.com/diagrams/" + file.getOriginalFilename());
            }
            
            int result = functionLogicDiagramService.updateFunctionLogicDiagram(functionLogicDiagram);
            
            if (result > 0) {
                return AjaxResult.success("更新成功");
            } else {
                return AjaxResult.error("更新失败");
            }
            
        } catch (Exception e) {
            logger.error("更新功能逻辑图失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 删除功能逻辑图
     */
    // @PreAuthorize("@ss.hasPermi('dev:functionLogicDiagram:remove')")
    @Log(title = "功能逻辑图", businessType = BusinessType.DELETE)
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
            
            // 验证图是否存在并属于指定项目和功能清单
            FunctionLogicDiagram existing = functionLogicDiagramService.selectFunctionLogicDiagramByIdAndAuth(projectId, functionListId);
            if (existing == null) {
                return AjaxResult.error("图形不存在或无权限访问");
            }
            
            int result = functionLogicDiagramService.deleteFunctionLogicDiagramById(existing.getId());
            
            if (result > 0) {
                return AjaxResult.success("删除成功");
            } else {
                return AjaxResult.error("删除失败");
            }
            
        } catch (Exception e) {
            logger.error("删除功能逻辑图失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }
}
