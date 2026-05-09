package com.ruoyi.dev.service;

import java.util.List;
import com.ruoyi.dev.domain.FeedbackInfo;

/**
 * 意见反馈 服务层
 * 
 * @author ruoyi
 */
public interface IFeedbackInfoService
{
    /**
     * 查询意见反馈列表
     * 
     * @param feedbackInfo 意见反馈信息
     * @return 意见反馈集合
     */
    public List<FeedbackInfo> selectFeedbackInfoList(FeedbackInfo feedbackInfo);

    /**
     * 查询意见反馈详情
     * 
     * @param id 意见反馈ID
     * @return 意见反馈信息
     */
    public FeedbackInfo selectFeedbackInfoById(Long id);

    /**
     * 新增意见反馈
     * 
     * @param feedbackInfo 意见反馈信息
     * @return 结果
     */
    public int insertFeedbackInfo(FeedbackInfo feedbackInfo);

    /**
     * 修改意见反馈
     * 
     * @param feedbackInfo 意见反馈信息
     * @return 结果
     */
    public int updateFeedbackInfo(FeedbackInfo feedbackInfo);

    /**
     * 删除意见反馈
     * 
     * @param id 意见反馈ID
     * @return 结果
     */
    public int deleteFeedbackInfoById(Long id);

    /**
     * 批量删除意见反馈
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteFeedbackInfoByIds(Long[] ids);
}