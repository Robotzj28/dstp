package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.ResearchRecord;

/**
 * 调研记录Service接口
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public interface IResearchRecordService 
{
    /**
     * 查询调研记录
     * 
     * @param id 调研记录主键
     * @return 调研记录
     */
    public ResearchRecord selectResearchRecordById(String id);

    /**
     * 查询调研记录详情（包含场景信息）
     * 
     * @param id 调研记录主键
     * @return 调研记录详情
     */
    public ResearchRecord selectResearchRecordDetailById(String id);

    /**
     * 查询调研记录列表
     * 
     * @param researchRecord 调研记录
     * @return 调研记录集合
     */
    public List<ResearchRecord> selectResearchRecordList(ResearchRecord researchRecord);

    /**
     * 分页查询调研记录列表
     * 
     * @param query 查询条件
     * @return 调研记录集合
     */
    public List<ResearchRecord> page(Map<String, Object> query);

    /**
     * 根据场景ID查询调研记录列表
     * 
     * @param scenarioId 场景ID
     * @return 调研记录集合
     */
    public List<ResearchRecord> selectResearchRecordListByScenarioId(Long scenarioId);

    /**
     * 新增调研记录
     * 
     * @param researchRecord 调研记录
     * @return 结果
     */
    public int insertResearchRecord(ResearchRecord researchRecord);

    /**
     * 修改调研记录
     * 
     * @param researchRecord 调研记录
     * @return 结果
     */
    public int updateResearchRecord(ResearchRecord researchRecord);

    /**
     * 批量删除调研记录
     * 
     * @param ids 需要删除的调研记录主键集合
     * @return 结果
     */
    public int deleteResearchRecordByIds(String[] ids);

    /**
     * 删除调研记录信息
     * 
     * @param id 调研记录主键
     * @return 结果
     */
    public int deleteResearchRecordById(String id);

    /**
     * 记录查看操作
     * 
     * @param id 调研记录主键
     * @return 结果
     */
    public int recordView(String id);

    /**
     * 记录下载操作
     * 
     * @param id 调研记录主键
     * @return 结果
     */
    public int recordDownload(String id);

    /**
     * 统计场景下的调研记录数量
     * 
     * @param scenarioId 场景ID
     * @return 数量
     */
    public int countByScenarioId(Long scenarioId);

    /**
     * 统计项目下的调研记录数量
     * 
     * @param projectId 项目ID
     * @return 数量
     */
    public int countByProjectId(String projectId);

    /**
     * 格式化文件大小显示
     * 
     * @param sizeInBytes 文件大小（字节）
     * @return 格式化后的大小字符串
     */
    public String formatFileSize(Long sizeInBytes);

    /**
     * 验证文件URL的有效性
     * 
     * @param fileUrl 文件URL
     * @return 是否有效
     */
    public boolean validateFileUrl(String fileUrl);

    /**
     * 获取文件扩展名
     * 
     * @param fileName 文件名
     * @return 文件扩展名
     */
    public String getFileExtension(String fileName);

    /**
     * 检查用户是否有权限操作调研记录
     * 
     * @param recordId 调研记录ID
     * @param operation 操作类型（view/edit/delete）
     * @return 是否有权限
     */
    public boolean checkPermission(String recordId, String operation);
}
