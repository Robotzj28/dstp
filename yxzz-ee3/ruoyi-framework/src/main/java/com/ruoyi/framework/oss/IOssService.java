package com.ruoyi.framework.oss;

import java.io.OutputStream;
import java.util.Map;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.framework.oss.domain.OssObjectInfo;
import com.ruoyi.framework.oss.domain.OssUploadResult;

/**
 * OSS 存储服务接口
 */
public interface IOssService
{
    /**
     * 上传文件到 OSS
     *
     * @param file 上传的文件
     * @return 上传结果
     */
    OssUploadResult upload(MultipartFile file);

    /**
     * 获取对象元信息
     *
     * @param objectName 对象名称
     * @return 对象信息
     */
    OssObjectInfo getObjectInfo(String objectName);

    /**
     * 下载对象内容
     *
     * @param objectName 对象名称
     * @param outputStream 输出流
     */
    void download(String objectName, OutputStream outputStream);

    /**
     * 生成预览地址（可能返回自定义域名直链或带过期时间的签名链接，取决于配置）
     *
     * @param objectName 对象名称
     * @return 预览地址
     */
    String generatePreviewUrl(String objectName);
    
    /**
     * 生成带签名的预览地址（总是返回签名URL，忽略自定义域名配置）
     *
     * @param objectName 对象名称
     * @return 带签名的预览地址
     */
    String generateSignedPreviewUrl(String objectName);
    
    /**
     * 根据文件ID获取对象信息
     *
     * @param id 文件ID
     * @return 对象信息
     */
    OssObjectInfo getObjectInfoById(Long id);
    
    /**
     * 查询上传状态
     * @param uploadId 上传任务ID
     * @return 上传状态信息
     */
    Map<String, Object> getUploadStatus(String uploadId);
    
    /**
     * 设置上传任务ID与文档ID的映射关系
     * @param uploadId 上传任务ID
     * @param docId 文档ID
     */
    void setUploadIdToDocIdMapping(String uploadId, Long docId);
    
    /**
     * 设置上传任务ID与更新者的映射关系
     * @param uploadId 上传任务ID
     * @param updateBy 更新者用户名
     * @param updateUserId 更新者用户ID
     */
    void setUploadIdToUserMapping(String uploadId, String updateBy, Long updateUserId);
    
    /**
     * 修复对象为图片内联预览（将 Content-Disposition 设为 inline）
     * @param objectName OSS 对象名
     * @return 是否执行了修复（true 表示已替换元数据）
     */
    boolean repairImageInline(String objectName);

    /**
     * 通过文件ID修复对象为图片内联预览
     * @param id 文件ID
     * @return 是否执行了修复（true 表示已替换元数据）
     */
    boolean repairImageInlineById(Long id);
    
}

