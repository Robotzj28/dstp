package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.ProjectWorkItem;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * 项目工作项Mapper接口
 *
 * @author yxzz
 */
@Repository
public interface ProjectWorkItemMapper {

    /**
     * 根据立项申请ID查询工作项列表
     *
     * @param applicationId 立项申请ID
     * @return 工作项列表
     */
    List<ProjectWorkItem> selectWorkItemsByApplicationId(Long applicationId);

    /**
     * 批量新增工作项
     *
     * @param workItems 工作项列表
     * @return 结果
     */
    int batchInsertWorkItems(List<ProjectWorkItem> workItems);

    /**
     * 根据立项申请ID删除工作项
     *
     * @param applicationId 立项申请ID
     * @return 结果
     */
    int deleteWorkItemsByApplicationId(Long applicationId);
    
    /**
     * 根据立项申请ID获取项目信息
     *
     * @param applicationId 立项申请ID
     * @return 项目信息
     */
    Map<String, Object> selectProjectInfoByApplicationId(Long applicationId);

    /**
     * 根据ID查询项目工作项
     * 
     * @param id 项目工作项ID
     * @return 项目工作项
     */
    public ProjectWorkItem selectProjectWorkItemById(Long id);

    /**
     * 新增项目工作项
     * 
     * @param workItem 项目工作项
     * @return 结果
     */
    public int insertProjectWorkItem(ProjectWorkItem workItem);

    /**
     * 修改项目工作项
     * 
     * @param workItem 项目工作项
     * @return 结果
     */
    public int updateProjectWorkItem(ProjectWorkItem workItem);

    /**
     * 删除项目工作项
     * 
     * @param id 项目工作项ID
     * @return 结果
     */
    public int deleteProjectWorkItemById(Long id);
}