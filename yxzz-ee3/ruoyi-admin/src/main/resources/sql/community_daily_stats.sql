
CREATE TABLE `community_daily_stats` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `stats_date` date NOT NULL COMMENT '统计日期',
  `total_articles` int(11) NOT NULL DEFAULT '0' COMMENT '文章总数',
  `daily_new_articles` int(11) NOT NULL DEFAULT '0' COMMENT '今日新增文章',
  `total_views` int(11) NOT NULL DEFAULT '0' COMMENT '总阅读量',
  `daily_views` int(11) NOT NULL DEFAULT '0' COMMENT '今日阅读量',
  `total_users` int(11) NOT NULL DEFAULT '0' COMMENT '用户总数',
  `daily_new_users` int(11) NOT NULL DEFAULT '0' COMMENT '今日新增用户',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_stats_date` (`stats_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社区每日数据统计表';
