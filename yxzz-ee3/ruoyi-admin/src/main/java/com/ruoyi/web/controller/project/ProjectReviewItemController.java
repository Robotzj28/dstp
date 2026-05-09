package com.ruoyi.web.controller.project;


import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RequiresPermissions;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectReviewItem;
import com.ruoyi.dev.domain.ProjectReviewItemHistory;
import com.ruoyi.dev.domain.dto.ReviewItemDTO;
import com.ruoyi.dev.domain.vo.ProjectReviewItemHistoryVO;
import com.ruoyi.dev.domain.vo.ProjectReviewItemVO;
import com.ruoyi.dev.enums.ReviewType;
import com.ruoyi.dev.service.project.IProjectReviewItemService;
import com.ruoyi.dev.service.adapter.ProjectReviewAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 项目评审项管理Controller
 *
 * @author yxzz
 */
@RestController
@RequestMapping("/project/application/review/item")
public class ProjectReviewItemController extends BaseController {
    
    @Autowired
    private IProjectReviewItemService projectReviewItemService;

    /**
     * 获取项目所有评审项
     */
    @RequiresPermissions("project:review:query")
    @GetMapping("/list/{applicationId}")
    public AjaxResult getReviewItems(@PathVariable("applicationId") Long applicationId) {
        List<ProjectReviewItem> items = projectReviewItemService.getReviewItemsByApplicationId(applicationId);
        List<ProjectReviewItemVO> itemVOs = items.stream()
            .map(ProjectReviewAdapter::toReviewItemVO)
            .collect(Collectors.toList());
        return success(itemVOs);
    }
    
    /**
     * 获取项目指定类型的评审项
     */
    @RequiresPermissions("project:review:query")
    @GetMapping("/{applicationId}/{reviewTypeId}")
    public AjaxResult getReviewItemByType(
            @PathVariable("applicationId") Long applicationId,
            @PathVariable("reviewTypeId") Long reviewTypeId)
    {
        ProjectReviewItem item = projectReviewItemService.getReviewItemByTypeAndApp(applicationId, reviewTypeId);
//        if (item == null) {
//            return error("评审项不存在");
//        }
        ProjectReviewItemVO itemVO = ProjectReviewAdapter.toReviewItemVO(item);
        return success(itemVO);
    }
    
    /**
     * 获取评审项历史记录列表（根据评审项ID）
     */
    @RequiresPermissions("project:review:history")
    @GetMapping("/history/{reviewItemId}")
    public AjaxResult getHistoryByReviewItemId(@PathVariable("reviewItemId") Long reviewItemId) {
        List<ProjectReviewItemHistory> historyList = projectReviewItemService.getHistoryByReviewItemId(reviewItemId);
        List<ProjectReviewItemHistoryVO> historyVOList = ProjectReviewAdapter.toReviewItemHistoryVOList(historyList);
        return success(historyVOList);
    }
    
    /**
     * 获取评审项历史记录列表（根据申请ID和评审类型ID）
     */
    @RequiresPermissions("project:review:history")
    @GetMapping("/history/{applicationId}/{reviewTypeId}")
    public AjaxResult getHistoryByTypeAndApp(
            @PathVariable("applicationId") Long applicationId,
            @PathVariable("reviewTypeId") Long reviewTypeId) {
        List<ProjectReviewItemHistory> historyList = projectReviewItemService.getHistoryByTypeAndApp(applicationId, reviewTypeId);
        List<ProjectReviewItemHistoryVO> historyVOList = ProjectReviewAdapter.toReviewItemHistoryVOList(historyList);
        return success(historyVOList);
    }
    
    /**
     * 新增评审项
     */
    @RequiresPermissions("project:review:add")
    @Log(title = "项目评审", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    public AjaxResult addReviewItem(@RequestBody ReviewItemDTO reviewItemDTO) {
        return success(projectReviewItemService.saveOrUpdateReviewItem(reviewItemDTO));
    }
    
    /**
     * 评审项提交（创建或更新）
     */
    @RequiresPermissions("project:review:update")
    @Log(title = "项目评审", businessType = BusinessType.UPDATE)
    @PostMapping("/update")
    public AjaxResult updateReviewItem(@RequestBody ReviewItemDTO reviewItemDTO) {
        return success(projectReviewItemService.saveOrUpdateReviewItem(reviewItemDTO));
    }
    
    /**
     * 获取评审类型列表
     */
    @RequiresPermissions("project:review:query")
    @GetMapping("/types")
    public AjaxResult getReviewTypes() {
        return success(
            ReviewType.values()
        );
    }
}