-- 测试脚手架模板功能
-- 插入测试数据
INSERT INTO scaffold_template (
    name, description, type, category, tags, version, 
    template_path, relative_path, file_size, file_count,
    creator_id, creator_name, status, is_public, 
    create_time, create_by, del_flag, file_extension, remark
) VALUES (
    'Spring Boot基础模板', 'Spring Boot项目基础模板', 'java', 'web', 'spring,boot,web', '1.0.0',
    '/scaffold/templates/spring_boot_basic.zip', '/templates/spring_boot_basic', 1024000, 50,
    1, 'admin', '1', '1',
    NOW(), 'admin', '0', 'zip', '测试模板'
);

-- 查询测试数据
SELECT * FROM scaffold_template WHERE name = 'Spring Boot基础模板';
