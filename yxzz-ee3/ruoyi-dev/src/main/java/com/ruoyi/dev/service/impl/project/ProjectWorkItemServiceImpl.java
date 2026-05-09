package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.ProjectWorkItem;
import com.ruoyi.dev.domain.dto.ProjectWorkItemBatchDTO;
import com.ruoyi.dev.mapper.ProjectWorkItemMapper;
import com.ruoyi.dev.service.project.IProjectWorkItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 项目工作项Service业务层处理
 *
 * @author yxzz
 */
@Service
public class ProjectWorkItemServiceImpl implements IProjectWorkItemService {

    @Autowired
    private ProjectWorkItemMapper projectWorkItemMapper;

    /**
     * 查询工作项列表
     *
     * @param applicationId 立项申请ID
     * @return 工作项集合
     */
    @Override
    public List<ProjectWorkItem> listWorkItemsByApplicationId(Long applicationId) {
        return projectWorkItemMapper.selectWorkItemsByApplicationId(applicationId);
    }

    /**
     * 批量新增工作项
     *
     * @param batchDTO 批量工作项信息
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchInsertWorkItems(ProjectWorkItemBatchDTO batchDTO) {
        Long applicationId = batchDTO.getApplicationId();
        List<ProjectWorkItem> workItems = batchDTO.getWorkItems();
        
        if (workItems == null || workItems.isEmpty()) {
            return false;
        }
        
        // 先删除该申请ID下的所有工作项
        projectWorkItemMapper.deleteWorkItemsByApplicationId(applicationId);
        
        // 设置工作项的立项申请ID和创建者信息
        for (ProjectWorkItem workItem : workItems) {
            workItem.setApplicationId(applicationId);
            workItem.setCreateBy(SecurityUtils.getUsername());
            workItem.setCreateUserId(SecurityUtils.getUserId().toString());
            workItem.setCreateTime(DateUtils.getNowDate());
            workItem.setDelFlag("0");
        }
        
        // 批量插入工作项
        projectWorkItemMapper.batchInsertWorkItems(workItems);
        return true;
    }
    
    /**
     * 导入工作项数据
     *
     * @param workItems 工作项数据列表
     * @param applicationId 立项申请ID
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> importWorkItems(List<ProjectWorkItem> workItems, Long applicationId) {
        Map<String, Object> result = new HashMap<>();
        List<ProjectWorkItem> validWorkItems = new ArrayList<>();
        int successCount = 0;
        int failCount = 0;
        StringBuilder failMsg = new StringBuilder();
        
        if (workItems == null || workItems.isEmpty()) {
            failMsg.append("导入数据为空");
            result.put("msg", failMsg.toString());
            result.put("successCount", successCount);
            result.put("failCount", failCount);
            return result;
        }
        
        // 处理导入的数据
        int itemNo = 1;
        for (int i = 0; i < workItems.size(); i++) {
            ProjectWorkItem workItem = workItems.get(i);
            try {
                // 跳过空行
                if (workItem.getCategory() == null && workItem.getModule() == null && 
                    workItem.getFunctionCategory() == null && workItem.getFunctionDescription() == null) {
                    continue;
                }
                
                // 设置序号
                workItem.setItemNo(itemNo++);
                
                // 设置立项申请ID和创建者信息
                workItem.setApplicationId(applicationId);
                workItem.setCreateBy(SecurityUtils.getUsername());
                workItem.setCreateUserId(SecurityUtils.getUserId().toString());
                workItem.setCreateTime(DateUtils.getNowDate());
                workItem.setDelFlag("0");
                
                validWorkItems.add(workItem);
                successCount++;
            } catch (Exception e) {
                failCount++;
                String msg = "<br/>第" + (i + 1) + "行数据导入失败：" + e.getMessage();
                failMsg.append(msg);
            }
        }
        
        // 先删除该申请ID下的所有工作项，再批量插入
        if (successCount > 0) {
            projectWorkItemMapper.deleteWorkItemsByApplicationId(applicationId);
            
            // 批量插入工作项
            projectWorkItemMapper.batchInsertWorkItems(validWorkItems);
        }
        
        if (failCount > 0) {
            failMsg.insert(0, "共 " + failCount + " 条数据导入失败，错误如下：");
            result.put("msg", failMsg.toString());
        } else {
            result.put("msg", "共 " + successCount + " 条数据导入成功");
        }
        
        result.put("successCount", successCount);
        result.put("failCount", failCount);
        return result;
    }

    /**
     * 根据立项申请ID获取项目信息
     *
     * @param applicationId 立项申请ID
     * @return 项目信息
     */
    @Override
    public Map<String, Object> getProjectInfoByApplicationId(Long applicationId) {
        return projectWorkItemMapper.selectProjectInfoByApplicationId(applicationId);
    }
}