package com.ruoyi.web.controller.dev;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.TechnicalDesign;
import com.ruoyi.dev.service.ITechnicalDesignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 技术设计Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/technical-designs")
public class TechnicalDesignController extends BaseController {

    @Autowired
    private ITechnicalDesignService technicalDesignService;

    /**
     * 查询技术设计列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:technicalDesign:list')")
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam(required = true) Long projectId,
                              @RequestParam(required = true) Long functionListId,
                              @RequestParam(required = false) String keyword,
                              @RequestParam(required = true) Integer type) {

        // 构建查询参数
        Map<String, Object> params = new HashMap<>();
        params.put("projectId", projectId);
        params.put("functionListId", functionListId);
        params.put("type", type);
        params.put("keyword", keyword);
        startPage();
        List<TechnicalDesign> list = technicalDesignService.selectTechnicalDesignListWithParams(params);
        return getDataTable(list);
    }


    /**
     * 获取技术设计详细信息
     */
    // @PreAuthorize("@ss.hasPermi('dev:technicalDesign:query')")
    @GetMapping("/detail")
    public AjaxResult getInfo(@RequestParam(required = true) Long projectId,
                              @RequestParam(required = true) Long functionListId,
                              @RequestParam(required = true) Integer type) {
        return success(technicalDesignService.selectTechnicalDesignByAuth(projectId, functionListId, type));
    }

    /**
     * 新增技术设计
     */
    // @PreAuthorize("@ss.hasPermi('dev:technicalDesign:add')")
    @Log(title = "技术设计", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult add(@RequestBody TechnicalDesign technicalDesign) {
        return toAjax(technicalDesignService.insertTechnicalDesign(technicalDesign));
    }

    /**
     * 修改技术设计
     */
    // @PreAuthorize("@ss.hasPermi('dev:technicalDesign:edit')")
    @Log(title = "技术设计", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult edit(@RequestBody TechnicalDesign technicalDesign) {
        return toAjax(technicalDesignService.updateTechnicalDesignByProjectAndFunction(technicalDesign));
    }

    /**
     * 删除技术设计
     */
    // @PreAuthorize("@ss.hasPermi('dev:technicalDesign:remove')")
    @Log(title = "技术设计", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@RequestBody TechnicalDesign technicalDesign) {
        return toAjax(technicalDesignService.deleteTechnicalDesignByProjectAndFunction(technicalDesign.getProjectId(),
        technicalDesign.getFunctionListId(), technicalDesign.getType()));
    }
}