package com.ruoyi.dev.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 员工Mapper接口
 * 
 * @author yxzz
 */
@Mapper
public interface EmployeeMapper {

    /**
     * 根据员工姓名查询员工ID（模糊匹配）
     * 
     * @param employeeName 员工姓名
     * @return 员工ID
     */
    @Select("SELECT user_id FROM sys_user WHERE nick_name LIKE CONCAT('%', #{employeeName}, '%') OR user_name LIKE CONCAT('%', #{employeeName}, '%') ORDER BY CASE WHEN nick_name = #{employeeName} OR user_name = #{employeeName} THEN 0 ELSE 1 END LIMIT 1")
    String selectEmployeeIdByName(@Param("employeeName") String employeeName);
} 