-- 测试ZIP文件分析功能
-- 这个SQL文件用于测试上传模板后的目录结构分析功能

-- 插入测试模板数据
INSERT INTO scaffold_template (
    name, description, type, category, tags, version, 
    template_path, relative_path, file_size, file_count,
    creator_id, creator_name, status, is_public, 
    create_time, create_by, del_flag, file_extension, remark
) VALUES (
    'Spring Boot基础模板', 'Spring Boot项目基础模板，包含标准目录结构', 'java', 'web', 'spring,boot,web', '1.0.0',
    'spring_boot_basic_20250127_001.zip', '/templates/spring_boot_basic', 2048000, 25,
    1, 'admin', '1', '1',
    NOW(), 'admin', '0', 'zip', '测试模板，用于验证目录结构分析功能'
);

-- 查询测试数据
SELECT 
    id,
    name,
    description,
    template_path,
    file_extension,
    file_count,
    create_time
FROM scaffold_template 
WHERE name = 'Spring Boot基础模板';

-- 测试目录结构分析API
-- GET /api/scaffold-templates/directoryStructure/{templateId}
-- 其中 templateId 是上面插入记录的ID
