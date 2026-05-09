package com.ruoyi.web.controller.dev;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.MessageUser;
import com.ruoyi.dev.service.IMessageUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 用户消息收件箱 Controller
 */
@RestController
@RequestMapping("/api/message-users")
public class MessageUserController extends BaseController {

    @Autowired
    private IMessageUserService messageUserService;

    /** 列表（分页） */
    @GetMapping("/list")
    public TableDataInfo list(@RequestParam Map<String, Object> query) {
        startPage();
        List<MessageUser> list = messageUserService.list(query);
        return getDataTable(list);
    }

    /** 详情 */
    @GetMapping("/{id}")
    public AjaxResult detail(@PathVariable Long id) {
        return AjaxResult.success(messageUserService.detail(id));
    }

    /** 新增 */
    @Log(title = "用户消息收件箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MessageUser messageUser) {
        Long id = messageUserService.create(messageUser);
        return AjaxResult.success(id);
    }

    /** 修改 */
    @Log(title = "用户消息收件箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MessageUser messageUser) {
        return toAjax(messageUserService.update(messageUser));
    }

    /** 删除（软删除，支持批量） */
    @Log(title = "用户消息收件箱", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(messageUserService.removeByIds(ids));
    }

    /** 查询我收到的消息 */
    @Log(title = "用户消息收件箱", businessType = BusinessType.OTHER)
    @GetMapping("/received")
    public AjaxResult myReceived(@RequestParam(value = "projectId", required = false) Long projectId) {
        startPage();
        List<MessageUser> list = messageUserService.myReceived(projectId);
        return AjaxResult.success(list);
    }

    /** 批量发送消息：根据 userIdList 批量创建消息用户记录 */
    @Log(title = "用户消息收件箱", businessType = BusinessType.INSERT)
    @PostMapping("/send")
    public AjaxResult send(@RequestBody MessageUser messageUser) {
        int rows = messageUserService.batchCreate(messageUser);
        return AjaxResult.success(rows);
    }

    /** 标记为已读 */
    @Log(title = "用户消息收件箱", businessType = BusinessType.UPDATE)
    @PutMapping("/user/read")
    public AjaxResult markAsRead(Long id) {
        int rows = messageUserService.markAsRead(id);
        return toAjax(rows);
    }

    /** 查询当前用户未读消息数量 */
    @Log(title = "用户消息收件箱", businessType = BusinessType.OTHER)
    @GetMapping("/unread/count")
    public AjaxResult unreadCount(@RequestParam(value = "projectId", required = false) Long projectId) {
        int count = messageUserService.countMyUnread(projectId);
        return AjaxResult.success(count);
    }
}