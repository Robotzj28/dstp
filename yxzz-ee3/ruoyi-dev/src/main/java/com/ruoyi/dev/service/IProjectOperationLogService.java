package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.ProjectOperationLog;

/**
 * 项目操作日志Service接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface IProjectOperationLogService 
{
    /**
     * 查询项目操作日志
     *
     * @param id 项目操作日志主键
     * @return 项目操作日志
     */
    public ProjectOperationLog selectProjectOperationLogById(Long id);

    /**
     * 查询项目操作日志列表
     *
     * @param projectOperationLog 项目操作日志
     * @return 项目操作日志集合
     */
    public List<ProjectOperationLog> selectProjectOperationLogList(ProjectOperationLog projectOperationLog);

    /**
     * 新增项目操作日志
     *
     * @param projectOperationLog 项目操作日志
     * @return 结果
     */
    public int insertProjectOperationLog(ProjectOperationLog projectOperationLog);

    /**
     * 修改项目操作日志
     *
     * @param projectOperationLog 项目操作日志
     * @return 结果
     */
    public int updateProjectOperationLog(ProjectOperationLog projectOperationLog);

    /**
     * 批量删除项目操作日志
     *
     * @param ids 需要删除的项目操作日志主键集合
     * @return 结果
     */
    public int deleteProjectOperationLogByIds(Long[] ids);

    /**
     * 删除项目操作日志信息
     *
     * @param id 项目操作日志主键
     * @return 结果
     */
    public int deleteProjectOperationLogById(Long id);

    /**
     * 获取操作统计数据
     *
     * @param projectId 项目ID
     * @return 统计数据
     */
    public List<Map<String, Object>> getOperationStats(Long projectId);

    /**
     * 根据操作类型查询日志
     *
     * @param projectId 项目ID
     * @param operationType 操作类型
     * @return 日志列表
     */
    public List<ProjectOperationLog> selectLogsByOperationType(Long projectId, String operationType);

    /**
     * 根据操作人查询日志
     *
     * @param operatorId 操作人ID
     * @return 日志列表
     */
    public List<ProjectOperationLog> selectLogsByOperatorId(Long operatorId);

    /**
     * 获取最近操作日志
     *
     * @param projectId 项目ID
     * @param limit 限制数量
     * @return 日志列表
     */
    public List<ProjectOperationLog> selectRecentLogs(Long projectId, int limit);

    /**
     * 根据时间范围查询日志
     *
     * @param projectId 项目ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 日志列表
     */
    public List<ProjectOperationLog> selectLogsByTimeRange(Long projectId, String startTime, String endTime);

    /**
     * 统计日志数量
     *
     * @param projectId 项目ID
     * @return 日志数量
     */
    public int countLogsByProjectId(Long projectId);

    /**
     * 根据操作类型统计日志数量
     *
     * @param projectId 项目ID
     * @param operationType 操作类型
     * @return 日志数量
     */
    public int countLogsByOperationType(Long projectId, String operationType);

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
    public void logOperation(Long projectId, String operationType, String operationDesc, 
                           String operationTarget, Long operationTargetId, 
                           String operationResult, String errorMessage);
} 