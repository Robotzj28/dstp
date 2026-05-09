package com.ruoyi.dev.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 操作说明文档Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
@Mapper
public interface DocumentationMapper
{
    /**
     * 查询操作说明文档列表
     * 
     * @param type 文档类型编码（可选）
     * @return 文档列表
     */
    public List<Map<String, Object>> selectDocumentationList(@Param("type") String type);

    /**
     * 根据文档ID查询文档详情
     * 
     * @param docId 文档ID
     * @return 文档详情
     */
    public Map<String, Object> selectDocumentationById(@Param("docId") Long docId);

    /**
     * 新增操作说明文档
     * 
     * @param docInfo 文档信息
     * @return 结果
     */
    public int insertDocumentation(Map<String, Object> docInfo);

    /**
     * 更新文档URL
     * 
     * @param params 包含文档ID和URL信息的参数
     * @return 结果
     */
    public int updateDocumentationUrl(Map<String, Object> params);

    /**
     * 删除操作说明文档
     * 
     * @param params 包含文档ID和更新信息的参数
     * @return 结果
     */
    public int deleteDocumentationById(Map<String, Object> params);

    /**
     * 查询已存在的文档类型
     *
     * @return 类型列表
     */
    public List<String> selectDistinctTypes();
}
