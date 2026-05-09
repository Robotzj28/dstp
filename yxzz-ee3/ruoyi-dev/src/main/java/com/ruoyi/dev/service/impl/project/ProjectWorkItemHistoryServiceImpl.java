package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.ProjectWorkItemHistory;
import com.ruoyi.dev.mapper.ProjectWorkItemHistoryMapper;
import com.ruoyi.dev.service.project.IProjectWorkItemHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 项目工作项历史Service实现
 *
 * @author yxzz
 */
@Service
public class ProjectWorkItemHistoryServiceImpl implements IProjectWorkItemHistoryService {

    @Autowired
    private ProjectWorkItemHistoryMapper projectWorkItemHistoryMapper;

    /**
     * 查询项目工作项历史列表
     *
     * @param projectWorkItemHistory 项目工作项历史
     * @return 项目工作项历史
     */
    @Override
    public List<ProjectWorkItemHistory> selectHistoryList(ProjectWorkItemHistory projectWorkItemHistory) {
        return projectWorkItemHistoryMapper.selectProjectWorkItemHistoryList(projectWorkItemHistory);
    }

    /**
     * 查询项目工作项历史详情
     *
     * @param id 项目工作项历史ID
     * @return 项目工作项历史
     */
    @Override
    public ProjectWorkItemHistory selectHistoryById(Long id) {
        return projectWorkItemHistoryMapper.selectProjectWorkItemHistoryById(id);
    }

    /**
     * 查询立项申请关联的工作项历史记录
     *
     * @param applicationId 立项申请ID
     * @return 项目工作项历史集合
     */
    @Override
    public List<ProjectWorkItemHistory> selectHistoryByApplicationId(Long applicationId) {
        return projectWorkItemHistoryMapper.selectWorkItemHistoriesByApplicationId(applicationId);
    }

    /**
     * 查询评估批次关联的工作项历史记录
     *
     * @param assessmentBatchNo 评估批次号
     * @return 项目工作项历史集合
     */
    @Override
    public List<ProjectWorkItemHistory> selectHistoryByBatchNo(String assessmentBatchNo) {
        return projectWorkItemHistoryMapper.selectWorkItemHistoriesByBatchNo(assessmentBatchNo);
    }

    /**
     * 新增项目工作项历史
     *
     * @param projectWorkItemHistory 项目工作项历史
     * @return 结果
     */
    @Override
    public boolean insertHistory(ProjectWorkItemHistory projectWorkItemHistory) {
        // 设置创建者信息（如果未设置）
        if (projectWorkItemHistory.getCreateBy() == null) {
            projectWorkItemHistory.setCreateBy(SecurityUtils.getUsername());
        }
        if (projectWorkItemHistory.getCreateUserId() == null) {
            projectWorkItemHistory.setCreateUserId(SecurityUtils.getUserId().toString());
        }
        if (projectWorkItemHistory.getCreateTime() == null) {
            projectWorkItemHistory.setCreateTime(DateUtils.getNowDate());
        }

        return projectWorkItemHistoryMapper.insertProjectWorkItemHistory(projectWorkItemHistory) > 0;
    }

    /**
     * 批量新增项目工作项历史
     *
     * @param histories 项目工作项历史集合
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchInsertHistory(List<ProjectWorkItemHistory> histories) {
        // 设置默认创建信息
        histories.forEach(history -> {
            if (history.getCreateBy() == null) {
                history.setCreateBy(SecurityUtils.getUsername());
            }
            if (history.getCreateUserId() == null) {
                history.setCreateUserId(SecurityUtils.getUserId().toString());
            }
            if (history.getCreateTime() == null) {
                history.setCreateTime(DateUtils.getNowDate());
            }
            
            projectWorkItemHistoryMapper.insertProjectWorkItemHistory(history);
        });
        
        return true;
    }

    /**
     * 修改项目工作项历史
     *
     * @param projectWorkItemHistory 项目工作项历史
     * @return 结果
     */
    @Override
    public boolean updateById(ProjectWorkItemHistory projectWorkItemHistory) {
        return projectWorkItemHistoryMapper.updateById(projectWorkItemHistory) > 0;
    }

    /**
     * 删除项目工作项历史信息
     *
     * @param id 项目工作项历史ID
     * @return 结果
     */
    @Override
    public boolean deleteHistoryById(Long id) {
        return projectWorkItemHistoryMapper.deleteById(id) > 0;
    }

    /**
     * 批量删除项目工作项历史信息
     *
     * @param ids 需要删除的项目工作项历史ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteHistoryByIds(Long[] ids) {
        for (Long id : ids) {
            if (projectWorkItemHistoryMapper.deleteById(id) <= 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * 删除评估批次关联的工作项历史
     *
     * @param assessmentBatchNo 评估批次号
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteHistoryByBatchNo(String assessmentBatchNo) {
        List<ProjectWorkItemHistory> histories = projectWorkItemHistoryMapper.selectWorkItemHistoriesByBatchNo(assessmentBatchNo);
        for (ProjectWorkItemHistory history : histories) {
            if (projectWorkItemHistoryMapper.deleteById(history.getId()) <= 0) {
                return false;
            }
        }
        return true;
    }
}