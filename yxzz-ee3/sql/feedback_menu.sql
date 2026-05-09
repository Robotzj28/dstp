-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
values('意见反馈', '3', '1', 'feedback', 'dev/feedback/index', 1, 0, 'C', '0', '0', 'dev:feedback:list', 'message', 'admin', sysdate(), '意见反馈菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
values('意见反馈查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'dev:feedback:query',       '#', 'admin', sysdate(), '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
values('意见反馈新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'dev:feedback:add',         '#', 'admin', sysdate(), '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
values('意见反馈修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'dev:feedback:edit',        '#', 'admin', sysdate(), '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
values('意见反馈删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'dev:feedback:remove',      '#', 'admin', sysdate(), '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
values('意见反馈导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'dev:feedback:export',      '#', 'admin', sysdate(), '');