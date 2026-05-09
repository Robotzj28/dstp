-- 测试Git URL标准化功能
-- 这个SQL文件用于测试Git URL格式标准化功能

-- 1. 测试数据准备
-- 插入不同格式的Git URL测试数据

-- 测试HTTP格式
INSERT INTO project_git_repositories (
    project_id, git_url, package_name, language, version, 
    create_by, create_time, remark, del_flag
) VALUES (
    1, 'http://gitlab.com/group/project.git', 
    'http-project', 'Java', '1.0.0',
    'admin', NOW(), 'HTTP格式Git URL测试', '0'
);

-- 测试HTTPS格式
INSERT INTO project_git_repositories (
    project_id, git_url, package_name, language, version, 
    create_by, create_time, remark, del_flag
) VALUES (
    2, 'https://gitlab.com/group/project.git', 
    'https-project', 'Java', '1.0.0',
    'admin', NOW(), 'HTTPS格式Git URL测试', '0'
);

-- 测试SSH格式
INSERT INTO project_git_repositories (
    project_id, git_url, package_name, language, version, 
    create_by, create_time, remark, del_flag
) VALUES (
    3, 'git@gitlab.com:group/project.git', 
    'ssh-project', 'Java', '1.0.0',
    'admin', NOW(), 'SSH格式Git URL测试', '0'
);

-- 测试SSH协议格式
INSERT INTO project_git_repositories (
    project_id, git_url, package_name, language, version, 
    create_by, create_time, remark, del_flag
) VALUES (
    4, 'ssh://git@gitlab.com/group/project.git', 
    'ssh-protocol-project', 'Java', '1.0.0',
    'admin', NOW(), 'SSH协议格式Git URL测试', '0'
);

-- 测试数字项目ID
INSERT INTO project_git_repositories (
    project_id, git_url, package_name, language, version, 
    create_by, create_time, remark, del_flag
) VALUES (
    5, '12345', 
    'numeric-project', 'Java', '1.0.0',
    'admin', NOW(), '数字项目ID测试', '0'
);

-- 测试不带.git后缀的URL
INSERT INTO project_git_repositories (
    project_id, git_url, package_name, language, version, 
    create_by, create_time, remark, del_flag
) VALUES (
    6, 'https://gitlab.com/group/project', 
    'no-git-suffix-project', 'Java', '1.0.0',
    'admin', NOW(), '不带.git后缀的URL测试', '0'
);

-- 2. 查询测试数据
SELECT 
    id,
    project_id,
    git_url as original_url,
    package_name,
    remark
FROM project_git_repositories 
WHERE remark LIKE '%Git URL测试%'
ORDER BY id;

-- 3. API测试用例

-- 测试Git URL标准化API
-- POST /api/scaffold-templates/normalizeGitUrl

-- 测试用例1: HTTP格式
-- 输入: http://gitlab.com/group/project.git
-- 期望输出: http://gitlab.com/group/project.git

-- 测试用例2: HTTPS格式
-- 输入: https://gitlab.com/group/project.git
-- 期望输出: http://gitlab.com/group/project.git

-- 测试用例3: SSH格式
-- 输入: git@gitlab.com:group/project.git
-- 期望输出: http://gitlab.com/group/project.git

-- 测试用例4: SSH协议格式
-- 输入: ssh://git@gitlab.com/group/project.git
-- 期望输出: http://gitlab.com/group/project.git

-- 测试用例5: 数字项目ID
-- 输入: 12345
-- 期望输出: 12345

-- 测试用例6: 不带.git后缀
-- 输入: https://gitlab.com/group/project
-- 期望输出: http://gitlab.com/group/project.git

-- 测试用例7: 带末尾斜杠
-- 输入: https://gitlab.com/group/project/
-- 期望输出: http://gitlab.com/group/project.git

-- 4. 错误场景测试

-- 测试用例8: 空URL
-- 输入: ""
-- 期望输出: 错误信息

-- 测试用例9: 无效格式
-- 输入: "invalid-url"
-- 期望输出: 错误信息

-- 测试用例10: null值
-- 输入: null
-- 期望输出: 错误信息

-- 5. 批量测试脚本
-- 可以使用以下curl命令进行批量测试

/*
# 测试HTTP格式
curl -X POST "http://localhost:8080/api/scaffold-templates/normalizeGitUrl" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "gitUrl=http://gitlab.com/group/project.git"

# 测试HTTPS格式
curl -X POST "http://localhost:8080/api/scaffold-templates/normalizeGitUrl" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "gitUrl=https://gitlab.com/group/project.git"

# 测试SSH格式
curl -X POST "http://localhost:8080/api/scaffold-templates/normalizeGitUrl" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "gitUrl=git@gitlab.com:group/project.git"

# 测试SSH协议格式
curl -X POST "http://localhost:8080/api/scaffold-templates/normalizeGitUrl" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "gitUrl=ssh://git@gitlab.com/group/project.git"

# 测试数字项目ID
curl -X POST "http://localhost:8080/api/scaffold-templates/normalizeGitUrl" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "gitUrl=12345"

# 测试不带.git后缀
curl -X POST "http://localhost:8080/api/scaffold-templates/normalizeGitUrl" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "gitUrl=https://gitlab.com/group/project"

# 测试带末尾斜杠
curl -X POST "http://localhost:8080/api/scaffold-templates/normalizeGitUrl" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "gitUrl=https://gitlab.com/group/project/"

# 测试空URL
curl -X POST "http://localhost:8080/api/scaffold-templates/normalizeGitUrl" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "gitUrl="

# 测试无效格式
curl -X POST "http://localhost:8080/api/scaffold-templates/normalizeGitUrl" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "gitUrl=invalid-url"
*/

-- 6. 验证结果
-- 检查所有测试用例是否都返回了正确的标准化格式
-- 所有HTTP/HTTPS/SSH格式都应该转换为 http://xxx.git 格式
-- 数字项目ID应该保持不变

-- 7. 性能测试
-- 测试大量URL标准化的性能
-- 测试并发请求的处理能力

-- 8. 清理测试数据
-- DELETE FROM project_git_repositories WHERE remark LIKE '%Git URL测试%';
