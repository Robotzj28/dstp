-- ----------------------------
-- 操作说明文档菜单 SQL
-- ----------------------------
-- 操作说明文档菜单
insert into sys_menu values('2050', '操作说明文档', '3', '4', 'documentation', 'dev/documentation/index', '', '', 1, 0, 'C', '0', '0', 'dev:documentation:list', 'documentation', 'admin', sysdate(), '', null, '操作说明文档菜单');

-- 操作说明文档按钮权限
insert into sys_menu values('2051', '文档查询', '2050', '1', '', '', '', '', 1, 0, 'F', '0', '0', 'dev:documentation:query', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2052', '文档上传', '2050', '2', '', '', '', '', 1, 0, 'F', '0', '0', 'dev:documentation:upload', '#', 'admin', sysdate(), '', null, '');
insert into sys_menu values('2053', '文档删除', '2050', '3', '', '', '', '', 1, 0, 'F', '0', '0', 'dev:documentation:remove', '#', 'admin', sysdate(), '', null, '');