package com.ruoyi.system.service.impl;

import com.ruoyi.system.mapper.CommunityStatsMapper;
import com.ruoyi.system.service.ICommunityStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CommunityStatsServiceImpl implements ICommunityStatsService {

    @Autowired
    private CommunityStatsMapper communityStatsMapper;

    @Override
    public Map<String, Object> getStatsOverview(Long userId) {
        Map<String, Object> base = communityStatsMapper.getStatsOverview(userId);
        Map<String, Object> result = new HashMap<>();

        long todayViews = ((Number) base.getOrDefault("todayViews", 0)).longValue();
        long todayPosts = ((Number) base.getOrDefault("todayPosts", 0)).longValue();
        long totalArticles = ((Number) base.getOrDefault("totalArticles", 0)).longValue();
        long totalUsers = ((Number) base.getOrDefault("totalUsers", 0)).longValue();

        double avgLastMonthViews = ((Number) base.getOrDefault("avgLastMonthViews", 0)).doubleValue();
        double avgLastMonthDailyPosts = ((Number) base.getOrDefault("avgLastMonthDailyPosts", 0)).doubleValue();
        long yesterdayViews = ((Number) base.getOrDefault("yesterdayViews", 0)).longValue();
        long yesterdayPosts = ((Number) base.getOrDefault("yesterdayPosts", 0)).longValue();
        double avgLast7DaysViews = ((Number) base.getOrDefault("avgLast7DaysViews", 0)).doubleValue();
        double avgLast7DaysPosts = ((Number) base.getOrDefault("avgLast7DaysPosts", 0)).doubleValue();
        long lastMonthSameDayViews = ((Number) base.getOrDefault("lastMonthSameDayViews", 0)).longValue();
        long lastMonthSameDayPosts = ((Number) base.getOrDefault("lastMonthSameDayPosts", 0)).longValue();
        long thisMonthNewArticles = ((Number) base.getOrDefault("thisMonthNewArticles", 0)).longValue();
        long lastMonthNewArticles = ((Number) base.getOrDefault("lastMonthNewArticles", 0)).longValue();
        long thisMonthNewUsers = ((Number) base.getOrDefault("thisMonthNewUsers", 0)).longValue();
        long lastMonthNewUsers = ((Number) base.getOrDefault("lastMonthNewUsers", 0)).longValue();
        long lastMonthTotalUsers = ((Number) base.getOrDefault("lastMonthTotalUsers", 0)).longValue();

        double baseViews = (yesterdayViews > 0 ? yesterdayViews : 0);
        if (baseViews == 0) baseViews = (avgLastMonthViews > 0 ? avgLastMonthViews : 0);
        if (baseViews == 0) baseViews = (avgLast7DaysViews > 0 ? avgLast7DaysViews : 0);
        if (baseViews == 0) baseViews = (lastMonthSameDayViews > 0 ? lastMonthSameDayViews : 0);

        double basePosts = (yesterdayPosts > 0 ? yesterdayPosts : 0);
        if (basePosts == 0) basePosts = (lastMonthSameDayPosts > 0 ? lastMonthSameDayPosts : 0);
        if (basePosts == 0) {
            double avgCandidate = Math.max(avgLast7DaysPosts, avgLastMonthDailyPosts);
            if (avgCandidate >= 1) basePosts = avgCandidate;
        }

        double growthViews = baseViews > 0 ? ((todayViews - baseViews) / baseViews) * 100 : (todayViews > 0 ? 100 : 0);
        double safeBasePosts = basePosts >= 1 ? basePosts : 1;
        double growthPosts = basePosts > 0 ? ((todayPosts - safeBasePosts) / safeBasePosts) * 100 : (todayPosts > 0 ? 100 : 0);
        long lastMonthTotalArticles = ((Number) base.getOrDefault("lastMonthTotalArticles", 0)).longValue();
        double growthArticles = lastMonthTotalArticles > 0 ? ((double)(totalArticles - lastMonthTotalArticles) / lastMonthTotalArticles) * 100 : (totalArticles > 0 ? 100 : 0);
        double growthUsers = lastMonthTotalUsers > 0 ? ((double)(totalUsers - lastMonthTotalUsers) / lastMonthTotalUsers) * 100 : 0;

        result.put("todayViews", todayViews);
        result.put("todayPosts", todayPosts);
        result.put("totalArticles", totalArticles);
        result.put("totalUsers", totalUsers);
        result.put("growthViews", Math.round(growthViews));
        result.put("growthPosts", Math.round(growthPosts));
        result.put("growthArticles", Math.round(growthArticles));
        result.put("growthUsers", Math.round(growthUsers));

        return result;
    }

    @Scheduled(cron = "0 0 1 * * ?") // 每天凌晨1点执行
    public void updateDailyStats() {
        communityStatsMapper.updateDailyStats();
    }

    @Override
    public List<Map<String, Object>> getContentPerformance(String sortBy, int pageSize) {
        return communityStatsMapper.getContentPerformance(sortBy, pageSize);
    }

    @Override
    public Map<String, Object> getChartData(String range) {
        LocalDate endDate = LocalDate.now();
        LocalDate startDate;

        switch (String.valueOf(range)) {
            case "last7":
            case "7d":
                startDate = endDate.minusDays(6);
                break;
            case "last30":
            case "30d":
                startDate = endDate.minusDays(29);
                break;
            case "90d":
                startDate = endDate.minusDays(89);
                break;
            case "year":
                startDate = endDate.withDayOfYear(1);
                break;
            case "all":
                startDate = endDate.withDayOfYear(1);
                break;
            default:
                startDate = endDate.minusDays(29);
                break;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String startDateStr = startDate.format(formatter);
        String endDateStr = endDate.format(formatter);

        List<Map<String, Object>> dailyStats = communityStatsMapper.getDailyStats(startDateStr, endDateStr);

        List<String> xAxisData = new ArrayList<>();
        List<String> rawDates = new ArrayList<>();
        List<Long> viewsData = new ArrayList<>();
        List<Long> likesData = new ArrayList<>();
        List<Long> commentsData = new ArrayList<>();

        Map<String, Map<String, Object>> statsByDate = dailyStats.stream()
                .collect(Collectors.toMap(s -> s.get("stat_date").toString(), s -> s));

        for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
            String dateStr = date.format(formatter);
            xAxisData.add(date.format(DateTimeFormatter.ofPattern("M/d")));
            rawDates.add(dateStr);

            Map<String, Object> stats = statsByDate.get(dateStr);

            if (stats != null) {
                viewsData.add(((Number) stats.getOrDefault("daily_views", 0)).longValue());
                likesData.add(((Number) stats.getOrDefault("daily_likes", 0)).longValue());
                commentsData.add(((Number) stats.getOrDefault("daily_comments", 0)).longValue());
            } else {
                viewsData.add(0L);
                likesData.add(0L);
                commentsData.add(0L);
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("dates", xAxisData);
        result.put("rawDates", rawDates);
        result.put("views", viewsData);
        result.put("likes", likesData);
        result.put("comments", commentsData);

        return result;
    }

    @Override
    public Map<String, Object> getUserDistribution() {
        List<Map<String, Object>> locations = communityStatsMapper.getLocationDistribution();
        List<Map<String, Object>> professions = communityStatsMapper.getProfessionDistribution();
        Map<String, Object> result = new HashMap<>();
        result.put("locationDistribution", locations == null ? new ArrayList<>() : locations);
        result.put("professionDistribution", professions == null ? new ArrayList<>() : professions);
        return result;
    }
}


