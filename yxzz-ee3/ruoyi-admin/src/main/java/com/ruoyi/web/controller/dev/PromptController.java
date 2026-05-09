package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;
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
import com.ruoyi.dev.domain.Prompt;
// 移除未使用的导入
// import com.ruoyi.dev.domain.PublicPrompt;
// import com.ruoyi.dev.service.IPublicPromptService;
import com.ruoyi.dev.service.IPromptService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;

/**
 * 提示词管理Controller
 */
@Tag(name = "提示词管理", description = "提示词管理API")
@RestController
@RequestMapping("/api/prompts")
public class PromptController extends BaseController {

    @Autowired
    private IPromptService promptService;

    // 移除不再需要的服务注入
    // @Autowired
    // private IPublicPromptService publicPromptService;

    /**
     * 获取提示词列表（支持关键词与类型筛选，分页）
     */
    @Operation(summary = "获取提示词列表")
    @PreAuthorize("@ss.hasPermi('dev:prompt:list')")
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam Map<String, Object> params) {
        startPage();
        params.put("userId", String.valueOf(getUserId()));
        List<Prompt> list = promptService.selectPromptList(params);
        return getDataTable(list);
    }

    /**
     * 获取提示词详情
     */
    @Operation(summary = "获取提示词详情")
    @PreAuthorize("@ss.hasPermi('dev:prompt:query')")
    @GetMapping("/detail")
    public AjaxResult getInfo(@Parameter(description = "提示词ID") @RequestParam String id) {
        if (StringUtils.isEmpty(id)) {
            return error("提示词ID不能为空");
        }
        Prompt prompt = promptService.selectPromptById(id);
        if (prompt == null) {
            return error("提示词不存在");
        }
        return success(prompt);
    }

    /**
     * 创建提示词（使用Prompt实体类，支持批量标签处理）
     */
    @Operation(summary = "创建提示词")
    @PreAuthorize("@ss.hasPermi('dev:prompt:add')")
    @Log(title = "提示词管理", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult add(@RequestBody Prompt prompt) {
        try {
            int result = promptService.insertPrompt(prompt);
            if (result > 0) {
                return success("创建成功").put("id", prompt.getId());
            } else {
                return error("创建失败");
            }
        } catch (Exception e) {
            return error("创建失败: " + e.getMessage());
        }
    }

    /**
     * 更新提示词（使用Prompt实体类，支持批量标签处理）
     */
    @Operation(summary = "更新提示词")
    @PreAuthorize("@ss.hasPermi('dev:prompt:edit')")
    @Log(title = "提示词管理", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult edit(@RequestBody Prompt prompt) {
        try {
            int result = promptService.updatePrompt(prompt);
            if (result > 0) {
                return success("更新成功");
            } else {
                return error("更新失败");
            }
        } catch (Exception e) {
            return error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 删除提示词
     */
    @Operation(summary = "删除提示词")
    @PreAuthorize("@ss.hasPermi('dev:prompt:remove')")
    @Log(title = "提示词管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@Parameter(description = "提示词ID") @RequestParam String id) {
        try {
            int result = promptService.deletePromptById(id);
            if (result > 0) {
                return success("删除成功");
            } else {
                return error("删除失败");
            }
        } catch (Exception e) {
            return error("删除失败: " + e.getMessage());
        }
    }

    /**
     * 从公共提示词批量导入为Prompt
     * 入参：公共提示词ID列表
     * 行为：按ID查询公共提示词，映射字段到Prompt并批量新增（循环调用服务插入）
     */
    @Operation(summary = "从公共提示词批量导入")
    @PreAuthorize("@ss.hasPermi('dev:prompt:add')")
    @Log(title = "提示词管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch-create-from-public")
    public AjaxResult batchCreateFromPublic(@RequestBody List<String> publicIds) {
        if (publicIds == null || publicIds.isEmpty()) {
            return error("公共提示词ID列表不能为空");
        }
        Map<String, Object> result = promptService.batchCreateFromPublic(publicIds);
        return AjaxResult.success("批量导入完成")
                .put("requestedCount", result.get("requestedCount"))
                .put("successCount", result.get("successCount"))
                .put("createdPromptIds", result.get("createdPromptIds"));
    }
}