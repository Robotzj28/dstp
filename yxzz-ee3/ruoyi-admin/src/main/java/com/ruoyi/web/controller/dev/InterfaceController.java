package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;

import com.ruoyi.dev.domain.Interface;

import com.ruoyi.dev.service.IInterfaceService;

/**
 * 接口管理Controller
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
@RestController
@RequestMapping("/api/interfaces")
public class InterfaceController extends BaseController
{
    @Autowired
    private IInterfaceService interfaceService;

    /**
     * 查询接口管理列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:list')")
    @GetMapping("/list")
    public TableDataInfo list(Interface interfaceEntity)
    {
        startPage();
        List<Interface> list = interfaceService.selectInterfaceList(interfaceEntity);
        return getDataTable(list);
    }

    /**
     * 获取接口管理详细信息
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:query')")
    @GetMapping("/detail")
    public AjaxResult getInfo(@RequestParam Long id)
    {
        Interface interfaceEntity = interfaceService.selectInterfaceById(id);
        if (interfaceEntity == null) {
            return error("接口不存在");
        }
        return success(interfaceEntity);
    }

    /**
     * 新增接口管理
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:add')")
    @Log(title = "接口管理", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult add(@RequestBody Interface interfaceEntity)
    {
        try {
            int result = interfaceService.insertInterface(interfaceEntity);
            if (result > 0) {
                return success("创建成功");
            } else {
                return error("创建失败");
            }
        } catch (RuntimeException e) {
            return error(e.getMessage());
        }
    }

    /**
     * 新增接口管理
     */
    @PreAuthorize("@ss.hasPermi('dev:interface:add')")
    @Log(title = "接口管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch-create")
    public AjaxResult batchAdd(@RequestBody List<Interface> interfaceList)
    {
        try {
            interfaceService.batchAdd(interfaceList);
            return success("创建成功");
        } catch (RuntimeException e) {
            return error(e.getMessage());
        }
    }

    /**
     * 修改接口管理
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:edit')")
    @Log(title = "接口管理", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult edit(@RequestBody Interface interfaceEntity)
    {
        try {
            int result = interfaceService.updateInterface(interfaceEntity);
            if (result > 0) {
                return success("更新成功");
            } else {
                return error("更新失败");
            }
        } catch (RuntimeException e) {
            return error(e.getMessage());
        }
    }

    /**
     * 删除接口管理
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:remove')")
    @Log(title = "接口管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/delete")
    public AjaxResult remove(@RequestParam Long id)
    {
        try {
            int result = interfaceService.deleteInterfaceById(id);
            if (result > 0) {
                return success("删除成功");
            } else {
                return error("删除失败");
            }
        } catch (RuntimeException e) {
            return error(e.getMessage());
        }
    }


    /**
     * 导出接口文档
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:export')")
    @Log(title = "接口管理", businessType = BusinessType.EXPORT)
    @GetMapping("/export")
    public AjaxResult export(
            @RequestParam(required = false) String ids,
            @RequestParam(required = false) Long platformId,
            @RequestParam(required = false) Long moduleId,
            @RequestParam(required = false) Long menuId,
            @RequestParam String exportFormat,
            @RequestParam(defaultValue = "true") Boolean includeExample)
    {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("ids", ids);
            params.put("platformId", platformId);
            params.put("moduleId", moduleId);
            params.put("menuId", menuId);
            params.put("exportFormat", exportFormat);
            params.put("includeExample", includeExample);
            
            Map<String, Object> result = interfaceService.exportInterfaceDoc(params);
            return success().put("msg", "导出成功").put("data", result);
        } catch (RuntimeException e) {
            return error(e.getMessage());
        }
    }

    /**
     * 获取接口统计信息
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:query')")
    @GetMapping("/statistics")
    public AjaxResult statistics(@RequestParam Long projectId)
    {
        Map<String, Object> result = new HashMap<>();
        
        // 总接口数量
        int totalCount = interfaceService.countInterfacesByProjectId(projectId);
        result.put("totalCount", totalCount);
        
        // 各状态接口数量
        Map<String, Integer> statusCount = new HashMap<>();
        statusCount.put("developing", interfaceService.countInterfacesByStatus(projectId, "developing"));
        statusCount.put("completed", interfaceService.countInterfacesByStatus(projectId, "completed"));
        statusCount.put("tested", interfaceService.countInterfacesByStatus(projectId, "tested"));
        statusCount.put("deprecated", interfaceService.countInterfacesByStatus(projectId, "deprecated"));
        result.put("statusCount", statusCount);
        
        return success(result);
    }

    /**
     * 检查接口路径和方法是否重复
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:query')")
    @GetMapping("/check-duplicate")
    public AjaxResult checkDuplicate(
            @RequestParam String path,
            @RequestParam String method,
            @RequestParam Long menuId,
            @RequestParam(required = false) Long excludeId)
    {
        boolean isDuplicate = interfaceService.checkPathMethodDuplicate(path, method, menuId, excludeId);
        
        Map<String, Object> result = new HashMap<>();
        result.put("isDuplicate", isDuplicate);
        result.put("message", isDuplicate ? "接口路径和方法组合重复" : "接口路径和方法组合可用");
        
        return success(result);
    }
}
