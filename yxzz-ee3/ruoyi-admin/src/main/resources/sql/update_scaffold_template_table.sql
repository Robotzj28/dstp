-- 更新脚手架模板表，添加源码路径字段
-- 用于支持Git仓库初始化功能

-- 添加源码路径字段
ALTER TABLE scaffold_template ADD COLUMN source_code_path VARCHAR(500) COMMENT '源码解压路径';

-- 添加Git仓库相关字段
ALTER TABLE scaffold_template ADD COLUMN git_repo_url VARCHAR(500) COMMENT 'Git仓库地址';
ALTER TABLE scaffold_template ADD COLUMN git_branch VARCHAR(100) DEFAULT 'main' COMMENT 'Git分支名称';
ALTER TABLE scaffold_template ADD COLUMN git_initialized TINYINT(1) DEFAULT 0 COMMENT '是否已初始化Git仓库';

-- 添加索引
CREATE INDEX idx_scaffold_template_source_code ON scaffold_template(source_code_path);
CREATE INDEX idx_scaffold_template_git_repo ON scaffold_template(git_repo_url);

-- 更新现有数据（如果有的话）
-- UPDATE scaffold_template SET git_initialized = 0 WHERE git_initialized IS NULL;
