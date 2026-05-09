package com.ruoyi.dev.mapper.creation;

import org.apache.ibatis.annotations.Param;

public interface CommunityViewLogMapper {
    int insertLog(@Param("articleId") Long articleId, @Param("userId") Long userId);
    Integer countTodayViewsByUser(@Param("userId") Long userId);
    Integer countTodayViewsAll();
}

