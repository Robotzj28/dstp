-- 社区问答（QA）模块建表脚本（MySQL 8+）

-- 问题表
CREATE TABLE IF NOT EXISTS `qa_question` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `asker_id` BIGINT NOT NULL COMMENT '提问者用户ID（关联 sys_user.user_id）',
  `title` VARCHAR(255) NOT NULL COMMENT '问题标题',
  `description` TEXT NULL COMMENT '问题描述',
  `domain` VARCHAR(32) NULL COMMENT '领域：frontend/backend/design/career/management',
  `reward` INT DEFAULT 0 COMMENT '悬赏积分',
  `status` VARCHAR(16) NOT NULL DEFAULT 'pending' COMMENT '状态：pending/answered/closed',
  `is_hot` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否热门',
  `view_count` BIGINT NOT NULL DEFAULT 0 COMMENT '浏览数',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` CHAR(1) NOT NULL DEFAULT '0' COMMENT '删除标记',
  KEY `idx_asker` (`asker_id`),
  KEY `idx_status` (`status`),
  KEY `idx_domain` (`domain`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问答-问题';

-- 问题标签（多对多，使用标签名直存）
CREATE TABLE IF NOT EXISTS `qa_question_tag` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `question_id` BIGINT NOT NULL,
  `tag_name` VARCHAR(64) NOT NULL,
  UNIQUE KEY `uk_q_tag` (`question_id`, `tag_name`),
  KEY `idx_qid` (`question_id`),
  KEY `idx_tag` (`tag_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问答-问题标签';

-- 问题关注（用户-问题唯一）
CREATE TABLE IF NOT EXISTS `qa_question_follow` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `question_id` BIGINT NOT NULL,
  `user_id` BIGINT NOT NULL,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY `uk_q_follow` (`question_id`, `user_id`),
  KEY `idx_qid` (`question_id`),
  KEY `idx_user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问答-问题关注';

-- 回答表
CREATE TABLE IF NOT EXISTS `qa_answer` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `question_id` BIGINT NOT NULL,
  `user_id` BIGINT NOT NULL,
  `content` MEDIUMTEXT NOT NULL,
  `upvotes` INT NOT NULL DEFAULT 0,
  `downvotes` INT NOT NULL DEFAULT 0,
  `is_best` TINYINT(1) NOT NULL DEFAULT 0,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `del_flag` CHAR(1) NOT NULL DEFAULT '0',
  KEY `idx_qid` (`question_id`),
  KEY `idx_user` (`user_id`),
  KEY `idx_best` (`is_best`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问答-回答';

-- 问题图片
CREATE TABLE IF NOT EXISTS `qa_question_image` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `question_id` BIGINT NOT NULL,
  `url` VARCHAR(255) NOT NULL,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  KEY `idx_qid` (`question_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问答-问题图片';

-- 回答图片
CREATE TABLE IF NOT EXISTS `qa_answer_image` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `answer_id` BIGINT NOT NULL,
  `url` VARCHAR(255) NOT NULL,
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  KEY `idx_aid` (`answer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问答-回答图片';
