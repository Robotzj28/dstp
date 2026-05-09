

-- 社区与创作中心模块建表脚本（MySQL 8+）
-- 说明：请根据实际库名执行；若已存在请谨慎调整字段与索引

-- 1) 文章表
CREATE TABLE IF NOT EXISTS `community_article` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT '作者用户ID（关联 sys_user.id 或业务用户表）',
  `title` VARCHAR(255) NOT NULL COMMENT '文章标题',
  `summary` VARCHAR(512) DEFAULT NULL COMMENT '文章摘要',
  `content_html` MEDIUMTEXT COMMENT '正文HTML',
  `cover_image` VARCHAR(255) DEFAULT NULL COMMENT '封面图片URL',
  `category` VARCHAR(64) DEFAULT NULL COMMENT '分类（如 tech/design 等）',
  `visibility` VARCHAR(16) DEFAULT 'public' COMMENT '可见性（public/private/link）',
  `comment_setting` VARCHAR(16) DEFAULT 'all' COMMENT '评论设置（all/followers/none）',
  `status` VARCHAR(16) DEFAULT 'draft' COMMENT '状态（draft/published）',
  `author_name` VARCHAR(64) DEFAULT NULL COMMENT '作者展示名',
  `author_avatar` VARCHAR(255) DEFAULT NULL COMMENT '作者头像',
  `publish_time` DATETIME DEFAULT NULL COMMENT '发布时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `views` BIGINT DEFAULT 0 COMMENT '浏览数',
  `likes` BIGINT DEFAULT 0 COMMENT '点赞数（可冗余加速统计）',
  `comments` BIGINT DEFAULT 0 COMMENT '评论数（可冗余）',
  `collections` BIGINT DEFAULT 0 COMMENT '收藏数（可冗余）',
  `del_flag` TINYINT DEFAULT 0 COMMENT '删除标记',
  `create_by` VARCHAR(64) DEFAULT NULL,
  `create_user_id` BIGINT DEFAULT NULL,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_by` VARCHAR(64) DEFAULT NULL,
  `update_user_id` BIGINT DEFAULT NULL,
  `remark` VARCHAR(512) DEFAULT NULL,
  KEY `idx_user` (`user_id`),
  KEY `idx_status` (`status`),
  KEY `idx_category` (`category`),
  KEY `idx_visibility` (`visibility`),
  KEY `idx_update_time` (`update_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社区文章';

-- 2) 标签表
CREATE TABLE IF NOT EXISTS `community_tag` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `name` VARCHAR(64) NOT NULL UNIQUE COMMENT '标签名称',
  `use_count` INT DEFAULT 0 COMMENT '使用次数',
  `del_flag` TINYINT DEFAULT 0,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社区标签';

-- 3) 分类表
CREATE TABLE IF NOT EXISTS `community_category` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `name` VARCHAR(64) NOT NULL UNIQUE COMMENT '分类名称',
  `sort_value` INT DEFAULT 0 COMMENT '排序值',
  `del_flag` TINYINT DEFAULT 0,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社区分类';

-- 3.5) 评论表
CREATE TABLE IF NOT EXISTS `community_comment` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `article_id` BIGINT NOT NULL COMMENT '文章ID',
  `user_id` BIGINT NOT NULL COMMENT '评论用户ID',
  `content` TEXT NOT NULL COMMENT '评论内容',
  `parent_id` BIGINT DEFAULT NULL COMMENT '父评论ID（为空表示顶级评论）',
  `root_id` BIGINT DEFAULT NULL COMMENT '根评论ID（第一层根节点）',
  `status` VARCHAR(16) NOT NULL DEFAULT 'active' COMMENT '评论状态：active/hidden',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  KEY `idx_comment_article` (`article_id`),
  KEY `idx_comment_parent` (`parent_id`),
  KEY `idx_comment_root` (`root_id`),
  KEY `idx_comment_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章评论';

-- 4) 点赞表（用户-文章 唯一）
CREATE TABLE IF NOT EXISTS `community_like` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `article_id` BIGINT NOT NULL,
  `user_id` BIGINT NOT NULL,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY `uk_like_article_user` (`article_id`, `user_id`),
  KEY `idx_like_user` (`user_id`),
  KEY `idx_like_article` (`article_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章点赞';

-- 5) 收藏表（用户-文章 唯一）
CREATE TABLE IF NOT EXISTS `community_collect` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `article_id` BIGINT NOT NULL,
  `user_id` BIGINT NOT NULL,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY `uk_collect_article_user` (`article_id`, `user_id`),
  KEY `idx_collect_user` (`user_id`),
  KEY `idx_collect_article` (`article_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章收藏';

-- 6) 关注作者表（用户-作者 唯一）
CREATE TABLE IF NOT EXISTS `community_follow` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `author_id` BIGINT NOT NULL,
  `user_id` BIGINT NOT NULL,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY `uk_follow_author_user` (`author_id`, `user_id`),
  KEY `idx_follow_user` (`user_id`),
  KEY `idx_follow_author` (`author_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='关注作者';


-- 可选：文章与标签关联表（若不使用 tags_str 或类型处理器，可建立多对多关系）
-- CREATE TABLE IF NOT EXISTS `community_article_tag` (
--   `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
--   `article_id` BIGINT NOT NULL,
--   `tag_id` BIGINT NOT NULL,
--   UNIQUE KEY `uk_article_tag` (`article_id`, `tag_id`),
--   KEY `idx_article` (`article_id`),
--   KEY `idx_tag` (`tag_id`)
-- ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章-标签关联';

-- 建议：后续可根据业务添加外键约束、触发器或定时任务以维护冗余统计字段
CREATE TABLE IF NOT EXISTS `community_article_statistics` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `article_id` BIGINT NOT NULL,
  `views` BIGINT DEFAULT 0 COMMENT '浏览数',
  `likes` BIGINT DEFAULT 0 COMMENT '点赞数',
  `comments` BIGINT DEFAULT 0 COMMENT '评论数',
  `collections` BIGINT DEFAULT 0 COMMENT '收藏数',
  UNIQUE KEY `uk_article_id` (`article_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章统计';
