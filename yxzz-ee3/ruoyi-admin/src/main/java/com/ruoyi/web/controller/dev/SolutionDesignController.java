package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.SolutionDesign;
import com.ruoyi.dev.domain.LogicDiagram;
import com.ruoyi.dev.domain.NodeDescription;
import com.ruoyi.dev.service.ISolutionDesignService;

/**
 * 解决方案设计Controller
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
@RestController
@RequestMapping("/api/solution-designs")
public class SolutionDesignController extends BaseController {
    
    private static final Logger logger = LoggerFactory.getLogger(SolutionDesignController.class);

    @Autowired
    private ISolutionDesignService solutionDesignService;

    /**
     * 获取解决方案详情
     */
    // @PreAuthorize("@ss.hasPermi('dev:solutionDesign:query')")
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam Long scenarioId, @RequestParam Long projectId) {
        try {
            if (scenarioId == null || projectId == null) {
                return error("场景ID和项目ID不能为空");
            }
            SolutionDesign solutionDesign = solutionDesignService.getDetail(scenarioId, projectId);
            return AjaxResult.success(solutionDesign);
        } catch (Exception e) {
            logger.error("获取解决方案详情失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 修改业务逻辑图
     */
    // @PreAuthorize("@ss.hasPermi('dev:solutionDesign:edit')")
    @Log(title = "业务逻辑图", businessType = BusinessType.UPDATE)
    @PostMapping("/logic-diagram/save")
    public AjaxResult saveLogicDiagram(@RequestBody LogicDiagram logicDiagram) {
        try {
            // 参数验证
            if (logicDiagram.getScenarioId() == null || logicDiagram.getProjectId() == null) {
                return error("场景ID和项目ID不能为空");
            }
            
            Map<String, Object> result = solutionDesignService.saveLogicDiagram(logicDiagram);
            
            return AjaxResult.success("业务逻辑图保存成功", result);
        } catch (Exception e) {
            logger.error("保存业务逻辑图失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 获取节点描述列表
     */
    // @PreAuthorize("@ss.hasPermi('dev:solutionDesign:list')")
    @GetMapping("/node-descriptions/list")
    public TableDataInfo getNodeDescriptionList(@RequestParam String logicDiagramId,
                                                @RequestParam Long scenarioId,
                                                @RequestParam Long projectId,
                                                @RequestParam(required = false) String nodeType,
                                                @RequestParam(required = false) String keyword) {
        try {
            startPage();
            List<NodeDescription> list = solutionDesignService.getNodeDescriptionList(
                logicDiagramId, scenarioId, projectId, nodeType, keyword);
            return getDataTable(list);
        } catch (Exception e) {
            logger.error("获取节点描述列表失败", e);
            return getDataTable(new java.util.ArrayList<>());
        }
    }

    /**
     * 创建节点描述
     */
    // @PreAuthorize("@ss.hasPermi('dev:solutionDesign:add')")
    @Log(title = "节点描述", businessType = BusinessType.INSERT)
    @PostMapping("/node-descriptions/create")
    public AjaxResult createNodeDescription(@RequestBody NodeDescription nodeDescription) {
        try {
            Map<String, Object> result = solutionDesignService.createNodeDescription(nodeDescription);
            
            return AjaxResult.success("节点描述创建成功", result);
        } catch (Exception e) {
            logger.error("创建节点描述失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 批量创建节点描述
     */
    // @PreAuthorize("@ss.hasPermi('dev:solutionDesign:add')")
    @Log(title = "节点描述", businessType = BusinessType.INSERT)
    @PostMapping("/node-descriptions/batch-create")
    public AjaxResult batchCreateNodeDescriptions(@RequestBody List<NodeDescription> nodeDescriptions) {
        try {
            if (nodeDescriptions == null || nodeDescriptions.isEmpty()) {
                return error("节点描述列表不能为空");
            }
            
            Map<String, Object> result = solutionDesignService.batchCreateNodeDescriptions(nodeDescriptions);
            
            return AjaxResult.success("批量创建节点描述成功", result);
        } catch (Exception e) {
            logger.error("批量创建节点描述失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 更新节点描述
     */
    // @PreAuthorize("@ss.hasPermi('dev:solutionDesign:edit')")
    @Log(title = "节点描述", businessType = BusinessType.UPDATE)
    @PutMapping("/node-descriptions/update")
    public AjaxResult updateNodeDescription(@RequestBody NodeDescription nodeDescription) {
        try {
            int result = solutionDesignService.updateNodeDescription(nodeDescription);
            
            if (result > 0) {
                return AjaxResult.success("节点描述更新成功");
            } else {
                return error("节点描述更新失败");
            }
        } catch (Exception e) {
            logger.error("更新节点描述失败", e);
            return error(e.getMessage());
        }
    }

    /**
     * 删除节点描述
     */
    // @PreAuthorize("@ss.hasPermi('dev:solutionDesign:remove')")
    @Log(title = "节点描述", businessType = BusinessType.DELETE)
    @DeleteMapping("/node-descriptions/remove")
    public AjaxResult removeNodeDescription(@RequestParam String id) {
        try {
            if (StringUtils.isEmpty(id)) {
                return error("节点描述ID不能为空");
            }
            
            int result = solutionDesignService.removeNodeDescription(id);
            
            if (result > 0) {
                return AjaxResult.success("节点描述删除成功");
            } else {
                return error("节点描述删除失败");
            }
        } catch (Exception e) {
            logger.error("删除节点描述失败", e);
            return error(e.getMessage());
        }
    }
}
