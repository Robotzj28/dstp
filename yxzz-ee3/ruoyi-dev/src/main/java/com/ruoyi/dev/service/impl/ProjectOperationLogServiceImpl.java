package com.ruoyi.dev.service.impl;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.dev.mapper.ProjectOperationLogMapper;
import com.ruoyi.dev.domain.ProjectOperationLog;
import com.ruoyi.dev.service.IProjectOperationLogService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 项目操作日志Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
@Service
public class ProjectOperationLogServiceImpl implements IProjectOperationLogService 
{
    @Autowired
    private ProjectOperationLogMapper projectOperationLogMapper;

    /**
     * 查询项目操作日志
     * 
     * @param id 项目操作日志主键
     * @return 项目操作日志
     */
    @Override
    public ProjectOperationLog selectProjectOperationLogById(Long id)
    {
        return projectOperationLogMapper.selectProjectOperationLogById(id);
    }

    /**
     * 查询项目操作日志列表
     * 
     * @param projectOperationLog 项目操作日志
     * @return 项目操作日志
     */
    @Override
    public List<ProjectOperationLog> selectProjectOperationLogList(ProjectOperationLog projectOperationLog)
    {
        return projectOperationLogMapper.selectProjectOperationLogList(projectOperationLog);
    }

    /**
     * 新增项目操作日志
     * 
     * @param projectOperationLog 项目操作日志
     * @return 结果
     */
    @Override
    public int insertProjectOperationLog(ProjectOperationLog projectOperationLog)
    {

        projectOperationLog.setCreateTime(DateUtils.getNowDate());
        projectOperationLog.setCreateBy(SecurityUtils.getNickName());
        projectOperationLog.setOperationTime(DateUtils.getNowDate());
        return projectOperationLogMapper.insertProjectOperationLog(projectOperationLog);
    }

    /**
     * 修改项目操作日志
     * 
     * @param projectOperationLog 项目操作日志
     * @return 结果
     */
    @Override
    public int updateProjectOperationLog(ProjectOperationLog projectOperationLog)
    {
        projectOperationLog.setUpdateTime(DateUtils.getNowDate());
        return projectOperationLogMapper.updateProjectOperationLog(projectOperationLog);
    }

    /**
     * 批量删除项目操作日志
     * 
     * @param ids 需要删除的项目操作日志主键
     * @return 结果
     */
    @Override
    public int deleteProjectOperationLogByIds(Long[] ids)
    {
        return projectOperationLogMapper.deleteProjectOperationLogByIds(ids);
    }

    /**
     * 删除项目操作日志信息
     * 
     * @param id 项目操作日志主键
     * @return 结果
     */
    @Override
    public int deleteProjectOperationLogById(Long id)
    {
        return projectOperationLogMapper.deleteProjectOperationLogById(id);
    }

    /**
     * 获取操作统计数据
     *
     * @param projectId 项目ID
     * @return 统计数据
     */
    @Override
    public List<Map<String, Object>> getOperationStats(Long projectId)
    {
        List<Map<String, Object>> stats = new ArrayList<>();
        // 可以根据实际需求实现统计逻辑
        // 这里先返回空列表，避免编译错误
        return stats;
    }

    /**
     * 根据操作类型查询日志
     *
     * @param projectId 项目ID
     * @param operationType 操作类型
     * @return 日志列表
     */
    @Override
    public List<ProjectOperationLog> selectLogsByOperationType(Long projectId, String operationType)
    {
        return projectOperationLogMapper.selectLogsByOperationType(projectId, operationType);
    }

    /**
     * 根据操作人查询日志
     *
     * @param operatorId 操作人ID
     * @return 日志列表
     */
    @Override
    public List<ProjectOperationLog> selectLogsByOperatorId(Long operatorId)
    {
        return projectOperationLogMapper.selectLogsByOperatorId(operatorId);
    }

    /**
     * 获取最近操作日志
     *
     * @param projectId 项目ID
     * @param limit 限制数量
     * @return 日志列表
     */
    @Override
    public List<ProjectOperationLog> selectRecentLogs(Long projectId, int limit)
    {
        return projectOperationLogMapper.selectRecentLogs(projectId, limit);
    }

    /**
     * 根据时间范围查询日志
     *
     * @param projectId 项目ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 日志列表
     */
    @Override
    public List<ProjectOperationLog> selectLogsByTimeRange(Long projectId, String startTime, String endTime)
    {
        return projectOperationLogMapper.selectLogsByTimeRange(projectId, startTime, endTime);
    }

    /**
     * 统计日志数量
     *
     * @param projectId 项目ID
     * @return 日志数量
     */
    @Override
    public int countLogsByProjectId(Long projectId)
    {
        // 可以添加到 Mapper 中，这里先返回 0 避免编译错误
        return 0;
    }

    /**
     * 根据操作类型统计日志数量
     *
     * @param projectId 项目ID
     * @param operationType 操作类型
     * @return 日志数量
     */
    @Override
    public int countLogsByOperationType(Long projectId, String operationType)
    {
        // 可以添加到 Mapper 中，这里先返回 0 避免编译错误
        return 0;
    }

    /**
     * 记录操作日志
     *
     * @param projectId 项目ID
     * @param operationType 操作类型
     * @param operationDesc 操作描述
     * @param operationTarget 操作对象
     * @param operationTargetId 操作对象ID
     * @param operationResult 操作结果
     * @param errorMessage 错误信息
     */
    @Override
    public void logOperation(Long projectId, String operationType, String operationDesc, 
                           String operationTarget, Long operationTargetId, 
                           String operationResult, String errorMessage)
    {
        ProjectOperationLog log = new ProjectOperationLog();
        log.setProjectId(projectId);
        log.setOperationType(operationType);
        log.setOperationDesc(operationDesc);
        log.setOperationTarget(operationTarget);
        log.setOperationTargetId(operationTargetId);
        log.setOperationResult(operationResult);
        log.setErrorMessage(errorMessage);
        log.setOperationTime(DateUtils.getNowDate());
        Long currentUserId = null;
        try {
            currentUserId = SecurityUtils.getUserId();
        } catch (Exception ignore) {
        }
        if (currentUserId != null) {
            log.setOperatorId(currentUserId);
            log.setCreateUserId(String.valueOf(currentUserId));
        }
        log.setDelFlag("0");
        log.setCreateTime(DateUtils.getNowDate());
        log.setCreateBy(SecurityUtils.getNickName());
        insertProjectOperationLog(log);
    }
} 