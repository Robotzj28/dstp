package com.ruoyi.system.service;

import java.util.List;
import java.util.Map;

public interface ICommunityStatsService {

    Map<String, Object> getStatsOverview(Long userId);

    List<Map<String, Object>> getContentPerformance(String sortBy, int pageSize);

    Map<String, Object> getChartData(String range);

    Map<String, Object> getUserDistribution();
}
