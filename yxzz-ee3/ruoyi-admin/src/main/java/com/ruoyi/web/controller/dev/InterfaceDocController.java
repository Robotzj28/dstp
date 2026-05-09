package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.dev.domain.InterfaceDoc;
import com.ruoyi.dev.domain.dto.InterfaceDocQueryRequest;
import com.ruoyi.dev.domain.dto.InterfaceDocDetailRequest;
import com.ruoyi.dev.service.IInterfaceDocService;

/**
 * 接口文档管理Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/interface-docs")
public class InterfaceDocController extends BaseController
{
    @Autowired
    private IInterfaceDocService interfaceDocService;

    /**
     * 查询接口文档列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:doc:list')")
    @GetMapping("/list")
    public TableDataInfo list(InterfaceDocQueryRequest request)
    {
        startPage();
        List<InterfaceDoc> list = interfaceDocService.selectInterfaceDocListWithRequest(request);
        return getDataTable(list);
    }

    /**
     * 获取接口文档详细信息
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:doc:query')")
    @GetMapping("/detail")
    public AjaxResult detail( InterfaceDocDetailRequest request)
    {
        InterfaceDoc result = interfaceDocService.getInterfaceDocDetail(request);
        
        if (result == null) {
            return AjaxResult.error(40001, "接口文档不存在");
        }
        
        return AjaxResult.success(result);
    }

    /**
     * 新增接口文档
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:doc:add')")
    @Log(title = "接口文档管理", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody InterfaceDoc interfaceDoc)
    {
        // 基础验证
        if (interfaceDoc.getFileName() == null || interfaceDoc.getFileName().trim().isEmpty()) {
            return AjaxResult.error("文件名称不能为空");
        }
        
        if (interfaceDoc.getType() == null || interfaceDoc.getType().trim().isEmpty()) {
            return AjaxResult.error("文档类型不能为空");
        }
        
        // 检查文件名唯一性
        if (!interfaceDocService.checkFileNameUnique(interfaceDoc)) {
            return AjaxResult.error(40003, "文件名称重复");
        }
        
        int result = interfaceDocService.insertInterfaceDoc(interfaceDoc);
        
        if (result > 0) {
            return AjaxResult.success("创建成功", Map.of("id", interfaceDoc.getId()));
        } else {
            return AjaxResult.error("创建失败");
        }
    }

    /**
     * 修改接口文档
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:doc:edit')")
    @Log(title = "接口文档管理", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody InterfaceDoc interfaceDoc)
    {
        // 基础验证
        if (interfaceDoc.getType() == null || interfaceDoc.getType().trim().isEmpty()) {
            return AjaxResult.error("文档类型不能为空");
        }
        
        // 检查文档是否存在
        InterfaceDoc existingDoc = interfaceDocService.selectInterfaceDocByCompositeId(interfaceDoc);
        if (existingDoc == null) {
            return AjaxResult.error(40001, "接口文档不存在");
        }
        
        // 检查文件名唯一性（如果修改了文件名）
        if (interfaceDoc.getFileName() != null && !interfaceDoc.getFileName().trim().isEmpty()) {
            interfaceDoc.setId(existingDoc.getId()); // 设置ID用于唯一性检查
            if (!interfaceDocService.checkFileNameUnique(interfaceDoc)) {
                return AjaxResult.error(40003, "文件名称重复");
            }
        }
        
        int result = interfaceDocService.updateInterfaceDocByCompositeId(interfaceDoc);
        
        if (result > 0) {
            return AjaxResult.success("更新成功", Map.of("id", existingDoc.getId()));
        } else {
            return AjaxResult.error("更新失败");
        }
    }

    /**
     * 删除接口文档
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:doc:remove')")
    @Log(title = "接口文档管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestBody InterfaceDoc interfaceDoc)
    {
        // 基础验证
        if (interfaceDoc.getType() == null || interfaceDoc.getType().trim().isEmpty()) {
            return AjaxResult.error("文档类型不能为空");
        }

        // 检查文档是否存在
        InterfaceDoc existingDoc = interfaceDocService.selectInterfaceDocByCompositeId(interfaceDoc);
        if (existingDoc == null) {
            return AjaxResult.error(40001, "接口文档不存在");
        }
        
        int result = interfaceDocService.deleteInterfaceDocByCompositeId(interfaceDoc);
        
        if (result > 0) {
            return AjaxResult.success("删除成功");
        } else {
            return AjaxResult.error("删除失败");
        }
    }

    /**
     * 导出接口文档
     */
    // @PreAuthorize("@ss.hasPermi('dev:interface:doc:export')")
    @Log(title = "接口文档管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, InterfaceDoc interfaceDoc)
    {
        List<InterfaceDoc> list = interfaceDocService.selectInterfaceDocList(interfaceDoc);
        ExcelUtil<InterfaceDoc> util = new ExcelUtil<InterfaceDoc>(InterfaceDoc.class);
        util.exportExcel(response, list, "接口文档数据");
    }


}
