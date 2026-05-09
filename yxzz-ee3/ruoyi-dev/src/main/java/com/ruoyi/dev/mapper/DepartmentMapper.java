package com.ruoyi.dev.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 部门Mapper接口
 * 
 * @author yxzz
 */
@Mapper
public interface DepartmentMapper {

    /**
     * 根据部门名称查询部门ID（模糊匹配）
     * 
     * @param departmentName 部门名称
     * @return 部门ID
     */
    @Select("SELECT dept_id FROM sys_dept WHERE dept_name LIKE CONCAT('%', #{departmentName}, '%') ORDER BY CASE WHEN dept_name = #{departmentName} THEN 0 ELSE 1 END LIMIT 1")
    Long selectDepartmentIdByName(@Param("departmentName") String departmentName);
} 