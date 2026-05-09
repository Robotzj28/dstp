package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.EmployeeSalary;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 人员工资表Mapper接口
 * 
 * @author yxzz
 */
@Mapper
public interface EmployeeSalaryMapper {
    
    /**
     * 根据员工ID查询工资信息
     *
     * @param employeeId 员工ID
     * @return 工资信息
     */
    EmployeeSalary selectEmployeeSalaryByEmployeeId(@Param("employeeId") String employeeId);
    
    /**
     * 查询所有人员工资表列表
     *
     * @return 人员工资表集合
     */
    List<EmployeeSalary> selectAllEmployeeSalary();
    
    /**
     * 根据ID查询人员工资表
     *
     * @param id 主键ID
     * @return 人员工资表
     */
    EmployeeSalary selectById(Long id);
    
    /**
     * 查询人员工资表列表
     *
     * @param employeeSalary 人员工资表信息
     * @return 人员工资表集合
     */
    List<EmployeeSalary> selectList(EmployeeSalary employeeSalary);
    
    /**
     * 新增人员工资表
     *
     * @param employeeSalary 人员工资表信息
     * @return 结果
     */
    int insert(EmployeeSalary employeeSalary);
    
    /**
     * 修改人员工资表
     *
     * @param employeeSalary 人员工资表信息
     * @return 结果
     */
    int updateById(EmployeeSalary employeeSalary);
    
    /**
     * 删除人员工资表
     *
     * @param id 主键ID
     * @return 结果
     */
    int deleteById(Long id);
    
    /**
     * 批量删除人员工资表
     *
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    int deleteBatchIds(java.util.Collection<Long> ids);
}