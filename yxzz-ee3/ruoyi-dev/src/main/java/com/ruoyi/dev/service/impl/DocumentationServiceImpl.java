package com.ruoyi.dev.service.impl;

import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.mapper.DocumentationMapper;
import com.ruoyi.dev.service.IDocumentationService;
import com.ruoyi.framework.oss.IOssService;
import com.ruoyi.framework.oss.domain.OssUploadResult;
import com.ruoyi.framework.config.ServerConfig;

/**
 * 操作说明文档ServiceImpl
 * 
 * @author ruoyi
 * @date 2024-05-22
 */
@Service
public class DocumentationServiceImpl implements IDocumentationService
{
    private static final Logger logger = LoggerFactory.getLogger(DocumentationServiceImpl.class);

    @Autowired
    private DocumentationMapper documentationMapper;
    
    @Autowired
    private IOssService ossService;

    @Autowired
    private ServerConfig serverConfig;

    /**
     * 查询操作说明文档列表
     */
    @Override
    public List<Map<String, Object>> selectDocumentationList(String type)
    {
        String normalizedType = normalizeType(type);
        return documentationMapper.selectDocumentationList(normalizedType);
    }

    /**
     * 获取所有文档类型
     */
    @Override
    public List<Map<String, Object>> getDocumentationTypes()
    {
        List<Map<String, Object>> typesList = new ArrayList<>();
        List<String> typeValues = documentationMapper.selectDistinctTypes();
        for (String type : typeValues) {
            Map<String, Object> typeMap = new HashMap<>();
            typeMap.put("type", type);
            typeMap.put("code", type);
            typeMap.put("name", type);
            typeMap.put("value", type);
            typesList.add(typeMap);
        }
        return typesList;
    }

    /**
     * 上传操作说明文档
     */
    @Override
    @Transactional
    public AjaxResult uploadDocumentation(MultipartFile file, String description, String type)
    {
        try {
            String fileName = file.getOriginalFilename();
            // 按前端传入的类型直接存储与返回，不做校验或转换；为空则存空字符串避免DB非空约束
            String normalizedType = (type != null) ? type : "";

            // 首先上传文件到OSS，不传入docId（因为docId还未生成）
            OssUploadResult ossResult = ossService.upload(file);
            String uploadId = ossResult.getObjectName(); // 对于异步上传，这是uploadId
            // 对于大文件，这里返回的url可能为空；同步上传直接返回OSS永久公网直链
            String fileUrl;
            if (ossResult.getId() != null) {
                fileUrl = ossResult.getUrl();
            } else {
                fileUrl = ""; // 异步上传稍后由回调更新为OSS直链
            }
            // 检查是否是异步上传（大文件）
            boolean isAsyncUpload = StringUtils.isEmpty(fileUrl) && uploadId != null && uploadId.length() > 30; // UUID格式的uploadId通常较长
            
            // 获取当前用户信息
            String loginName = SecurityUtils.getUsername();
            Long userId = SecurityUtils.getUserId();
            
            // 保存文档信息到数据库
            Map<String, Object> docInfo = new HashMap<>();
            docInfo.put("fileName", fileName);
            docInfo.put("filePath", uploadId); // 保存uploadId作为filePath
            docInfo.put("fileUrl", fileUrl);
            docInfo.put("fileSize", ossResult.getSize()); // 使用OSS返回的文件大小
            docInfo.put("type", normalizedType);
            docInfo.put("typeName", normalizedType);
            docInfo.put("description", description);
            docInfo.put("createBy", loginName);
            docInfo.put("createUserId", userId);
            docInfo.put("createTime", new Date());
            docInfo.put("updateBy", loginName);
            docInfo.put("updateUserId", userId);
            docInfo.put("updateTime", new Date());
            docInfo.put("delFlag", 0);
            docInfo.put("ossId", ossResult.getId()); // 保存OSS文件ID，便于后续管理
            
            // 插入数据库获取文档ID
            documentationMapper.insertDocumentation(docInfo);
            // 安全地将id转换为Long，处理可能的BigInteger类型
            Object idObj = docInfo.get("id");
            Long docId = null;
            if (idObj instanceof BigInteger) {
                docId = ((BigInteger) idObj).longValue();
            } else if (idObj instanceof Long) {
                docId = (Long) idObj;
            } else if (idObj instanceof Number) {
                docId = ((Number) idObj).longValue();
            }
            
            // 如果是异步上传（大文件），需要建立uploadId和docId的映射关系
            if (isAsyncUpload && docId != null) {
                logger.info("异步上传文档创建成功: uploadId={}, docId={}", uploadId, docId);
                try {
                    // 直接调用IOssService接口中的方法建立映射关系
                    ossService.setUploadIdToDocIdMapping(uploadId, docId);
                    logger.info("成功建立uploadId与docId的映射关系: uploadId={}, docId={}", uploadId, docId);
                    // 额外建立 uploadId 与更新者信息的映射关系，便于异步更新准确归属
                    ossService.setUploadIdToUserMapping(uploadId, loginName, userId);
                    logger.info("成功建立uploadId与用户的映射关系: uploadId={}, updateBy={}, updateUserId={}", uploadId, loginName, userId);
                } catch (Exception e) {
                    logger.error("建立uploadId与docId的映射关系失败: uploadId={}, docId={}", uploadId, docId, e);
                }
            }

            AjaxResult ajaxResult = AjaxResult.success("文档上传成功");
            ajaxResult.put("docId", docId);
            ajaxResult.put("type", normalizedType);
            ajaxResult.put("fileUrl", fileUrl); // 返回应用预览地址（绝对），支持图片预览与非图片下载
            ajaxResult.put("ossId", ossResult.getId());
            // 如果是异步上传，添加uploadId和标记
            if (isAsyncUpload) {
                ajaxResult.put("uploadId", uploadId);
                ajaxResult.put("isAsyncUpload", true);
                ajaxResult.put("docId", docId); // 传递docId给前端，用于轮询时使用
            }
            
            // 针对图片与视频(mp4)类型，返回永久预览链接
            String contentType = ossResult.getContentType();
            boolean isPermanentPreviewType = StringUtils.isNotEmpty(contentType)
                    && (contentType.toLowerCase().startsWith("image/")
                        || "video/mp4".equalsIgnoreCase(contentType)
                        || "video/webm".equalsIgnoreCase(contentType));
            String previewUrl = "";
            if (StringUtils.isNotEmpty(fileUrl) && isPermanentPreviewType) {
                // 由于上传时已设置公共读ACL，此URL为可长期访问的直链
                previewUrl = fileUrl;
            }
            ajaxResult.put("previewUrl", previewUrl);
            ajaxResult.put("isPermanentPreview", StringUtils.isNotEmpty(previewUrl));
            
            return ajaxResult;
        }
        catch (Exception e) {
            logger.error("上传文档失败: {}", e.getMessage(), e);
            return AjaxResult.error("上传文档失败: " + e.getMessage());
        }
    }

    /**
     * 根据文档ID获取文档详情
     */
    @Override
    public Map<String, Object> getDocumentationById(Long docId)
    {
        if (docId == null) {
            return null;
        }
        return documentationMapper.selectDocumentationById(docId);
    }

    /**
     * 更新文档URL
     * 
     * @param docId 文档ID
     * @param fileUrl 文件URL
     * @return 更新结果
     */
    @Override
    @Transactional
    public int updateDocumentationUrl(Long docId, String fileUrl)
    {
        if (docId == null || StringUtils.isEmpty(fileUrl)) {
            return 0;
        }
        try {
            // 若传入的是应用内相对预览路径，尽量转为绝对地址
            if (fileUrl.startsWith("/")) {
                fileUrl = buildAbsoluteUrlSafe(fileUrl);
            }
            // 创建参数映射
            Map<String, Object> params = new HashMap<>();
            params.put("docId", docId);
            params.put("fileUrl", fileUrl);
            params.put("updateTime", new Date());
            
            // 尝试获取用户信息，但不强制要求，确保在异步线程中也能正常工作
            try {
                String loginName = SecurityUtils.getUsername();
                Long userId = SecurityUtils.getUserId();
                params.put("updateBy", loginName);
                params.put("updateUserId", userId);
                logger.debug("成功获取用户信息，使用用户: {} 更新文档URL", loginName);
            } catch (Exception e) {
                // 在异步线程中可能无法获取用户信息，使用默认值
                params.put("updateBy", "system");
                params.put("updateUserId", 0L);
                // 降低日志噪音：不打印异常堆栈
                logger.info("无法获取用户信息，使用系统默认值更新文档URL");
            }
            
            return documentationMapper.updateDocumentationUrl(params);
        } catch (Exception e) {
            logger.error("更新文档URL失败: {}", e.getMessage(), e);
            // 不抛出异常，确保即使出现问题也能返回更新结果
            return 0;
        }
    }

    // 新增重载：允许外部传入更新者信息，用于异步上传精准归属
    @Transactional
    public int updateDocumentationUrl(Long docId, String fileUrl, String updateBy, Long updateUserId)
    {
        if (docId == null || StringUtils.isEmpty(fileUrl)) {
            return 0;
        }
        try {
            // 若传入的是应用内相对预览路径，尽量转为绝对地址
            if (fileUrl.startsWith("/")) {
                fileUrl = buildAbsoluteUrlSafe(fileUrl);
            }
            Map<String, Object> params = new HashMap<>();
            params.put("docId", docId);
            params.put("fileUrl", fileUrl);
            params.put("updateTime", new Date());
            // 直接使用传入的更新者信息
            params.put("updateBy", updateBy != null ? updateBy : "system");
            params.put("updateUserId", updateUserId != null ? updateUserId : 0L);
            return documentationMapper.updateDocumentationUrl(params);
        } catch (Exception e) {
            logger.error("更新文档URL(带用户)失败: {}", e.getMessage(), e);
            return 0;
        }
    }

    @Override
    @Transactional
    public int deleteDocumentationById(Long docId)
    {
        if (docId == null) {
            return 0;
        }
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("docId", docId);
            params.put("updateTime", new Date());
            try {
                String loginName = SecurityUtils.getUsername();
                Long userId = SecurityUtils.getUserId();
                params.put("updateBy", loginName);
                params.put("updateUserId", userId);
            } catch (Exception e) {
                params.put("updateBy", "system");
                params.put("updateUserId", 0L);
                logger.info("无法获取用户信息，使用系统默认值删除文档");
            }
            return documentationMapper.deleteDocumentationById(params);
        } catch (Exception e) {
            logger.error("删除文档失败: {}", e.getMessage(), e);
            return 0;
        }
    }

    private String getFileExtension(String fileName) {
        if (fileName == null || fileName.lastIndexOf('.') < 0) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
    }

    private boolean isSupportedFileFormat(String fileExtension) {
        String[] allowedExtensions = getAllowedExtensions();
        for (String ext : allowedExtensions) {
            if (ext.equalsIgnoreCase(fileExtension)) {
                return true;
            }
        }
        return false;
    }

    private String determineDocumentationType(String fileExtension) {
        // 简化：直接用扩展名作为类型
        return fileExtension;
    }

    private String[] getAllowedExtensions() {
        return new String[] { "pdf", "doc", "docx", "xls", "xlsx", "ppt", "pptx", "txt", "png", "jpg", "jpeg", "gif" };
    }

    private String normalizeType(String typeCode) {
        if (typeCode == null) return "";
        return typeCode.trim();
    }

    private String buildAbsoluteUrlSafe(String path) {
        try {
            String base = serverConfig.getUrl();
            if (StringUtils.isNotEmpty(base)) {
                return base + path;
            }
        } catch (Exception e) {
            logger.info("获取ServerConfig基础URL失败，使用相对路径: {}", e.getMessage());
        }
        return path;
    }
}
