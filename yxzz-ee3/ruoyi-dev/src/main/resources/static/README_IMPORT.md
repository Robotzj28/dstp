# 项目工作项导入功能说明

## 导入模板

系统提供两种导入模板：
1. 标准导入模板：通过 `/project/workitem/importTemplate` 接口获取
2. 易服务迁移模板：通过 `/project/workitem/customImportTemplate` 接口获取，位于 `src/main/resources/static/易服务迁移.xlsx`

## 导入方法

### 标准导入
使用标准导入模板的数据，通过 `/project/workitem/importData/{applicationId}` 接口导入，其中 `{applicationId}` 为立项申请ID。

### 自定义格式导入（易服务迁移）
使用易服务迁移模板的数据，通过 `/project/workitem/importCustomData/{applicationId}` 接口导入，其中 `{applicationId}` 为立项申请ID。

## 易服务迁移模板格式说明

易服务迁移模板的数据从第6行开始读取，各列对应关系如下：
- B列：类别
- C列：模块
- D列：功能类别
- E列：功能描述
- H-K列：数量（工作量），取第一个非空值
- L列：备注

## 注意事项

1. 导入时会先删除该立项申请ID下的所有工作项，再导入新数据
2. 导入时会自动设置序号（itemNo）
3. 导入时会自动设置创建者信息
4. 导入时会自动跳过空行
5. 导入时会处理合并行或合并列的情况 