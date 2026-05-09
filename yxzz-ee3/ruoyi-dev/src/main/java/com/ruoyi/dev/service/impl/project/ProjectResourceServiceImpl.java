package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.dev.domain.ProjectWorkItem;
import com.ruoyi.dev.domain.vo.ProjectResourceVO;
import com.ruoyi.dev.domain.vo.ProjectResourceVO.DepartmentResource;
import com.ruoyi.dev.domain.vo.ProjectResourceVO.MemberResource;
import com.ruoyi.dev.service.project.IProjectResourceService;
import com.ruoyi.dev.service.project.IProjectWorkItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 项目资源Service业务层处理
 *
 * @author yxzz
 */
@Service
public class ProjectResourceServiceImpl implements IProjectResourceService {

    @Autowired
    private IProjectWorkItemService workItemService;

    /**
     * 获取项目人力资源配置清单
     *
     * @param applicationId 立项申请ID
     * @return 人力资源配置信息
     */
    @Override
    public ProjectResourceVO getResourceListByApplicationId(Long applicationId) {
        // 获取项目所有工作项
        List<ProjectWorkItem> workItems = workItemService.listWorkItemsByApplicationId(applicationId);
        
        // 构建返回结果
        ProjectResourceVO resourceVO = new ProjectResourceVO();
        
        // 按部门分组
        Map<String, List<ProjectWorkItem>> departmentMap = workItems.stream()
                .filter(item -> item.getDepartmentId() != null && !item.getDepartmentId().isEmpty())
                .collect(Collectors.groupingBy(ProjectWorkItem::getDepartmentId));
        
        // 构建部门资源列表
        List<DepartmentResource> departmentList = new ArrayList<>();
        int totalWorkload = 0;
        
        for (Map.Entry<String, List<ProjectWorkItem>> entry : departmentMap.entrySet()) {
            String departmentId = entry.getKey();
            List<ProjectWorkItem> departmentItems = entry.getValue();
            
            // 获取部门第一个工作项中的部门名称
            String departmentName = departmentItems.get(0).getDepartmentName();
            
            // 创建部门资源对象
            DepartmentResource department = new DepartmentResource();
            department.setDepartmentId(departmentId);
            department.setDepartmentName(departmentName);
            
            // 构建部门人员信息
            List<MemberResource> members = new ArrayList<>();
            int departmentTotalWorkload = 0;
            
            for (ProjectWorkItem item : departmentItems) {
                MemberResource member = new MemberResource();
                member.setId(item.getId());
                member.setItemNo(item.getItemNo());
                member.setName(item.getAssignedTo());
                member.setPosition(item.getPositionName());
                // 设置功能描述为工作职责
                member.setWorkResponsibility(item.getFunctionDescription());
                // 工作量设置为计划工期
                member.setPlannedDuration(item.getWorkload());
                // 工作项类型取自类别字段
                member.setWorkItemType(item.getCategory());
                
                // 日期格式化
                if (item.getEstimatedStartDate() != null) {
                    member.setEstimatedStartDate(DateUtils.parseDateToStr("yyyy-MM-dd", item.getEstimatedStartDate()));
                }
                if (item.getEstimatedEndDate() != null) {
                    member.setEstimatedEndDate(DateUtils.parseDateToStr("yyyy-MM-dd", item.getEstimatedEndDate()));
                }
                
                members.add(member);
                
                // 累加部门工作量
                if (item.getWorkload() != null) {
                    departmentTotalWorkload += item.getWorkload();
                }
            }
            
            department.setMembers(members);
            department.setTotalMembers(members.size());
            department.setTotalWorkload(departmentTotalWorkload);
            
            departmentList.add(department);
            
            // 累加总工作量
            totalWorkload += departmentTotalWorkload;
        }
        
        resourceVO.setDepartments(departmentList);
        resourceVO.setTotal(workItems.size());
        resourceVO.setTotalWorkload(totalWorkload);
        
        return resourceVO;
    }
}