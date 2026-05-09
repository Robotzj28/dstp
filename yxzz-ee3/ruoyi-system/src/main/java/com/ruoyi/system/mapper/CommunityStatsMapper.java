package com.ruoyi.system.mapper;

import java.util.List;
import java.util.Map;
import com.ruoyi.system.domain.CommunityStats;

public interface CommunityStatsMapper {

    Map<String, Object> getStatsOverview(Long userId);

    List<Map<String, Object>> getContentPerformance(String sortBy, int pageSize);

    List<Map<String, Object>> getDailyStats(String startDate, String endDate);

    void updateDailyStats();

    void insertStats(CommunityStats stats);

    void incrementViews(Long id);

    List<Map<String, Object>> getLocationDistribution();

    List<Map<String, Object>> getProfessionDistribution();
}
