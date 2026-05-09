-- ----------------------------
-- 1、意见反馈表
-- ----------------------------
drop table if exists feedback_info;
create table feedback_info (
  id                bigint(20)      not null auto_increment    comment '主键ID',
  user_id           bigint(20)      not null                   comment '反馈用户ID',
  type              varchar(20)     not null                   comment '问题类型（bug/feature/other）',
  title             varchar(200)    not null                   comment '反馈标题',
  content           text            not null                   comment '问题描述',
  attachment_urls   text                                       comment '附件URL列表（JSON格式存储多个图片URL）',
  status            char(1)         default '0'                comment '处理状态（0待处理 1已处理 2已忽略）',
  del_flag          char(1)         default '0'                comment '删除标志（0代表存在 2代表删除）',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  remark            varchar(500)    default null               comment '备注',
  primary key (id),
  key idx_feedback_user_id (user_id),
  key idx_feedback_create_time (create_time)
) engine=innodb auto_increment=1 comment = '意见反馈表';