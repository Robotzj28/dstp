package com.ruoyi.web.controller.project;

import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.dev.domain.RuleConfig;
import com.ruoyi.dev.service.project.IRuleConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 资金池规则配置Controller
 * 
 * @author yxzz
 */
@RestController
@RequestMapping("/rule-config")
public class RuleConfigController extends BaseController {
    @Autowired
    private IRuleConfigService ruleConfigService;

    /**
     * 获取规则列表
     */
    @RequiresPermissions("tool:rule-config:list")
    @GetMapping("/list")
    public TableDataInfo list(RuleConfig ruleConfig) {
        startPage();
        List<RuleConfig> list = ruleConfigService.selectRuleConfigList(ruleConfig);
        return getDataTable(list);
    }

    /**
     * 查询规则详情
     */
    @RequiresPermissions("tool:rule-config:query")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(ruleConfigService.selectRuleConfigById(id));
    }

    /**
     * 新增规则
     */
    @RequiresPermissions("tool:rule-config:add")
    @PostMapping
    public AjaxResult add(@RequestBody RuleConfig ruleConfig) {
        ruleConfigService.insertRuleConfig(ruleConfig);
        return AjaxResult.success()
                .put("id", ruleConfig.getId())
                .put("ruleNo", ruleConfig.getRuleNo());
    }

    /**
     * 修改规则
     */
    @RequiresPermissions("tool:rule-config:edit")
    @PutMapping
    public AjaxResult edit(@RequestBody RuleConfig ruleConfig) {
        return toAjax(ruleConfigService.updateRuleConfig(ruleConfig));
    }

    /**
     * 删除规则
     */
    @RequiresPermissions("tool:rule-config:remove")
    @DeleteMapping("/{id}")
    public AjaxResult remove(@PathVariable Long id) {
        return toAjax(ruleConfigService.deleteRuleConfigById(id));
    }
    
    /**
     * 切换规则状态
     */
    @RequiresPermissions("tool:rule-config:edit")
    @PatchMapping("/status")
    public AjaxResult changeStatus(@RequestBody RuleConfig ruleConfig) {
        return toAjax(ruleConfigService.changeStatus(ruleConfig.getId(), ruleConfig.getStatus()));
    }

    /**
     * 查看流程图
     */
    @RequiresPermissions("tool:rule-config:query")
    @GetMapping("/{id}/{ruleTypeToUse}/graph/view")
    public AjaxResult viewGraph(@PathVariable("id") Long id, @PathVariable("ruleTypeToUse") String ruleTypeToUse) {
        return success().put("graphData", ruleConfigService.viewRuleGraph(id, ruleTypeToUse));
    }

}