package com.ruoyi.dev.mapper;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.ProjectOperationLog;
import org.apache.ibatis.annotations.Param;

/**
 * 项目操作日志Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public interface ProjectOperationLogMapper 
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
     * 删除项目操作日志
     * 
     * @param id 项目操作日志主键
     * @return 结果
     */
    public int deleteProjectOperationLogById(Long id);

    /**
     * 批量删除项目操作日志
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProjectOperationLogByIds(Long[] ids);

    /**
     * 根据项目ID查询操作日志列表
     * 
     * @param projectId 项目ID
     * @return 操作日志集合
     */
    public List<ProjectOperationLog> selectLogsByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据操作人ID查询操作日志列表
     * 
     * @param operatorId 操作人ID
     * @return 操作日志集合
     */
    public List<ProjectOperationLog> selectLogsByOperatorId(@Param("operatorId") Long operatorId);

    /**
     * 根据操作类型查询操作日志列表
     * 
     * @param projectId 项目ID
     * @param operationType 操作类型
     * @return 操作日志集合
     */
    public List<ProjectOperationLog> selectLogsByOperationType(@Param("projectId") Long projectId, @Param("operationType") String operationType);

    /**
     * 根据项目ID删除操作日志
     * 
     * @param projectId 项目ID
     * @return 结果
     */
    public int deleteByProjectId(@Param("projectId") Long projectId);

    /**
     * 统计操作日志数量
     * 
     * @param projectId 项目ID
     * @return 日志数量
     */
    public int countLogsByProjectId(@Param("projectId") Long projectId);

    /**
     * 根据操作类型统计日志数量
     * 
     * @param projectId 项目ID
     * @param operationType 操作类型
     * @return 日志数量
     */
    public int countLogsByOperationType(@Param("projectId") Long projectId, @Param("operationType") String operationType);

    /**
     * 查询项目操作统计数据
     * 
     * @param projectId 项目ID
     * @return 统计数据
     */
    public List<Map<String, Object>> selectOperationStats(@Param("projectId") Long projectId);

    /**
     * 查询最近的操作日志
     * 
     * @param projectId 项目ID
     * @param limit 限制数量
     * @return 操作日志集合
     */
    public List<ProjectOperationLog> selectRecentLogs(@Param("projectId") Long projectId, @Param("limit") int limit);

    /**
     * 根据时间范围查询操作日志
     * 
     * @param projectId 项目ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 操作日志集合
     */
    public List<ProjectOperationLog> selectLogsByTimeRange(@Param("projectId") Long projectId, 
                                                           @Param("startTime") String startTime, 
                                                           @Param("endTime") String endTime);

    /**
     * 批量插入操作日志
     * 
     * @param logs 操作日志集合
     * @return 结果
     */
    public int batchInsertProjectOperationLog(List<ProjectOperationLog> logs);

    /**
     * 清理过期的操作日志
     * 
     * @param days 保留天数
     * @return 结果
     */
    public int cleanExpiredLogs(@Param("days") int days);
} 