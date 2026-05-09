package com.ruoyi.web.controller.dev;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.PublicPrompt;
import com.ruoyi.dev.service.IPublicPromptService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;

/**
 * 公共提示词管理Controller
 */
@Tag(name = "公共提示词管理", description = "公共提示词管理API")
@RestController
@RequestMapping("/api/public-prompts")
public class PublicPromptController extends BaseController {

    @Autowired
    private IPublicPromptService publicPromptService;

    /**
     * 获取提示词列表（返回基本信息，包含可选contentPreview，不返回完整content）
     */
    @Operation(summary = "获取提示词列表")
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam Map<String, Object> params) {
        startPage();
        List<PublicPrompt> list = publicPromptService.selectPublicPromptList(params);
        return getDataTable(list);
    }

    /**
     * 获取提示词详情（包含完整content）
     */
    @Operation(summary = "获取提示词详情")
    @GetMapping("/detail")
    public AjaxResult getInfo(@Parameter(description = "提示词ID") @RequestParam String id) {
        if (StringUtils.isEmpty(id)) {
            return error("提示词ID不能为空");
        }
        PublicPrompt prompt = publicPromptService.selectPublicPromptById(id);
        if (prompt == null) {
            return error("提示词不存在");
        }
        return success(prompt);
    }

    /**
     * 创建提示词
     */
    @Operation(summary = "创建提示词")
    @Log(title = "公共提示词管理", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult add(@RequestBody PublicPrompt prompt) {
        if (StringUtils.isEmpty(prompt.getTitle()) || StringUtils.isEmpty(prompt.getContent()) || StringUtils.isEmpty(prompt.getTypeId())) {
            return error("标题、内容、类型ID为必填项");
        }
        try {
            int result = publicPromptService.insertPublicPrompt(prompt);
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
     * 更新提示词
     */
    @Operation(summary = "更新提示词")
    @Log(title = "公共提示词管理", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult edit(@RequestBody PublicPrompt prompt) {
        if (StringUtils.isEmpty(prompt.getId())) {
            return error("提示词ID不能为空");
        }
        try {
            int result = publicPromptService.updatePublicPrompt(prompt);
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
    @Log(title = "公共提示词管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(@Parameter(description = "提示词ID") @RequestParam String id) {
        if (StringUtils.isEmpty(id)) {
            return error("提示词ID不能为空");
        }
        try {
            int result = publicPromptService.deletePublicPromptById(id);
            if (result > 0) {
                return success("删除成功");
            } else {
                return error("删除失败");
            }
        } catch (Exception e) {
            return error("删除失败: " + e.getMessage());
        }
    }
}