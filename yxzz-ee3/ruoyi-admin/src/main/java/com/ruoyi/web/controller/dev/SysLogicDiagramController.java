package com.ruoyi.web.controller.dev;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.SysLogicDiagram;
import com.ruoyi.dev.service.ISysLogicDiagramService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 系统开发-逻辑图 接口
 */
@RestController
@RequestMapping("/dev/sys/logicDiagram")
public class SysLogicDiagramController extends BaseController {

    @Autowired
    private ISysLogicDiagramService logicDiagramService;

    // 4.1 获取逻辑图列表（分页）
    @GetMapping("/list")
    public TableDataInfo list(SysLogicDiagram query) {
        startPage();
        List<SysLogicDiagram> list = logicDiagramService.selectSysLogicDiagramList(query);
        return getDataTable(list);
    }

    // 4.2 创建逻辑图
    @PostMapping
    public AjaxResult add(@RequestBody SysLogicDiagram body) {
        return toAjax(logicDiagramService.insertSysLogicDiagram(body));
    }

    // 4.3 获取逻辑图详情
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id, @RequestParam Long projectId) {
        SysLogicDiagram data = logicDiagramService.selectByIdAndProject(id, projectId);
        return AjaxResult.success(data);
    }

    // 4.4 更新逻辑图
    @PutMapping
    public AjaxResult edit(@RequestBody SysLogicDiagram body) {
        return toAjax(logicDiagramService.updateSysLogicDiagram(body));
    }

    // 4.5 删除逻辑图
    @DeleteMapping("/{id}")
    public AjaxResult remove(@PathVariable Long id, @RequestParam Long projectId) {
        return toAjax(logicDiagramService.deleteByIdAndProject(id, projectId));
    }

    // 4.6 通过模块类型获取逻辑图列表（不分页，按 createTime 倒序）
    @GetMapping("/listByModuleType")
    public AjaxResult listByModuleType(@RequestParam Long projectId,
                                       @RequestParam Integer moduleType,
                                       @RequestParam(required = false) String keyword) {
        Map<String, Object> params = new HashMap<>();
        params.put("projectId", projectId);
        params.put("moduleType", moduleType);
        if (StringUtils.isNotEmpty(keyword)) {
            params.put("keyword", keyword);
        }
        List<SysLogicDiagram> list = logicDiagramService.selectSysLogicDiagramListWithParams(params);
        return AjaxResult.success(list);
    }
}