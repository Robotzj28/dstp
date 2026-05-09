package com.ruoyi.dev.service.impl.project;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.dev.domain.EmployeeSalary;
import com.ruoyi.dev.mapper.DepartmentMapper;
import com.ruoyi.dev.mapper.EmployeeMapper;
import com.ruoyi.dev.mapper.EmployeeSalaryMapper;
import com.ruoyi.dev.mapper.PositionMapper;
import com.ruoyi.dev.service.project.IEmployeeSalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 人员工资表Service业务层处理
 * 
 * @author yxzz
 */
@Service
public class EmployeeSalaryServiceImpl implements IEmployeeSalaryService {
    @Autowired
    private EmployeeSalaryMapper employeeSalaryMapper;
    
    @Autowired
    private EmployeeMapper employeeMapper;
    
    @Autowired
    private DepartmentMapper departmentMapper;
    
    @Autowired
    private PositionMapper positionMapper;

    /**
     * 查询人员工资表列表
     * 
     * @param employeeSalary 人员工资表
     * @return 人员工资表
     */
    @Override
    public List<EmployeeSalary> selectEmployeeSalaryList(EmployeeSalary employeeSalary) {
        return employeeSalaryMapper.selectAllEmployeeSalary();
    }

    /**
     * 查询人员工资表详情
     * 
     * @param id 人员工资表ID
     * @return 人员工资表
     */
    @Override
    public EmployeeSalary selectEmployeeSalaryById(Long id) {
        return employeeSalaryMapper.selectById(id);
    }

    /**
     * 新增人员工资表
     * 
     * @param employeeSalary 人员工资表
     * @return 结果
     */
    @Override
    public int insertEmployeeSalary(EmployeeSalary employeeSalary) {
        // 如果只提供了姓名，没有ID，则查找ID
        if (employeeSalary.getEmployeeId() == null && employeeSalary.getEmployeeName() != null && !employeeSalary.getEmployeeName().isEmpty()) {
            String employeeId = employeeMapper.selectEmployeeIdByName(employeeSalary.getEmployeeName());
            employeeSalary.setEmployeeId(employeeId);
        }
        
        // 如果只提供了部门名称，没有部门ID，则查找部门ID
        if (employeeSalary.getDepartmentId() == null && employeeSalary.getDepartmentName() != null && !employeeSalary.getDepartmentName().isEmpty()) {
            Long departmentId = departmentMapper.selectDepartmentIdByName(employeeSalary.getDepartmentName());
            employeeSalary.setDepartmentId(departmentId);
        }
        
//        // 如果只提供了岗位名称，没有岗位ID，则查找岗位ID
//        if (employeeSalary.getPositionId() == null && employeeSalary.getPositionName() != null && !employeeSalary.getPositionName().isEmpty()) {
//            Long positionId = positionMapper.selectPositionIdByName(employeeSalary.getPositionName());
//            employeeSalary.setPositionId(positionId);
//        }
//
        employeeSalary.setCreateTime(DateUtils.getNowDate());
        employeeSalary.setCreateUser(SecurityUtils.getUsername());
        employeeSalary.setDelFlag("0");
        return employeeSalaryMapper.insert(employeeSalary);
    }

    /**
     * 修改人员工资表
     * 
     * @param employeeSalary 人员工资表
     * @return 结果
     */
    @Override
    public int updateEmployeeSalary(EmployeeSalary employeeSalary) {
        // 如果只提供了姓名，没有ID，则查找ID
        if (employeeSalary.getEmployeeId() == null && employeeSalary.getEmployeeName() != null && !employeeSalary.getEmployeeName().isEmpty()) {
            String employeeId = employeeMapper.selectEmployeeIdByName(employeeSalary.getEmployeeName());
            employeeSalary.setEmployeeId(employeeId);
        }
        
        // 如果只提供了部门名称，没有部门ID，则查找部门ID
        if (employeeSalary.getDepartmentId() == null && employeeSalary.getDepartmentName() != null && !employeeSalary.getDepartmentName().isEmpty()) {
            Long departmentId = departmentMapper.selectDepartmentIdByName(employeeSalary.getDepartmentName());
            employeeSalary.setDepartmentId(departmentId);
        }
        
//        // 如果只提供了岗位名称，没有岗位ID，则查找岗位ID
//        if (employeeSalary.getPositionId() == null && employeeSalary.getPositionName() != null && !employeeSalary.getPositionName().isEmpty()) {
//            Long positionId = positionMapper.selectPositionIdByName(employeeSalary.getPositionName());
//            employeeSalary.setPositionId(positionId);
//        }
        
        employeeSalary.setUpdateTime(DateUtils.getNowDate());
        employeeSalary.setUpdateUser(SecurityUtils.getUsername());
        return employeeSalaryMapper.updateById(employeeSalary);
    }

    /**
     * 删除人员工资表信息
     * 
     * @param id 人员工资表ID
     * @return 结果
     */
    @Override
    public int deleteEmployeeSalaryById(Long id) {
        return employeeSalaryMapper.deleteById(id);
    }

    /**
     * 批量删除人员工资表
     * 
     * @param ids 需要删除的人员工资表ID
     * @return 结果
     */
    @Override
    public int deleteEmployeeSalaryByIds(Long[] ids) {
        return employeeSalaryMapper.deleteBatchIds(Arrays.asList(ids));
    }
    
    /**
     * 批量导入人员工资数据
     * 
     * @param salaryList 人员工资数据列表
     * @return 包含导入结果的Map，包括msg(消息)和failCount(失败条数)
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> importSalary(List<EmployeeSalary> salaryList) {
        Map<String, Object> result = new HashMap<>();
        
        if (salaryList == null || salaryList.isEmpty()) {
            result.put("msg", "导入数据为空");
            result.put("failCount", 0);
            return result;
        }
        
        int successCount = 0;
        int failCount = 0;
        StringBuilder failMsg = new StringBuilder();
        
        for (int i = 0; i < salaryList.size(); i++) {
            try {
                EmployeeSalary salary = salaryList.get(i);
                
                // 查找员工ID
                if (salary.getEmployeeId() == null && salary.getEmployeeName() != null && !salary.getEmployeeName().isEmpty()) {
                    String employeeId = employeeMapper.selectEmployeeIdByName(salary.getEmployeeName());
                    if (employeeId == null) {
                        failCount++;
                        failMsg.append("<br/>第 ").append(i + 1).append(" 行数据导入失败：未找到员工 [").append(salary.getEmployeeName()).append("] 的ID");
                        continue;
                    }
                    salary.setEmployeeId(employeeId);
                }
                
                // 查找部门ID
                if (salary.getDepartmentId() == null && salary.getDepartmentName() != null && !salary.getDepartmentName().isEmpty()) {
                    Long departmentId = departmentMapper.selectDepartmentIdByName(salary.getDepartmentName());
                    if (departmentId == null) {
                        failCount++;
                        failMsg.append("<br/>第 ").append(i + 1).append(" 行数据导入失败：未找到部门 [").append(salary.getDepartmentName()).append("] 的ID");
                        continue;
                    }
                    salary.setDepartmentId(departmentId);
                }
                
                // 查找岗位ID
//                if (salary.getPositionId() == null && salary.getPositionName() != null && !salary.getPositionName().isEmpty()) {
//                    Long positionId = positionMapper.selectPositionIdByName(salary.getPositionName());
//                    if (positionId == null) {
//                        failCount++;
//                        failMsg.append("<br/>第 ").append(i + 1).append(" 行数据导入失败：未找到岗位 [").append(salary.getPositionName()).append("] 的ID");
//                        continue;
//                    }
//                    salary.setPositionId(positionId);
//                }
                
                // 设置创建信息
                salary.setCreateTime(DateUtils.getNowDate());
                salary.setCreateUser(SecurityUtils.getUsername());
                salary.setDelFlag("0");
                
                employeeSalaryMapper.insert(salary);
                successCount++;
            } catch (Exception e) {
                failCount++;
                failMsg.append("<br/>第 ").append(i + 1).append(" 行数据导入失败：").append(e.getMessage());
            }
        }
        
        String message = "导入成功：" + successCount + " 条，失败：" + failCount + " 条" + (failCount > 0 ? "，失败原因：" + failMsg.toString() : "");
        result.put("msg", message);
        result.put("failCount", failCount);
        result.put("successCount", successCount);
        
        return result;
    }
}