package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.ProjectApplicationHistory;
import com.ruoyi.dev.mapper.ProjectApplicationHistoryMapper;
import com.ruoyi.dev.service.project.IProjectApplicationHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 立项申请历史Service实现
 *
 * @author yxzz
 */
@Service
public class ProjectApplicationHistoryServiceImpl implements IProjectApplicationHistoryService {

    @Autowired
    private ProjectApplicationHistoryMapper projectApplicationHistoryMapper;

    /**
     * 查询立项申请历史列表
     *
     * @param projectApplicationHistory 立项申请历史
     * @return 立项申请历史
     */
    @Override
    public List<ProjectApplicationHistory> selectHistoryList(ProjectApplicationHistory projectApplicationHistory) {
        return projectApplicationHistoryMapper.selectProjectApplicationHistoryList(projectApplicationHistory);
    }

    /**
     * 查询立项申请历史详情
     *
     * @param id 立项申请历史ID
     * @return 立项申请历史
     */
    @Override
    public ProjectApplicationHistory selectHistoryById(Long id) {
        return projectApplicationHistoryMapper.selectProjectApplicationHistoryById(id);
    }

    /**
     * 查询原立项申请最新的历史记录
     *
     * @param originalApplicationId 原立项申请ID
     * @return 立项申请历史
     */
    @Override
    public ProjectApplicationHistory selectLatestByOriginalId(Long originalApplicationId) {
        return projectApplicationHistoryMapper.selectLatestHistoryByOriginalId(originalApplicationId);
    }

    /**
     * 查询评估批次的历史记录
     *
     * @param assessmentBatchNo 评估批次号
     * @return 立项申请历史
     */
    @Override
    public ProjectApplicationHistory selectByBatchNo(String assessmentBatchNo) {
        return projectApplicationHistoryMapper.selectProjectApplicationHistoryByBatchNo(assessmentBatchNo);
    }

    /**
     * 新增立项申请历史
     *
     * @param projectApplicationHistory 立项申请历史
     * @return 结果
     */
    @Override
    public boolean insertHistory(ProjectApplicationHistory projectApplicationHistory) {
        // 设置创建者信息（如果未设置）
        if (projectApplicationHistory.getCreateBy() == null) {
            projectApplicationHistory.setCreateBy(SecurityUtils.getUsername());
        }
        if (projectApplicationHistory.getCreateUserId() == null) {
            projectApplicationHistory.setCreateUserId(SecurityUtils.getUserId().toString());
        }
        if (projectApplicationHistory.getCreateTime() == null) {
            projectApplicationHistory.setCreateTime(DateUtils.getNowDate());
        }
        
        return projectApplicationHistoryMapper.insertProjectApplicationHistory(projectApplicationHistory) > 0;
    }

    /**
     * 修改立项申请历史
     *
     * @param projectApplicationHistory 立项申请历史
     * @return 结果
     */
    @Override
    public boolean updateById(ProjectApplicationHistory projectApplicationHistory) {
        return projectApplicationHistoryMapper.updateById(projectApplicationHistory) > 0;
    }

    /**
     * 删除立项申请历史信息
     *
     * @param id 立项申请历史ID
     * @return 结果
     */
    @Override
    public boolean deleteHistoryById(Long id) {
        return projectApplicationHistoryMapper.deleteById(id) > 0;
    }

    /**
     * 批量删除立项申请历史信息
     *
     * @param ids 需要删除的立项申请历史ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteHistoryByIds(Long[] ids) {
        for (Long id : ids) {
            if (projectApplicationHistoryMapper.deleteById(id) <= 0) {
                return false;
            }
        }
        return true;
    }
}