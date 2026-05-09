package com.ruoyi.dev.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.dev.mapper.FeedbackInfoMapper;
import com.ruoyi.dev.domain.FeedbackInfo;
import com.ruoyi.dev.service.IFeedbackInfoService;

/**
 * 意见反馈 服务层实现
 * 
 * @author ruoyi
 */
@Service
public class FeedbackInfoServiceImpl implements IFeedbackInfoService
{
    @Autowired
    private FeedbackInfoMapper feedbackInfoMapper;

    /**
     * 查询意见反馈列表
     * 
     * @param feedbackInfo 意见反馈信息
     * @return 意见反馈集合
     */
    @Override
    public List<FeedbackInfo> selectFeedbackInfoList(FeedbackInfo feedbackInfo)
    {
        return feedbackInfoMapper.selectFeedbackInfoList(feedbackInfo);
    }

    /**
     * 查询意见反馈详情
     * 
     * @param id 意见反馈ID
     * @return 意见反馈信息
     */
    @Override
    public FeedbackInfo selectFeedbackInfoById(Long id)
    {
        return feedbackInfoMapper.selectFeedbackInfoById(id);
    }

    /**
     * 新增意见反馈
     * 
     * @param feedbackInfo 意见反馈信息
     * @return 结果
     */
    @Override
    public int insertFeedbackInfo(FeedbackInfo feedbackInfo)
    {
        return feedbackInfoMapper.insertFeedbackInfo(feedbackInfo);
    }

    /**
     * 修改意见反馈
     * 
     * @param feedbackInfo 意见反馈信息
     * @return 结果
     */
    @Override
    public int updateFeedbackInfo(FeedbackInfo feedbackInfo)
    {
        return feedbackInfoMapper.updateFeedbackInfo(feedbackInfo);
    }

    /**
     * 删除意见反馈
     * 
     * @param id 意见反馈ID
     * @return 结果
     */
    @Override
    public int deleteFeedbackInfoById(Long id)
    {
        return feedbackInfoMapper.deleteFeedbackInfoById(id);
    }

    /**
     * 批量删除意见反馈
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteFeedbackInfoByIds(Long[] ids)
    {
        return feedbackInfoMapper.deleteFeedbackInfoByIds(ids);
    }
}