package com.ruoyi.web.controller.community;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.service.ICommunityStatsService;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/community/stats")
public class CommunityStatsController extends BaseController {

    @Autowired
    private ICommunityStatsService communityStatsService;

    @Anonymous
    @GetMapping("/overview")
    public AjaxResult getStatsOverview() {
        Long userId = null;
        try {
            userId = SecurityUtils.getUserId();
        } catch (Exception ignored) {}
        return AjaxResult.success(communityStatsService.getStatsOverview(userId));
    }

    @Anonymous
    @GetMapping("/content-performance")
    public AjaxResult getContentPerformance(@RequestParam(defaultValue = "views") String sortBy,
                                            @RequestParam(defaultValue = "5") int pageSize) {
        return AjaxResult.success(communityStatsService.getContentPerformance(sortBy, pageSize));
    }

    @Anonymous
    @GetMapping("/chart")
    public AjaxResult getChartData(@RequestParam(defaultValue = "last30") String range) {
        return AjaxResult.success(communityStatsService.getChartData(range));
    }

    @Anonymous
    @GetMapping("/distribution")
    public AjaxResult getDistribution() {
        return AjaxResult.success(communityStatsService.getUserDistribution());
    }
}
