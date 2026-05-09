-- 为脚手架模板表添加文件扩展名字段
ALTER TABLE scaffold_template ADD COLUMN file_extension VARCHAR(10) COMMENT '文件扩展名' AFTER del_flag;

-- 更新现有数据的文件扩展名（如果有的话）
-- UPDATE scaffold_template SET file_extension = 'zip' WHERE template_path LIKE '%.zip';
-- UPDATE scaffold_template SET file_extension = 'rar' WHERE template_path LIKE '%.rar';
-- UPDATE scaffold_template SET file_extension = '7z' WHERE template_path LIKE '%.7z';
-- UPDATE scaffold_template SET file_extension = 'tar' WHERE template_path LIKE '%.tar';
-- UPDATE scaffold_template SET file_extension = 'gz' WHERE template_path LIKE '%.gz';
