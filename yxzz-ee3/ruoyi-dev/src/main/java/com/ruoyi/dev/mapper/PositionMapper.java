package com.ruoyi.dev.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 岗位Mapper接口
 * 
 * @author yxzz
 */
@Mapper
public interface PositionMapper {

    /**
     * 根据岗位名称查询岗位ID（模糊匹配）
     * 
     * @param positionName 岗位名称
     * @return 岗位ID
     */
    @Select("SELECT post_id FROM sys_post WHERE post_name LIKE CONCAT('%', #{positionName}, '%') ORDER BY CASE WHEN post_name = #{positionName} THEN 0 ELSE 1 END LIMIT 1")
    Long selectPositionIdByName(@Param("positionName") String positionName);
} 