package com.ruoyi.dev.service.impl.project;

import com.ruoyi.dev.domain.EmployeeSalary;
import com.ruoyi.dev.domain.ProjectWorkItem;
import com.ruoyi.dev.domain.vo.ProjectFinanceCostVO;
import com.ruoyi.dev.domain.vo.ProjectFinanceCostVO.DepartmentCost;
import com.ruoyi.dev.domain.vo.ProjectFinanceCostVO.MemberCost;
import com.ruoyi.dev.service.project.IEmployeeSalaryService;
import com.ruoyi.dev.service.project.IProjectFinanceService;
import com.ruoyi.dev.service.project.IProjectWorkItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 项目财务Service业务层处理
 *
 * @author yxzz
 */
@Service
public class ProjectFinanceServiceImpl implements IProjectFinanceService {

    @Autowired
    private IProjectWorkItemService workItemService;
    
    @Autowired
    private IEmployeeSalaryService employeeSalaryService;

    /**
     * 获取项目财务成本核算明细
     *
     * @param applicationId 立项申请ID
     * @return 财务成本核算信息
     */
    @Override
    public ProjectFinanceCostVO getCostByApplicationId(Long applicationId) {
        // 获取项目所有工作项
        List<ProjectWorkItem> workItems = workItemService.listWorkItemsByApplicationId(applicationId);
        
        // 构建返回结果
        ProjectFinanceCostVO costVO = new ProjectFinanceCostVO();
        
        // 按部门分组
        Map<String, List<ProjectWorkItem>> departmentMap = workItems.stream()
                .filter(item -> item.getDepartmentId() != null && !item.getDepartmentId().isEmpty())
                .collect(Collectors.groupingBy(ProjectWorkItem::getDepartmentId));
        
        // 获取所有相关员工的工资信息
        List<String> employeeNames = workItems.stream()
                .map(ProjectWorkItem::getAssignedTo)
                .distinct()
                .collect(Collectors.toList());
                
        // 创建员工姓名到工资信息的映射
        Map<String, EmployeeSalary> salaryMap = new HashMap<>();
        
        // 查询员工工资信息
        for (String employeeName : employeeNames) {
            if (employeeName != null && !employeeName.isEmpty()) {
                EmployeeSalary query = new EmployeeSalary();
                query.setEmployeeName(employeeName);
                List<EmployeeSalary> salaries = employeeSalaryService.selectEmployeeSalaryList(query);
                if (salaries != null && !salaries.isEmpty()) {
                    // 如果有多条记录，取最新的一条
                    salaryMap.put(employeeName, salaries.get(0));
                }
            }
        }
        
        // 构建部门成本列表
        List<DepartmentCost> departmentList = new ArrayList<>();
        BigDecimal totalCost = BigDecimal.ZERO;
        
        for (Map.Entry<String, List<ProjectWorkItem>> entry : departmentMap.entrySet()) {
            String departmentId = entry.getKey();
            List<ProjectWorkItem> departmentItems = entry.getValue();
            
            // TODO zj 3 合同评审-项目收益分析页面，项目交付资金池下面的部门应该要显示部门名称，现在显示的编号（待联调确认）
            // 获取部门名称
            String departmentName = departmentId; // 默认使用部门ID
            if (!departmentItems.isEmpty()) {
                // 遍历部门内所有工作项，查找有效的部门名称
                for (ProjectWorkItem item : departmentItems) {
                    if (item.getDepartmentName() != null && !item.getDepartmentName().isEmpty()) {
                        departmentName = item.getDepartmentName();
                        break; // 找到第一个有效的部门名称就可以了
                    }
                }
            }
            
            // 创建部门成本对象
            DepartmentCost department = new DepartmentCost();
            department.setDepartmentId(departmentId);
            department.setDepartmentName(departmentName);
            
            // 构建部门人员成本信息
            List<MemberCost> members = new ArrayList<>();
            BigDecimal departmentTotalCost = BigDecimal.ZERO;
            Integer departmentTotalDuration = 0;
            
            for (ProjectWorkItem item : departmentItems) {
                MemberCost member = new MemberCost();
                member.setId(item.getId());
                member.setItemNo(item.getItemNo());
                member.setName(item.getAssignedTo());
                member.setPosition(item.getPositionName());
                
                // 从工资表获取薪资数据
                BigDecimal baseSalary = BigDecimal.ZERO;
                BigDecimal positionSalary = BigDecimal.ZERO;
                BigDecimal performanceSalary = BigDecimal.ZERO;
                
                // 查找员工工资记录
                EmployeeSalary salary = salaryMap.get(item.getAssignedTo());
                
                if (salary != null) {
                    // 使用实际工资数据
                    baseSalary = salary.getBasicSalary() != null ? salary.getBasicSalary() : BigDecimal.ZERO;
                    positionSalary = salary.getPositionSalary() != null ? salary.getPositionSalary() : BigDecimal.ZERO;
                    performanceSalary = salary.getPerformanceSalary() != null ? salary.getPerformanceSalary() : BigDecimal.ZERO;
                } else {
                    // 如果没有找到记录，使用根据岗位的估算值作为备选
                    baseSalary = getBaseSalaryByPosition(item.getPositionName());
                    positionSalary = getPositionSalaryByPosition(item.getPositionName());
                    performanceSalary = getPerformanceSalaryByPosition(item.getPositionName());
                }
                
                member.setBaseSalary(baseSalary);
                member.setPositionSalary(positionSalary);
                member.setPerformanceSalary(performanceSalary);
                
                // 计算小计
                BigDecimal subtotal = baseSalary.add(positionSalary).add(performanceSalary);
                member.setSubtotal(subtotal);
                
                // 社保及公积金
                BigDecimal socialInsurance;
                if (salary != null && salary.getSocialSecurity() != null) {
                    // 如果有实际数据，使用实际的社保数据
                    socialInsurance = salary.getSocialSecurity();
                } else {
                    // 按小计的约8%估算
                    socialInsurance = subtotal.multiply(new BigDecimal("0.08")).setScale(2, RoundingMode.HALF_UP);
                }
                member.setSocialInsurance(socialInsurance);
                
                // 工期取自工作量
                Integer duration = item.getWorkload();
                member.setDuration(duration);
                
                // 累加部门总工期
                if (duration != null) {
                    departmentTotalDuration += duration;
                }
                
                // 计算总成本(按日薪*工期计算)
                BigDecimal totalMemberCost = BigDecimal.ZERO;
                if (duration != null && duration > 0) {
                    // 计算日薪 = 月薪/22工作日
                    BigDecimal dailySalary = subtotal.add(socialInsurance).divide(new BigDecimal("22"), 2, RoundingMode.HALF_UP);
                    totalMemberCost = dailySalary.multiply(new BigDecimal(duration)).setScale(0, RoundingMode.HALF_UP);
                }
                
                member.setTotalCost(totalMemberCost);
                members.add(member);
                
                // 累加部门总成本
                departmentTotalCost = departmentTotalCost.add(totalMemberCost);
            }
            
            department.setMembers(members);
            department.setMemberCount(members.size());
            department.setDepartmentTotalCost(departmentTotalCost);
            department.setDepartmentTotalDuration(departmentTotalDuration);
            
            departmentList.add(department);
            
            // 累加总成本
            totalCost = totalCost.add(departmentTotalCost);
        }
        
        costVO.setDepartments(departmentList);
        costVO.setTotalCost(totalCost);
        
        return costVO;
    }
    
    /**
     * 根据岗位获取基本工资
     * 
     * @param position 岗位名称
     * @return 基本工资
     */
    private BigDecimal getBaseSalaryByPosition(String position) {
        // 根据岗位名称模拟基本工资数据
        if (position == null) {
            return new BigDecimal("6000");
        }
        
        if (position.contains("经理") || position.contains("主管")) {
            return new BigDecimal("8000");
        } else if (position.contains("架构师") || position.contains("高级")) {
            return new BigDecimal("7500");
        } else if (position.contains("工程师") || position.contains("开发")) {
            return new BigDecimal("6500");
        } else if (position.contains("设计")) {
            return new BigDecimal("6000");
        } else if (position.contains("测试")) {
            return new BigDecimal("5500");
        } else {
            return new BigDecimal("5000");
        }
    }
    
    /**
     * 根据岗位获取岗位工资
     * 
     * @param position 岗位名称
     * @return 岗位工资
     */
    private BigDecimal getPositionSalaryByPosition(String position) {
        // 根据岗位名称模拟岗位工资数据
        if (position == null) {
            return new BigDecimal("4000");
        }
        
        if (position.contains("经理") || position.contains("主管")) {
            return new BigDecimal("10000");
        } else if (position.contains("架构师") || position.contains("高级")) {
            return new BigDecimal("9000");
        } else if (position.contains("工程师") || position.contains("开发")) {
            return new BigDecimal("7000");
        } else if (position.contains("设计")) {
            return new BigDecimal("6000");
        } else if (position.contains("测试")) {
            return new BigDecimal("5000");
        } else {
            return new BigDecimal("4000");
        }
    }
    
    /**
     * 根据岗位获取绩效工资
     * 
     * @param position 岗位名称
     * @return 绩效工资
     */
    private BigDecimal getPerformanceSalaryByPosition(String position) {
        // 根据岗位名称模拟绩效工资数据
        if (position == null) {
            return new BigDecimal("3000");
        }
        
        if (position.contains("经理") || position.contains("主管")) {
            return new BigDecimal("7000");
        } else if (position.contains("架构师") || position.contains("高级")) {
            return new BigDecimal("6000");
        } else if (position.contains("工程师") || position.contains("开发")) {
            return new BigDecimal("5000");
        } else if (position.contains("设计")) {
            return new BigDecimal("4000");
        } else if (position.contains("测试")) {
            return new BigDecimal("3500");
        } else {
            return new BigDecimal("3000");
        }
    }
}