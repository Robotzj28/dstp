package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.UserApiKey;
import com.ruoyi.system.service.IUserApiKeyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户 API Key 管理
 */
@RestController
@RequestMapping("/system/api-keys")
public class UserApiKeyController extends BaseController {

    @Autowired
    private IUserApiKeyService userApiKeyService;

    /**
     * 获取当前用户的唯一API Key详情（一个用户只有一个key）
     */
    @GetMapping("/detail")
    public AjaxResult detail() {
        Long userId = getUserId();
        UserApiKey key = userApiKeyService.getByUserId(userId);
        if (key == null) {
            return AjaxResult.success("尚未创建API Key", null);
        }
        return AjaxResult.success(key);
    }

    /**
     * 创建API Key，返回一次性明文 id.secret
     */
    @Log(title = "API Key", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult create(@RequestBody UserApiKey body) {
        Long userId = getUserId();
        String name = body.getName();
        String remark = body.getRemark();
        String plaintext = userApiKeyService.createApiKey(userId, name, remark);
        return AjaxResult.success().put("secret", plaintext);
    }

    /**
     * 我的API Key列表（分页）
     */
    @GetMapping("/list")
    public TableDataInfo list() {
        Long userId = getUserId();
        startPage();
        List<UserApiKey> list = userApiKeyService.listMyApiKeys(userId);
        return getDataTable(list);
    }

    /**
     * 更新API Key的元数据（名称、状态、过期时间、IP白名单、scope、备注）
     */
    @Log(title = "API Key", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult update(@RequestBody UserApiKey body) {
        Long userId = getUserId();
        // 所有权校验：只能操作自己的密钥
        boolean owns = userApiKeyService.listMyApiKeys(userId).stream().anyMatch(k -> k.getId().equals(body.getId()));
        if (!owns) {
            return AjaxResult.error("无权操作该密钥");
        }
        body.setUpdateBy(getUsername());
        return toAjax(userApiKeyService.updateApiKey(body));
    }

    /**
     * 禁用API Key
     */
    @Log(title = "API Key", businessType = BusinessType.UPDATE)
    @PutMapping("/{id}/disable")
    public AjaxResult disable(@PathVariable Long id) {
        Long userId = getUserId();
        boolean owns = userApiKeyService.listMyApiKeys(userId).stream().anyMatch(k -> k.getId().equals(id));
        if (!owns) {
            return AjaxResult.error("无权操作该密钥");
        }
        return toAjax(userApiKeyService.disableApiKey(id));
    }

    /**
     * 删除API Key
     */
    @Log(title = "API Key", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public AjaxResult delete(@PathVariable Long id) {
        Long userId = getUserId();
        boolean owns = userApiKeyService.listMyApiKeys(userId).stream().anyMatch(k -> k.getId().equals(id));
        if (!owns) {
            return AjaxResult.error("无权删除该密钥");
        }
        return toAjax(userApiKeyService.deleteApiKey(id));
    }

    /**
     * 轮换API Key，返回新的明文 id.secret
     */
    @Log(title = "API Key", businessType = BusinessType.UPDATE)
    @PostMapping("/{id}/rotate")
    public AjaxResult rotate(@PathVariable Long id) {
        Long userId = getUserId();
        boolean owns = userApiKeyService.listMyApiKeys(userId).stream().anyMatch(k -> k.getId().equals(id));
        if (!owns) {
            return AjaxResult.error("无权操作该密钥");
        }
        String plaintext = userApiKeyService.rotateApiKey(id);
        return AjaxResult.success().put("secret", plaintext);
    }
}