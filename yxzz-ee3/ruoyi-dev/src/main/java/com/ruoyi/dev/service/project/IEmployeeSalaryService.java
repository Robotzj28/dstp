package com.ruoyi.dev.service.project;

import com.ruoyi.dev.domain.EmployeeSalary;

import java.util.List;
import java.util.Map;

/**
 * 人员工资表Service接口
 * 
 * @author yxzz
 */
public interface IEmployeeSalaryService {
    /**
     * 查询人员工资表列表
     * 
     * @param employeeSalary 人员工资表
     * @return 人员工资表集合
     */
    List<EmployeeSalary> selectEmployeeSalaryList(EmployeeSalary employeeSalary);
    
    /**
     * 查询人员工资表详情
     * 
     * @param id 人员工资表ID
     * @return 人员工资表
     */
    EmployeeSalary selectEmployeeSalaryById(Long id);
    
    /**
     * 新增人员工资表
     * 
     * @param employeeSalary 人员工资表
     * @return 结果
     */
    int insertEmployeeSalary(EmployeeSalary employeeSalary);
    
    /**
     * 修改人员工资表
     * 
     * @param employeeSalary 人员工资表
     * @return 结果
     */
    int updateEmployeeSalary(EmployeeSalary employeeSalary);
    
    /**
     * 删除人员工资表
     * 
     * @param id 人员工资表ID
     * @return 结果
     */
    int deleteEmployeeSalaryById(Long id);
    
    /**
     * 批量删除人员工资表
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteEmployeeSalaryByIds(Long[] ids);
    
    /**
     * 批量导入人员工资数据
     * 
     * @param salaryList 人员工资数据列表
     * @return 包含导入结果的Map，包括msg(消息)和failCount(失败条数)
     */
    Map<String, Object> importSalary(List<EmployeeSalary> salaryList);
}