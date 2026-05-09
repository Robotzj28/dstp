package com.ruoyi.web.controller.dev;

import java.util.List;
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
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.TableRelation;
import com.ruoyi.dev.domain.dto.TableRelationQueryRequest;
import com.ruoyi.dev.domain.dto.TableRelationDetailRequest;
import com.ruoyi.dev.service.ITableRelationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import jakarta.validation.Valid;

/**
 * 库表关系图管理Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/table-relations")
public class TableRelationController extends BaseController
{
    @Autowired
    private ITableRelationService tableRelationService;

    /**
     * 查询库表关系图列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:tableRelation:list')")
    @GetMapping("/list")
    public TableDataInfo list(TableRelationQueryRequest request)
    {
        startPage();
        List<TableRelation> list = tableRelationService.selectTableRelationList(request);
        return getDataTable(list);
    }

    /**
     * 导出库表关系图列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:tableRelation:export')")
    @Log(title = "库表关系图管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TableRelationQueryRequest request)
    {
        List<TableRelation> list = tableRelationService.selectTableRelationList(request);
        ExcelUtil<TableRelation> util = new ExcelUtil<TableRelation>(TableRelation.class);
        util.exportExcel(response, list, "库表关系图管理数据");
    }

    /**
     * 获取库表关系图详细信息
     */
    // @PreAuthorize("@ss.hasPermi('dev:tableRelation:query')")
    @GetMapping("/detail")
    public AjaxResult getInfo(@Valid TableRelationDetailRequest request)
    {
        TableRelation tableRelation = tableRelationService.selectTableRelationByCompositeId(request);
        if (tableRelation == null)
        {
            return error("库表关系图不存在");
        }
        return success(tableRelation);
    }

    /**
     * 新增库表关系图
     */
    // @PreAuthorize("@ss.hasPermi('dev:tableRelation:add')")
    @Log(title = "库表关系图管理", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult add(@Valid @RequestBody TableRelation tableRelation)
    {
        // 基础字段验证
        if (tableRelation.getFileName() == null || tableRelation.getFileName().trim().isEmpty())
        {
            return error("文件名称不能为空");
        }
        
        if (tableRelation.getType() == null || tableRelation.getType().trim().isEmpty())
        {
            return error("关系图类型不能为空");
        }
        
        // 检查文件名唯一性
        if (!tableRelationService.checkFileNameUnique(tableRelation))
        {
            return error("同一层级下文件名称重复");
        }
        
        tableRelation.setCreateBy(getNickName());
        return toAjax(tableRelationService.insertTableRelation(tableRelation));
    }

    /**
     * 修改库表关系图
     */
    // @PreAuthorize("@ss.hasPermi('dev:tableRelation:edit')")
    @Log(title = "库表关系图管理", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult edit(@Valid @RequestBody TableRelation tableRelation)
    {
        // 基础字段验证
        if (tableRelation.getType() == null || tableRelation.getType().trim().isEmpty())
        {
            return error("关系图类型不能为空");
        }
        
        // 根据组合ID查找现有记录
        TableRelationDetailRequest detailRequest = new TableRelationDetailRequest();
        detailRequest.setProjectId(tableRelation.getProjectId());
        detailRequest.setEndpointId(tableRelation.getEndpointId());
        detailRequest.setModuleId(tableRelation.getModuleId());
        detailRequest.setMenuId(tableRelation.getMenuId());
        detailRequest.setFunctionId(tableRelation.getFunctionId());
        detailRequest.setType(tableRelation.getType());
        
        TableRelation existingRelation = tableRelationService.selectTableRelationByCompositeId(detailRequest);
        if (existingRelation == null)
        {
            return error("库表关系图不存在");
        }
        
        // 如果修改了文件名，检查唯一性
        if (tableRelation.getFileName() != null && !tableRelation.getFileName().trim().isEmpty())
        {
            tableRelation.setId(existingRelation.getId()); // 设置ID用于排除自身的唯一性检查
            if (!tableRelationService.checkFileNameUnique(tableRelation))
            {
                return error("同一层级下文件名称重复");
            }
        }
        
        tableRelation.setUpdateBy(getNickName());
        return toAjax(tableRelationService.updateTableRelationByCompositeId(tableRelation));
    }

    /**
     * 删除库表关系图
     */
    // @PreAuthorize("@ss.hasPermi('dev:tableRelation:remove')")
    @Log(title = "库表关系图管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@Valid @RequestBody TableRelationDetailRequest request)
    {
        // 基础字段验证
        if (request.getType() == null || request.getType().trim().isEmpty())
        {
            return error("关系图类型不能为空");
        }

        // 检查关系图是否存在
        TableRelation existingRelation = tableRelationService.selectTableRelationByCompositeId(request);
        if (existingRelation == null)
        {
            return error("库表关系图不存在");
        }

        return toAjax(tableRelationService.deleteTableRelationByCompositeId(request));
    }
}
