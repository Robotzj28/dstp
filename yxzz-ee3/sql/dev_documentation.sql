-- ----------------------------
-- Table structure for dev_documentation
-- 操作说明文档表
-- ----------------------------
DROP TABLE IF EXISTS `dev_documentation`;
CREATE TABLE `dev_documentation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `file_name` varchar(255) NOT NULL COMMENT '文件名',
  `file_path` varchar(500) NOT NULL COMMENT '文件路径',
  `file_url` varchar(500) NOT NULL COMMENT '文件URL',
  `file_size` bigint(20) DEFAULT NULL COMMENT '文件大小(字节)',
  `type` varchar(50) NOT NULL COMMENT '文档类型编码',
  `type_name` varchar(100) NOT NULL COMMENT '文档类型名称',
  `description` varchar(500) DEFAULT NULL COMMENT '文档描述',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_user_id` bigint(20) DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_user_id` bigint(20) DEFAULT NULL COMMENT '更新者ID',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `del_flag` tinyint(4) DEFAULT '0' COMMENT '删除标志(0:正常,1:删除)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作说明文档表';