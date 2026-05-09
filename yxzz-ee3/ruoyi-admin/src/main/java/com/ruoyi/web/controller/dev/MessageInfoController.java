package com.ruoyi.web.controller.dev;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.MessageInfo;
import com.ruoyi.dev.service.IMessageInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;
import java.util.Map;

/**
 * 消息信息Controller
 */
@RestController
@RequestMapping("/api/message-infos")
public class MessageInfoController extends BaseController {

    @Autowired
    private IMessageInfoService messageInfoService;

    /** 列表（分页） */
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam Map<String, Object> query) {
        startPage();
        List<MessageInfo> list = messageInfoService.list(query);
        return getDataTable(list);
    }

    /** 详情 */
    @GetMapping("/{id}")
    public AjaxResult detail(@PathVariable Long id) {
        return AjaxResult.success(messageInfoService.detail(id));
    }

    /** 新增 */
    @Log(title = "消息信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MessageInfo messageInfo) {
        Long id = messageInfoService.create(messageInfo);
        return AjaxResult.success(id);
    }

    /** 修改 */
    @Log(title = "消息信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MessageInfo messageInfo) {
        return toAjax(messageInfoService.update(messageInfo));
    }

    /** 删除（软删除，支持批量） */
    @Log(title = "消息信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(messageInfoService.removeByIds(ids));
    }
}