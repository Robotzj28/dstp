-- 测试Git集成功能
-- 这个SQL文件用于测试脚手架模板的Git集成功能

-- 插入测试模板数据（包含源码路径）
INSERT INTO scaffold_template (
    name, description, type, category, tags, version, 
    template_path, source_code_path, relative_path, file_size, file_count,
    creator_id, creator_name, status, is_public, 
    create_time, create_by, del_flag, file_extension, 
    git_repo_url, git_branch, git_initialized, remark
) VALUES (
    'Spring Boot基础模板', 'Spring Boot项目基础模板，支持Git集成', 'java', 'web', 'spring,boot,web,git', '1.0.0',
    '2025/01/27/spring_boot_template_001.zip', 
    'D:/ruoyi/uploadPath/scaffold/sourcecode/spring_boot_template',
    '/templates/spring_boot_template', 2048000, 25,
    1, 'admin', '1', '1',
    NOW(), 'admin', '0', 'zip',
    'https://github.com/example/spring-boot-template.git', 'main', 1,
    '测试模板，用于验证Git集成功能'
);

-- 查询测试数据
SELECT 
    id,
    name,
    description,
    template_path,
    source_code_path,
    git_repo_url,
    git_branch,
    git_initialized,
    create_time
FROM scaffold_template 
WHERE name = 'Spring Boot基础模板';

-- 测试API接口
-- 1. 上传模板: POST /api/scaffold-templates/upload
-- 2. 初始化Git: POST /api/scaffold-templates/initializeGit/{templateId}
-- 3. 获取目录结构: GET /api/scaffold-templates/directoryStructure/{templateId}

-- 验证Git仓库状态
-- 在源码目录执行: git status
-- 查看远程仓库: git remote -v
-- 查看分支: git branch -a
