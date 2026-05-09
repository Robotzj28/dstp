package com.ruoyi.web.controller.dev;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.FeedbackInfo;
import com.ruoyi.dev.service.IFeedbackInfoService;

/**
 * 意见反馈 控制层
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/dev/feedback")
public class FeedbackInfoController extends BaseController
{
    @Autowired
    private IFeedbackInfoService feedbackInfoService;

    /**
     * 查询意见反馈列表
     */
    @GetMapping("/list")
    public TableDataInfo list(FeedbackInfo feedbackInfo)
    {
        startPage();
        List<FeedbackInfo> list = feedbackInfoService.selectFeedbackInfoList(feedbackInfo);
        return getDataTable(list);
    }
    
    /**
     * 查询当前用户的意见反馈列表
     */
    @GetMapping("/myList")
    public TableDataInfo myList(FeedbackInfo feedbackInfo)
    {
        // 设置当前登录用户ID作为查询条件
        feedbackInfo.setUserId(getUserId());
        startPage();
        List<FeedbackInfo> list = feedbackInfoService.selectFeedbackInfoList(feedbackInfo);
        return getDataTable(list);
    }

    /**
     * 获取意见反馈详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(feedbackInfoService.selectFeedbackInfoById(id));
    }

    /**
     * 新增意见反馈
     */
    @Log(title = "意见反馈", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FeedbackInfo feedbackInfo)
    {
        // 从token获取用户信息并设置到feedbackInfo中
        feedbackInfo.setUserId(getUserId());
        return toAjax(feedbackInfoService.insertFeedbackInfo(feedbackInfo));
    }

    /**
     * 修改意见反馈
     */
    @Log(title = "意见反馈", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FeedbackInfo feedbackInfo)
    {
        return toAjax(feedbackInfoService.updateFeedbackInfo(feedbackInfo));
    }

    /**
     * 删除意见反馈
     */
    @Log(title = "意见反馈", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(feedbackInfoService.deleteFeedbackInfoByIds(ids));
    }
}