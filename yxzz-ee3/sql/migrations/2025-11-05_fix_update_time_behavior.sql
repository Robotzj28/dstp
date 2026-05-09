-- 修复 community_article.update_time 每次浏览都会变化的问题
-- 原因：列定义包含 ON UPDATE CURRENT_TIMESTAMP，任何 UPDATE 都会自动刷新更新时间
-- 方案：移除 ON UPDATE，使更新时间仅在明确更新内容时变更（由业务 SQL 设置）

ALTER TABLE `community_article`
  MODIFY COLUMN `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP;

-- 可选：如果有依赖“当天浏览量=当天 update_time 记录数”的统计，请调整统计逻辑。
-- 例如将当天浏览量改为专门的视图日志表统计，或使用 last_view_time 字段（需新增列）。