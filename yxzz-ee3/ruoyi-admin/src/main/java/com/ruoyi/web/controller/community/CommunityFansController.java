package com.ruoyi.web.controller.community;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.dev.service.ICommunityFansService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/community/fans")
public class CommunityFansController extends BaseController {

    @Autowired
    private ICommunityFansService fansService;

    @GetMapping("/stats")
    public AjaxResult stats() {
        Map<String, Object> s = fansService.getStats();
        return AjaxResult.success(s);
    }

    @GetMapping
    public com.ruoyi.common.core.page.TableDataInfo listFans(@RequestParam Map<String, Object> query) {
        startPage();
        List<Map<String, Object>> rows = fansService.listFans(query);
        return getDataTable(rows);
    }

    @GetMapping("/following")
    public com.ruoyi.common.core.page.TableDataInfo listFollowing(@RequestParam Map<String, Object> query) {
        startPage();
        List<Map<String, Object>> rows = fansService.listFollowing(query);
        return getDataTable(rows);
    }

    @PostMapping("/follow/{userId}")
    public AjaxResult follow(@PathVariable("userId") Long userId) {
        fansService.followUser(userId);
        return AjaxResult.success();
    }

    @DeleteMapping("/follow/{userId}")
    public AjaxResult unfollow(@PathVariable("userId") Long userId) {
        fansService.unfollowUser(userId);
        return AjaxResult.success();
    }
}
