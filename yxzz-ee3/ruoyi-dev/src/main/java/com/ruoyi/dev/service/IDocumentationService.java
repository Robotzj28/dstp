package com.ruoyi.dev.service;

import java.util.List;
import java.util.Map;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * 操作说明文档服务接口
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
public interface IDocumentationService
{
    /**
     * 查询操作说明文档列表
     * 
     * @param type 文档类型编码（可选）
     * @return 文档列表
     */
    public List<Map<String, Object>> selectDocumentationList(String type);

    /**
     * 获取所有文档类型
     * 
     * @return 文档类型列表
     */
    public List<Map<String, Object>> getDocumentationTypes();

    /**
     * 上传操作说明文档
     * 
     * @param file 文档文件
     * @param description 文档描述（可选）
     * @param type 文档类型（前端传入，后端不校验）
     * @return 操作结果
     */
    public AjaxResult uploadDocumentation(MultipartFile file, String description, String type);

    /**
     * 根据文档ID获取文档详情
     * 
     * @param docId 文档ID
     * @return 文档详情
     */
    public Map<String, Object> getDocumentationById(Long docId);

    /**
     * 根据文档ID删除文档
     * 
     * @param docId 文档ID
     * @return 结果
     */
    public int deleteDocumentationById(Long docId);
    
    /**
     * 更新文档URL
     * 
     * @param docId 文档ID
     * @param fileUrl 文件URL
     * @return 更新结果
     */
    public int updateDocumentationUrl(Long docId, String fileUrl);
}
