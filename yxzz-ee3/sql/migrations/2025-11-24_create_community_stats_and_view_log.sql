-- 创建 community_stats 表（兼容统计更新逻辑）
CREATE TABLE IF NOT EXISTS `community_stats` (
  `id` BIGINT PRIMARY KEY,
  `views` BIGINT NOT NULL DEFAULT 0,
  `likes` BIGINT NOT NULL DEFAULT 0,
  `comments` BIGINT NOT NULL DEFAULT 0,
  `collections` BIGINT NOT NULL DEFAULT 0,
  `daily_views` BIGINT NOT NULL DEFAULT 0,
  `daily_likes` BIGINT NOT NULL DEFAULT 0,
  `daily_comments` BIGINT NOT NULL DEFAULT 0,
  `daily_collections` BIGINT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 创建浏览日志表（用于按用户统计“今日阅读”）
CREATE TABLE IF NOT EXISTS `community_article_view_log` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
  `article_id` BIGINT NOT NULL,
  `user_id` BIGINT NULL,
  `view_time` DATETIME NOT NULL,
  `ip` VARCHAR(64) NULL,
  `user_agent` VARCHAR(255) NULL,
  `del_flag` CHAR(1) DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 幂等创建索引（兼容低版本MySQL，无 IF EXISTS）
-- idx_view_time
SET @exists := (
  SELECT COUNT(*) FROM information_schema.STATISTICS 
  WHERE table_schema = DATABASE() AND table_name = 'community_article_view_log' AND index_name = 'idx_view_time'
);
SET @sql := IF(@exists = 0, 'CREATE INDEX `idx_view_time` ON `community_article_view_log` (`view_time`)', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- idx_user_view
SET @exists := (
  SELECT COUNT(*) FROM information_schema.STATISTICS 
  WHERE table_schema = DATABASE() AND table_name = 'community_article_view_log' AND index_name = 'idx_user_view'
);
SET @sql := IF(@exists = 0, 'CREATE INDEX `idx_user_view` ON `community_article_view_log` (`user_id`, `view_time`)', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- idx_article_view
SET @exists := (
  SELECT COUNT(*) FROM information_schema.STATISTICS 
  WHERE table_schema = DATABASE() AND table_name = 'community_article_view_log' AND index_name = 'idx_article_view'
);
SET @sql := IF(@exists = 0, 'CREATE INDEX `idx_article_view` ON `community_article_view_log` (`article_id`, `view_time`)', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;
