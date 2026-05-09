
CREATE TABLE `community_daily_stats` (
  `stat_date` date NOT NULL COMMENT '统计日期',
  `daily_views` int(11) unsigned NOT NULL DEFAULT '0' COMMENT '每日总浏览量',
  `daily_likes` int(11) unsigned NOT NULL DEFAULT '0' COMMENT '每日总点赞数',
  `daily_comments` int(11) unsigned NOT NULL DEFAULT '0' COMMENT '每日总评论数',
  `daily_posts` int(11) unsigned NOT NULL DEFAULT '0' COMMENT '每日新发布文章数',
  PRIMARY KEY (`stat_date`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社区每日统计表';
