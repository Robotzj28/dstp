package com.ruoyi.dev.mapper;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.FileOperationLog;

/**
 * 文件操作日志Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public interface FileOperationLogMapper 
{
    /**
     * 查询文件操作日志
     * 
     * @param id 文件操作日志主键
     * @return 文件操作日志
     */
    public FileOperationLog selectFileOperationLogById(Long id);

    /**
     * 查询文件操作日志列表
     * 
     * @param fileOperationLog 文件操作日志
     * @return 文件操作日志集合
     */
    public List<FileOperationLog> selectFileOperationLogList(FileOperationLog fileOperationLog);

    /**
     * 分页查询文件操作日志列表
     * 
     * @param query 查询条件
     * @return 文件操作日志集合
     */
    public List<FileOperationLog> page(Map<String, Object> query);

    /**
     * 根据记录ID查询操作日志
     * 
     * @param recordId 调研记录ID
     * @return 文件操作日志集合
     */
    public List<FileOperationLog> selectFileOperationLogByRecordId(String recordId);

    /**
     * 根据操作人查询操作日志
     * 
     * @param operatorId 操作人ID
     * @return 文件操作日志集合
     */
    public List<FileOperationLog> selectFileOperationLogByOperatorId(String operatorId);

    /**
     * 新增文件操作日志
     * 
     * @param fileOperationLog 文件操作日志
     * @return 结果
     */
    public int insertFileOperationLog(FileOperationLog fileOperationLog);

    /**
     * 修改文件操作日志
     * 
     * @param fileOperationLog 文件操作日志
     * @return 结果
     */
    public int updateFileOperationLog(FileOperationLog fileOperationLog);

    /**
     * 删除文件操作日志
     * 
     * @param id 文件操作日志主键
     * @return 结果
     */
    public int deleteFileOperationLogById(Long id);

    /**
     * 批量删除文件操作日志
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFileOperationLogByIds(Long[] ids);

    /**
     * 统计操作类型分布
     * 
     * @param query 查询条件
     * @return 统计结果
     */
    public List<Map<String, Object>> countByOperationType(Map<String, Object> query);

    /**
     * 统计操作人活跃度
     * 
     * @param query 查询条件
     * @return 统计结果
     */
    public List<Map<String, Object>> countByOperator(Map<String, Object> query);

    /**
     * 统计每日操作量
     * 
     * @param query 查询条件
     * @return 统计结果
     */
    public List<Map<String, Object>> countByDate(Map<String, Object> query);
}
