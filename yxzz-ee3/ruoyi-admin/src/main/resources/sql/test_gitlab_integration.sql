-- 测试GitLab集成功能
-- 这个SQL文件用于测试脚手架模板与GitLab的集成功能

-- 1. 插入测试模板数据
INSERT INTO scaffold_template (
    name, description, type, category, tags, version, 
    template_path, source_code_path, relative_path, file_size, file_count,
    creator_id, creator_name, status, is_public, 
    create_time, create_by, del_flag, file_extension, 
    git_repo_url, git_branch, git_initialized, remark
) VALUES (
    'Spring Boot微服务模板', 'Spring Boot微服务项目模板，支持GitLab集成', 'java', 'microservice', 'spring,boot,microservice,gitlab', '2.0.0',
    '2025/01/27/spring_boot_microservice_001.zip', 
    'D:/ruoyi/uploadPath/scaffold/sourcecode/spring_boot_microservice',
    '/templates/spring_boot_microservice', 5120000, 45,
    1, 'admin', '1', '1',
    NOW(), 'admin', '0', 'zip',
    'https://gitlab.com/example/spring-boot-microservice.git', 'main', 1,
    '微服务模板，用于验证GitLab集成功能'
);

-- 2. 插入测试Git仓库数据
INSERT INTO repository (
    id, name, git_url, repo_type, protocol, user_name, 
    create_time_millis, modify_time_millis, workspace_id, 
    create_user, modify_user, group, project_id
) VALUES (
    'repo_001', 'Spring Boot微服务仓库', 'https://gitlab.com/example/spring-boot-microservice.git', 
    0, 0, 'gitlab-user',
    UNIX_TIMESTAMP(NOW()) * 1000, UNIX_TIMESTAMP(NOW()) * 1000, 'workspace_001',
    'admin', 'admin', 'backend', 1
);

-- 3. 插入项目Git仓库关联数据
INSERT INTO project_git_repositories (
    project_id, git_url, package_name, language, version, 
    create_by, create_time, remark, del_flag
) VALUES (
    1, 'https://gitlab.com/example/spring-boot-microservice.git', 
    'spring-boot-microservice', 'Java', '2.0.0',
    'admin', NOW(), '微服务项目Git仓库', '0'
);

-- 4. 查询测试数据
SELECT 
    st.id as template_id,
    st.name as template_name,
    st.source_code_path,
    st.git_repo_url,
    r.id as repository_id,
    r.name as repository_name,
    r.git_url as repository_git_url
FROM scaffold_template st
LEFT JOIN repository r ON st.git_repo_url = r.git_url
WHERE st.name = 'Spring Boot微服务模板';

-- 5. 测试API接口调用示例
-- 推送模板代码到GitLab（完整参数）
-- POST /api/scaffold-templates/pushToGitLab/{templateId}
-- 参数：
-- - templateId: 1 (从上面的查询结果获取)
-- - repositoryId: repo_001
-- - commitMessage: 初始化微服务项目代码
-- - branch: develop

-- 推送模板代码到GitLab（简化参数）
-- POST /api/scaffold-templates/pushToGitLabSimple/{templateId}
-- 参数：
-- - templateId: 1
-- - repositoryId: repo_001

-- 6. 验证GitLab项目状态
-- 在GitLab中检查：
-- - 项目是否存在
-- - 代码是否已推送
-- - 分支是否正确
-- - 提交信息是否正确

-- 7. 清理测试数据（可选）
-- DELETE FROM project_git_repositories WHERE project_id = 1 AND git_url = 'https://gitlab.com/example/spring-boot-microservice.git';
-- DELETE FROM repository WHERE id = 'repo_001';
-- DELETE FROM scaffold_template WHERE name = 'Spring Boot微服务模板';

-- 8. 性能测试数据
-- 插入大型模板测试数据
INSERT INTO scaffold_template (
    name, description, type, category, tags, version, 
    template_path, source_code_path, relative_path, file_size, file_count,
    creator_id, creator_name, status, is_public, 
    create_time, create_by, del_flag, file_extension, 
    git_repo_url, git_branch, git_initialized, remark
) VALUES (
    '大型企业级模板', '包含大量文件的企业级项目模板', 'java', 'enterprise', 'enterprise,large,complex', '1.0.0',
    '2025/01/27/enterprise_template_001.zip', 
    'D:/ruoyi/uploadPath/scaffold/sourcecode/enterprise_template',
    '/templates/enterprise_template', 50000000, 500,
    1, 'admin', '1', '1',
    NOW(), 'admin', '0', 'zip',
    'https://gitlab.com/example/enterprise-template.git', 'main', 1,
    '大型模板，用于测试批量文件处理性能'
);

-- 9. 错误场景测试
-- 测试不存在的模板ID
-- 测试不存在的仓库ID
-- 测试无效的Git仓库URL
-- 测试GitLab连接失败

-- 10. 监控和日志
-- 查看推送操作的日志记录
-- 监控API调用频率
-- 检查错误率和成功率
