package com.ruoyi.dev.mapper;

import java.util.List;
import java.util.Map;
import com.ruoyi.dev.domain.ResearchRecord;

/**
 * 调研记录Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
public interface ResearchRecordMapper 
{
    /**
     * 查询调研记录
     * 
     * @param id 调研记录主键
     * @return 调研记录
     */
    public ResearchRecord selectResearchRecordById(String id);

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
     * 根据项目ID查询调研记录列表
     * 
     * @param projectId 项目ID
     * @return 调研记录集合
     */
    public List<ResearchRecord> selectResearchRecordListByProjectId(String projectId);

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
     * 删除调研记录
     * 
     * @param id 调研记录主键
     * @return 结果
     */
    public int deleteResearchRecordById(String id);

    /**
     * 批量删除调研记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteResearchRecordByIds(String[] ids);

    /**
     * 增加查看次数
     * 
     * @param id 调研记录主键
     * @return 结果
     */
    public int increaseViewCount(String id);

    /**
     * 增加下载次数
     * 
     * @param id 调研记录主键
     * @return 结果
     */
    public int increaseDownloadCount(String id);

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
}
