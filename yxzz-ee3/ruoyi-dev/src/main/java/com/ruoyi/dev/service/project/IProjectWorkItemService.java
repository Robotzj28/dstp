package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.ProjectWorkItem;
import com.ruoyi.dev.domain.dto.ProjectWorkItemBatchDTO;

import java.util.List;
import java.util.Map;

/**
 * 项目工作项Service接口
 *
 * @author yxzz
 */
public interface IProjectWorkItemService {

    /**
     * 查询工作项列表
     *
     * @param applicationId 立项申请ID
     * @return 工作项集合
     */
    List<ProjectWorkItem> listWorkItemsByApplicationId(Long applicationId);

    /**
     * 批量新增工作项
     *
     * @param batchDTO 批量工作项信息
     * @return 结果
     */
    boolean batchInsertWorkItems(ProjectWorkItemBatchDTO batchDTO);
    
    /**
     * 导入工作项数据
     *
     * @param workItems 工作项数据列表
     * @param applicationId 立项申请ID
     * @return 结果
     */
    Map<String, Object> importWorkItems(List<ProjectWorkItem> workItems, Long applicationId);
    
    /**
     * 根据立项申请ID获取项目信息
     *
     * @param applicationId 立项申请ID
     * @return 项目信息
     */
    Map<String, Object> getProjectInfoByApplicationId(Long applicationId);
}