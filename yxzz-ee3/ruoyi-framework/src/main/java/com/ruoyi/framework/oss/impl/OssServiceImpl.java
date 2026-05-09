package com.ruoyi.framework.oss.impl;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.FilterInputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.time.Duration;
import java.util.Date;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ApplicationContext;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.utils.file.FileUtils;
import com.aliyun.oss.ClientException;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSException;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.OSSObject;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.CannedAccessControlList;
import com.ruoyi.common.domain.PubFiles;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.service.IPubFilesService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.framework.config.properties.OssProperties;
import com.ruoyi.framework.oss.IOssService;
import com.ruoyi.framework.oss.domain.OssObjectInfo;
import com.ruoyi.framework.oss.domain.OssUploadResult;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;


/**
 * 阿里云 OSS 服务实现
 */

@Service
@ConditionalOnProperty(prefix = "aliyun.oss", name = "enabled", havingValue = "true")
public class OssServiceImpl implements IOssService
{
    @Autowired
    private IPubFilesService pubFilesService;
    
    @Autowired
    @Qualifier("uploadThreadPoolTaskExecutor")
    private ThreadPoolTaskExecutor uploadThreadPoolTaskExecutor;
    
    @Autowired
    private ApplicationContext applicationContext;
    
    private static final Logger log = LoggerFactory.getLogger(OssServiceImpl.class);

    private static final int STREAM_BUFFER_SIZE = 8192;

    private final OSS ossClient;
    private final OssProperties properties;

    public OssServiceImpl(OSS ossClient, OssProperties properties)
    {
        this.ossClient = ossClient;
        this.properties = properties;
    }

    @Override
    public OssUploadResult upload(MultipartFile file)
    {
        if (file == null || file.isEmpty())
        {
            throw new ServiceException("上传文件不能为空");
        }
        
        // 为所有文件生成上传任务ID，支持真实进度跟踪
        String uploadId = UUID.randomUUID().toString();
        // 初始化上传状态，进度为0
        uploadStatusMap.put(uploadId, new UploadStatus(UploadStatus.Status.PROCESSING, 0));
        
        // 对于大文件（>100MB）使用异步上传，避免阻塞主线程
        if (file.getSize() > 100 * 1024 * 1024) {    
            // 异步启动上传任务，不阻塞主线程
            CompletableFuture.runAsync(() -> {
                try {
                    // 执行带真实进度跟踪的上传
                    OssUploadResult result = doUploadWithProgress(file, uploadId);
                    // 更新上传状态为成功，进度设为100%
                    uploadStatusMap.put(uploadId, new UploadStatus(UploadStatus.Status.SUCCESS, 100, result));
                    
                    // 上传完成后立即自动更新文档URL（如果存在映射关系）
                    if (result != null && result.getUrl() != null) {
                        boolean urlUpdated = autoVerifyAndUpdateDocUrl(uploadId, result.getUrl());
                        if (urlUpdated) {
                            urlAutoUpdatedMap.put(uploadId, true);
                            log.info("异步上传完成后自动更新文档URL成功: uploadId={}", uploadId);
                        }
                    }
                } catch (Exception e) {
                    log.error("异步上传文件失败", e);
                    // 更新上传状态为失败
                    uploadStatusMap.put(uploadId, new UploadStatus(UploadStatus.Status.FAILED, 0, e.getMessage()));
                }
            }, uploadThreadPoolTaskExecutor);
            
            // 立即返回上传任务ID，前端可以通过此ID轮询上传状态
            return new OssUploadResult(null, uploadId, "", file.getOriginalFilename(), file.getSize(), file.getContentType());
        }
        
        // 小文件使用同步上传，也支持真实进度跟踪
        try {
            // 执行带真实进度跟踪的上传
            OssUploadResult result = doUploadWithProgress(file, uploadId);
            // 更新上传状态为成功，进度设为100%
            uploadStatusMap.put(uploadId, new UploadStatus(UploadStatus.Status.SUCCESS, 100, result));
            
            // 同步上传完成后立即自动更新文档URL（如果存在映射关系）
            if (result != null && result.getUrl() != null) {
                boolean urlUpdated = autoVerifyAndUpdateDocUrl(uploadId, result.getUrl());
                if (urlUpdated) {
                    urlAutoUpdatedMap.put(uploadId, true);
                    log.info("同步上传完成后自动更新文档URL成功: uploadId={}", uploadId);
                }
            }
            
            return result;
        } catch (Exception e) {
            log.error("同步上传文件失败", e);
            uploadStatusMap.put(uploadId, new UploadStatus(UploadStatus.Status.FAILED, 0, e.getMessage()));
            throw e;
        }
    }
    
    /**
     * 带真实进度跟踪的文件上传方法
     * @param file 上传文件
     * @param uploadId 上传任务ID
     * @return 上传结果
     */
    private OssUploadResult doUploadWithProgress(MultipartFile file, String uploadId) {
        ensureBucketConfigured();
        String objectName = buildObjectName(file);
        ObjectMetadata metadata = null;
        try {
            metadata = buildObjectMetadata(file);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }

        try (InputStream inputStream = file.getInputStream();
             // 使用CountingInputStream包装原始输入流，实现真实的实时进度跟踪
             CountingInputStream countingInputStream = new CountingInputStream(inputStream, uploadId, file.getSize())) {
            
            PutObjectRequest request = new PutObjectRequest(properties.getBucketName(), objectName, countingInputStream, metadata);
            ossClient.putObject(request);
            ossClient.setObjectAcl(properties.getBucketName(), objectName, CannedAccessControlList.PublicRead);
        }
        catch (IOException e)
        {
            log.error("读取上传文件失败，objectName={}", objectName, e);
            throw new ServiceException("读取上传文件失败").setDetailMessage(e.getMessage());
        }
        catch (OSSException | ClientException e)
        {
            log.error("上传文件到 OSS 失败，objectName={}", objectName, e);
            throw new ServiceException("上传文件到 OSS 失败").setDetailMessage(e.getMessage());
        }

        String url = buildAccessUrl(objectName);
        String originalFilename = file.getOriginalFilename();
        
        // 创建并保存PubFiles实体
        PubFiles pubFiles = new PubFiles();
        pubFiles.setFileName(originalFilename);
        // 确保文件大小不为0
        long fileSize = file.getSize();
        if (fileSize <= 0 && metadata.getContentLength() > 0) {
            fileSize = metadata.getContentLength();
            log.debug("使用metadata中的文件大小: {}", fileSize);
        }
        pubFiles.setFileSize(fileSize);
        pubFiles.setFileUrl(url);
        pubFiles.setFileType(metadata.getContentType());
        pubFiles.setUploadedAt(new Date());
        // 注意：uploadedBy字段需要从SecurityContext或用户上下文中获取，这里暂时设为null
        pubFiles.setUploadedBy(null);
        
        // 保存文件信息到数据库
        pubFilesService.save(pubFiles);
        
        return new OssUploadResult(pubFiles.getId(), objectName, url, originalFilename, file.getSize(), metadata.getContentType());
    }
    
    /**
     * 计数输入流，用于真实实时跟踪上传进度
     * 通过监控实际读取的字节数来准确反映上传进度
     */
    private class CountingInputStream extends FilterInputStream {
        private final String uploadId;
        private final long totalBytes;
        private long bytesRead = 0;
        private long lastProgressUpdate = 0;
        private final long updateThreshold; // 仅在读取超过一定字节数时才更新进度
        
        public CountingInputStream(InputStream in, String uploadId, long totalBytes) {
            super(in);
            this.uploadId = uploadId;
            // 防御性编程：确保totalBytes不为0
            this.totalBytes = totalBytes <= 0 ? 1 : totalBytes;
            // 设置更新阈值为总大小的1%，避免过于频繁的更新
            this.updateThreshold = Math.max(1024 * 1024, this.totalBytes / 100);
            log.debug("初始化CountingInputStream: uploadId={}, totalBytes={}, updateThreshold={}", 
                      uploadId, this.totalBytes, updateThreshold);
        }
        
        @Override
        public int read() throws IOException {
            int result = super.read();
            if (result != -1) {
                bytesRead++;
                updateProgress();
            }
            return result;
        }
        
        @Override
        public int read(byte[] b, int off, int len) throws IOException {
            int result = super.read(b, off, len);
            if (result != -1) {
                bytesRead += result;
                updateProgress();
            }
            return result;
        }
        
        @Override
        public long skip(long n) throws IOException {
            long result = super.skip(n);
            bytesRead += result;
            updateProgress();
            return result;
        }
        
        private void updateProgress() {
            // 只有当读取的字节数超过更新阈值时才更新进度，避免过于频繁的更新
            if (bytesRead - lastProgressUpdate >= updateThreshold) {
                lastProgressUpdate = bytesRead;
                int progress = calculateProgress();
                
                // 获取当前状态
                UploadStatus currentStatus = uploadStatusMap.get(uploadId);
                if (currentStatus != null && currentStatus.getStatus() == UploadStatus.Status.PROCESSING) {
                    // 更新进度
                    uploadStatusMap.put(uploadId, new UploadStatus(
                            UploadStatus.Status.PROCESSING, 
                            progress, 
                            currentStatus.getResult(), 
                            currentStatus.getErrorMessage()
                    ));
                    log.debug("更新上传进度: uploadId={}, bytesRead={}, totalBytes={}, progress={}%",
                              uploadId, bytesRead, totalBytes, progress);
                }
            }
        }
        
        public int calculateProgress() {
            // 即使totalBytes为0，也能计算出合理的进度
            // 使用Math.max确保分母不为0
            int progress = (int) (bytesRead * 100.0 / Math.max(1, totalBytes));
            // 计算上传进度百分比，确保不超过99%（最终完成时在upload方法中设置为100%）
            return Math.min(progress, 99);
        }
    }
    
    /**
     * 上传状态内部类
     */
    private static class UploadStatus {
        public enum Status {
            PROCESSING, SUCCESS, FAILED
        }
        
        private final Status status;
        private final int progress;
        private final OssUploadResult result;
        private final String errorMessage;
        
        public UploadStatus(Status status, int progress) {
            this(status, progress, null, null);
        }
        
        public UploadStatus(Status status, int progress, OssUploadResult result) {
            this(status, progress, result, null);
        }
        
        public UploadStatus(Status status, int progress, String errorMessage) {
            this(status, progress, null, errorMessage);
        }
        
        public UploadStatus(Status status, int progress, OssUploadResult result, String errorMessage) {
            this.status = status;
            this.progress = progress;
            this.result = result;
            this.errorMessage = errorMessage;
        }
        
        public Status getStatus() {
            return status;
        }
        
        public int getProgress() {
            return progress;
        }
        
        public OssUploadResult getResult() {
            return result;
        }
        
        public String getErrorMessage() {
            return errorMessage;
        }
    }
    
    // 用于存储上传状态的Map（生产环境建议使用Redis）
    private final Map<String, UploadStatus> uploadStatusMap = new ConcurrentHashMap<>();
    
    // 用于存储uploadId到docId的映射关系
    private final Map<String, Long> uploadIdToDocIdMap = new ConcurrentHashMap<>();
    
    // 用于标记URL是否已自动更新
    private final Map<String, Boolean> urlAutoUpdatedMap = new ConcurrentHashMap<>();
    
    // 用于存储uploadId到更新者信息的映射关系
    private final Map<String, String> uploadIdToUpdateByMap = new ConcurrentHashMap<>();
    private final Map<String, Long> uploadIdToUpdateUserIdMap = new ConcurrentHashMap<>();
    
    /**
     * 验证文件是否真实存在于OSS
     * @param objectName OSS对象名称
     * @return 文件是否存在
     */
    private boolean verifyFileExists(String objectName) {
        try {
            // 调用OSS API验证文件是否存在
            return ossClient.doesObjectExist(properties.getBucketName(), objectName);
        } catch (Exception e) {
            log.error("验证文件存在性失败，objectName={}", objectName, e);
            return false;
        }
    }
    
    /**
     * 查询上传状态
     * @param uploadId 上传任务ID
     * @return 上传状态信息
     */
    public Map<String, Object> getUploadStatus(String uploadId) {
        UploadStatus status = uploadStatusMap.get(uploadId);
        if (status == null) {
            throw new ServiceException("找不到上传任务：" + uploadId);
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("uploadId", uploadId);
        result.put("status", status.getStatus().name());
        result.put("progress", status.getProgress());
        
        if (status.getStatus() == UploadStatus.Status.SUCCESS && status.getResult() != null) {
            result.put("result", status.getResult());
            
            // 自动更新文档URL（仅当未更新过时）
            if (!Boolean.TRUE.equals(urlAutoUpdatedMap.get(uploadId))) {
                boolean urlUpdated = autoVerifyAndUpdateDocUrl(uploadId, status.getResult().getUrl());
                result.put("urlAutoUpdated", urlUpdated);
                if (urlUpdated) {
                    urlAutoUpdatedMap.put(uploadId, true);
                }
            } else {
                result.put("urlAutoUpdated", true);
            }
        } else if (status.getStatus() == UploadStatus.Status.FAILED) {
            result.put("errorMessage", status.getErrorMessage());
        }
        
        return result;
    }
    
    /**
     * 设置上传任务ID与文档ID的映射关系
     * @param uploadId 上传任务ID
     * @param docId 文档ID
     */
    public void setUploadIdToDocIdMapping(String uploadId, Long docId) {
        if (uploadId != null && docId != null) {
            uploadIdToDocIdMap.put(uploadId, docId);
            log.info("建立上传任务与文档的映射关系: uploadId={}, docId={}", uploadId, docId);
        }
    }
    
    public void setUploadIdToUserMapping(String uploadId, String updateBy, Long updateUserId) {
        if (uploadId != null) {
            if (updateBy != null) {
                uploadIdToUpdateByMap.put(uploadId, updateBy);
            }
            if (updateUserId != null) {
                uploadIdToUpdateUserIdMap.put(uploadId, updateUserId);
            }
            log.info("建立上传任务与更新者的映射关系: uploadId={}, updateBy={}, updateUserId={}", uploadId, updateBy, updateUserId);
        }
    }
    
    /**
     * 自动验证并更新文档URL
     * @param uploadId 上传任务ID
     * @param fileUrl 文件URL
     * @return 是否成功更新URL
     */
    private boolean autoVerifyAndUpdateDocUrl(String uploadId, String fileUrl) {
        try {
            Long docId = uploadIdToDocIdMap.get(uploadId);
            if (docId == null) {
                log.debug("未找到上传任务对应的文档ID: uploadId={}", uploadId);
                return false;
            }
    
            String objectName = buildObjectNameFromUrl(fileUrl);
            if (StringUtils.isEmpty(objectName) || !verifyFileExists(objectName)) {
                log.warn("验证OSS文件不存在: objectName={}", objectName);
                return false;
            }
    
            try {
                if (applicationContext == null) {
                    log.error("ApplicationContext为null，无法更新文档URL");
                    return false;
                }
                Object documentationService = applicationContext.getBean("documentationServiceImpl");
                if (documentationService == null) {
                    log.error("无法获取DocumentationService，无法更新文档URL");
                    return false;
                }
    
                // 生成可公网访问的 OSS 直链（自定义域名或bucket.endpoint直链）
                String publicUrl = buildAccessUrl(objectName);
    
                String updateBy = uploadIdToUpdateByMap.get(uploadId);
                Long updateUserId = uploadIdToUpdateUserIdMap.get(uploadId);
                boolean success = false;
                try {
                    if (updateBy != null && updateUserId != null) {
                        java.lang.reflect.Method methodWithUser = documentationService.getClass()
                            .getMethod("updateDocumentationUrl", Long.class, String.class, String.class, Long.class);
                        Object result = methodWithUser.invoke(documentationService, docId, publicUrl, updateBy, updateUserId);
                        if (result instanceof Integer) {
                            success = ((Integer) result) > 0;
                        }
                    } else {
                        java.lang.reflect.Method method = documentationService.getClass()
                            .getMethod("updateDocumentationUrl", Long.class, String.class);
                        Object result = method.invoke(documentationService, docId, publicUrl);
                        if (result instanceof Integer) {
                            success = ((Integer) result) > 0;
                        }
                    }
                } catch (NoSuchMethodException nsme) {
                    java.lang.reflect.Method method = documentationService.getClass()
                        .getMethod("updateDocumentationUrl", Long.class, String.class);
                    Object result = method.invoke(documentationService, docId, publicUrl);
                    if (result instanceof Integer) {
                        success = ((Integer) result) > 0;
                    }
                }
    
                if (success) {
                    log.info("成功自动更新文档URL为OSS公网地址: docId={}, url={}", docId, publicUrl);
                    uploadIdToDocIdMap.remove(uploadId);
                    uploadIdToUpdateByMap.remove(uploadId);
                    uploadIdToUpdateUserIdMap.remove(uploadId);
                } else {
                    log.warn("自动更新文档URL失败: docId={}, url={}", docId, publicUrl);
                }
                return success;
            } catch (Exception e) {
                log.error("反射调用DocumentationService更新URL失败: docId={}, fileUrl={}", docId, fileUrl, e);
                return false;
            }
        } catch (Exception e) {
            log.error("自动验证并更新文档URL失败: uploadId={}, fileUrl={}", uploadId, fileUrl, e);
            return false;
        }
    }
    
    /**
     * 从文件URL中构建对象名称
     * @param fileUrl 文件URL
     * @return 对象名称
     */
    private String buildObjectNameFromUrl(String fileUrl) {
        if (StringUtils.isEmpty(fileUrl)) {
            return null;
        }
        try {
            // 先去除片段和查询参数，避免将 ?query 或 #fragment 作为对象名的一部分
            String trimmed = StringUtils.trim(fileUrl);
            String cleaned = StringUtils.substringBefore(StringUtils.substringBefore(trimmed, "#"), "?");
            if (StringUtils.isNotEmpty(properties.getCustomDomain())) {
                String raw = StringUtils.substringAfter(cleaned, properties.getCustomDomain());
                return normalizeObjectName(raw);
            } else {
                String endpoint = properties.getEndpoint();
                String bucketName = properties.getBucketName();
                if (StringUtils.isEmpty(endpoint) || StringUtils.isEmpty(bucketName)) {
                    return null;
                }
                String cleanedEndpoint = StringUtils.trim(endpoint);
                if (StringUtils.startsWithIgnoreCase(cleanedEndpoint, "http://")) {
                    cleanedEndpoint = cleanedEndpoint.substring(7);
                } else if (StringUtils.startsWithIgnoreCase(cleanedEndpoint, "https://")) {
                    cleanedEndpoint = cleanedEndpoint.substring(8);
                }
                cleanedEndpoint = StringUtils.strip(cleanedEndpoint, "/");
                String urlPattern = bucketName + '.' + cleanedEndpoint + '/';
                String objectName = StringUtils.substringAfter(cleaned, urlPattern);
                return normalizeObjectName(objectName);
            }
        } catch (Exception e) {
            log.error("从URL构建对象名称失败: fileUrl={}", fileUrl, e);
            return null;
        }
    }
    
    /**
     * 执行文件上传的核心方法
     */
    private OssUploadResult doUpload(MultipartFile file) {
        ensureBucketConfigured();
        String objectName = buildObjectName(file);
        ObjectMetadata metadata = null;
        try {
            metadata = buildObjectMetadata(file);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }

        try (InputStream inputStream = file.getInputStream())
        {
            PutObjectRequest request = new PutObjectRequest(properties.getBucketName(), objectName, inputStream,
                    metadata);
            ossClient.putObject(request);
            ossClient.setObjectAcl(properties.getBucketName(), objectName, CannedAccessControlList.PublicRead);
        }
        catch (IOException e)
        {
            log.error("读取上传文件失败，objectName={}", objectName, e);
            throw new ServiceException("读取上传文件失败").setDetailMessage(e.getMessage());
        }
        catch (OSSException | ClientException e)
        {
            log.error("上传文件到 OSS 失败，objectName={}", objectName, e);
            throw new ServiceException("上传文件到 OSS 失败").setDetailMessage(e.getMessage());
        }

        String url = buildAccessUrl(objectName);
        String originalFilename = file.getOriginalFilename();
        
        // 创建并保存PubFiles实体
        PubFiles pubFiles = new PubFiles();
        pubFiles.setFileName(originalFilename);
        pubFiles.setFileSize(file.getSize());
        pubFiles.setFileUrl(url);
        pubFiles.setFileType(metadata.getContentType());
        pubFiles.setUploadedAt(new Date());
        // 注意：uploadedBy字段需要从SecurityContext或用户上下文中获取，这里暂时设为null
        pubFiles.setUploadedBy(null);
        
        // 保存文件信息到数据库
        pubFilesService.save(pubFiles);
        
        return new OssUploadResult(pubFiles.getId(), objectName, url, originalFilename, file.getSize(), metadata.getContentType());
    }

    @Override
    public OssObjectInfo getObjectInfo(String objectName)
    {
        String normalizedObjectName = normalizeObjectName(objectName);
        if (StringUtils.isEmpty(normalizedObjectName))
        {
            throw new ServiceException("OSS 对象名称不能为空");
        }
        ensureBucketConfigured();
        try
        {
            ObjectMetadata metadata = ossClient.getObjectMetadata(properties.getBucketName(), normalizedObjectName);
            String filename = extractFilename(normalizedObjectName);
            String contentType = metadata.getContentType();
            if (StringUtils.isEmpty(contentType))
            {
                contentType = "application/octet-stream";
            }
            long contentLength = metadata.getContentLength();
            return new OssObjectInfo(normalizedObjectName, filename, contentType, contentLength);
        }
        catch (OSSException | ClientException e)
        {
            log.error("获取 OSS 对象信息失败，objectName={}", normalizedObjectName, e);
            throw new ServiceException("获取 OSS 对象信息失败").setDetailMessage(e.getMessage());
        }
    }

    @Override
    public OssObjectInfo getObjectInfoById(Long id) {
        PubFiles pubFiles = pubFilesService.getById(id);
        if (pubFiles == null) {
            throw new ServiceException("文件不存在");
        }
        String fileUrl = pubFiles.getFileUrl();
        if (StringUtils.isEmpty(fileUrl)) {
            throw new ServiceException("文件URL不存在");
        }
        // 使用统一的URL解析以获得更健壮的对象名提取
        String objectName = buildObjectNameFromUrl(fileUrl);
        if (StringUtils.isEmpty(objectName)) {
            throw new ServiceException("无法从文件URL中提取对象名");
        }
        return getObjectInfo(normalizeObjectName(objectName));
    }

    @Override
    public void download(String objectName, OutputStream outputStream)
    {
        Assert.notNull(outputStream, "outputStream must not be null");
        String normalizedObjectName = normalizeObjectName(objectName);
        if (StringUtils.isEmpty(normalizedObjectName))
        {
            throw new ServiceException("OSS 对象名称不能为空");
        }
        ensureBucketConfigured();
        try (OSSObject ossObject = ossClient.getObject(properties.getBucketName(), normalizedObjectName);
                InputStream inputStream = ossObject.getObjectContent())
        {
            byte[] buffer = new byte[STREAM_BUFFER_SIZE];
            int len;
            while ((len = inputStream.read(buffer)) != -1)
            {
                outputStream.write(buffer, 0, len);
            }
            outputStream.flush();
        }
        catch (IOException e)
        {
            log.error("读取 OSS 对象流失败，objectName={}", normalizedObjectName, e);
            throw new ServiceException("读取 OSS 对象流失败").setDetailMessage(e.getMessage());
        }
        catch (OSSException | ClientException e)
        {
            log.error("下载 OSS 对象失败，objectName={}", normalizedObjectName, e);
            throw new ServiceException("下载 OSS 对象失败").setDetailMessage(e.getMessage());
        }
    }

    @Override
    public String generateSignedPreviewUrl(String objectName)
    {
        String normalizedObjectName = normalizeObjectName(objectName);
        if (StringUtils.isEmpty(normalizedObjectName))
        {
            throw new ServiceException("OSS 对象名称不能为空");
        }
        ensureBucketConfigured();

        Duration previewExpire = properties.getPreviewExpire();
        if (previewExpire == null || previewExpire.isZero() || previewExpire.isNegative())
        {
            previewExpire = Duration.ofMinutes(15);
        }

        try
        {
            Date expiration = new Date(System.currentTimeMillis() + previewExpire.toMillis());
            // 使用带响应头覆盖的预签名请求，仅覆盖 Content-Disposition 为 inline，避免覆盖 Content-Type 触发OSS限制
            com.aliyun.oss.model.GeneratePresignedUrlRequest request =
                new com.aliyun.oss.model.GeneratePresignedUrlRequest(properties.getBucketName(), normalizedObjectName, com.aliyun.oss.HttpMethod.GET);
            request.setExpiration(expiration);
            com.aliyun.oss.model.ResponseHeaderOverrides overrides = new com.aliyun.oss.model.ResponseHeaderOverrides();
            overrides.setContentDisposition("inline");
            request.setResponseHeaders(overrides);

            URL url = ossClient.generatePresignedUrl(request);
            if (url == null)
            {
                throw new ServiceException("生成 OSS 签名预览地址失败");
            }
            return url.toString();
        }
        catch (OSSException | ClientException e)
        {
            log.error("生成 OSS 签名预览地址失败，objectName={}", normalizedObjectName, e);
            throw new ServiceException("生成 OSS 签名预览地址失败").setDetailMessage(e.getMessage());
        }
    }

    @Override
    public String generatePreviewUrl(String objectName)
    {
        String normalizedObjectName = normalizeObjectName(objectName);
        if (StringUtils.isEmpty(normalizedObjectName))
        {
            throw new ServiceException("OSS 对象名称不能为空");
        }
        ensureBucketConfigured();

        if (StringUtils.isNotEmpty(properties.getCustomDomain()))
        {
            return appendPath(properties.getCustomDomain(), normalizedObjectName);
        }

        Duration previewExpire = properties.getPreviewExpire();
        if (previewExpire == null || previewExpire.isZero() || previewExpire.isNegative())
        {
            previewExpire = Duration.ofMinutes(15);
        }

        try
        {
            Date expiration = new Date(System.currentTimeMillis() + previewExpire.toMillis());
            URL url = ossClient.generatePresignedUrl(properties.getBucketName(), normalizedObjectName, expiration);
            if (url == null)
            {
                throw new ServiceException("生成 OSS 预览地址失败");
            }
            return url.toString();
        }
        catch (OSSException | ClientException e)
        {
            log.error("生成 OSS 预览地址失败，objectName={}", normalizedObjectName, e);
            throw new ServiceException("生成 OSS 预览地址失败").setDetailMessage(e.getMessage());
        }
    }

    private void ensureBucketConfigured()
    {
        Assert.hasText(properties.getBucketName(), "aliyun.oss.bucket-name must not be empty");
    }

    private String buildObjectName(MultipartFile file)
    {
        StringBuilder objectKey = new StringBuilder();
        String prefix = properties.getNormalizedPrefix();
        if (StringUtils.isNotEmpty(prefix))
        {
            objectKey.append(prefix).append("/");
        }
        objectKey.append(DateUtils.datePath()).append("/");
        objectKey.append(IdUtils.fastSimpleUUID());
        String extension = FileUploadUtils.getExtension(file);
        if (StringUtils.isNotEmpty(extension))
        {
            objectKey.append('.').append(extension);
        }
        return objectKey.toString();
    }

    private ObjectMetadata buildObjectMetadata(MultipartFile file) throws UnsupportedEncodingException {
        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentLength(file.getSize());
        String contentType = file.getContentType();
        if (StringUtils.isNotEmpty(contentType))
        {
            metadata.setContentType(contentType);
        }
        // 基于扩展名或类型判断是否为图片或视频，图片/视频均走 inline，提高预览体验
        String ext = FileUploadUtils.getExtension(file);
        String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
        boolean isImage = false;
        boolean isVideo = false;
        if (StringUtils.isNotEmpty(contentType)) {
            String ct = contentType.toLowerCase();
            if (ct.startsWith("image/")) {
                isImage = true;
            } else if (ct.startsWith("video/")) {
                isVideo = true;
            }
        }
        if (!isImage && !isVideo && lowerExt != null) {
            if ("png".equals(lowerExt) || "jpg".equals(lowerExt) || "jpeg".equals(lowerExt)
                || "gif".equals(lowerExt) || "bmp".equals(lowerExt) || "webp".equals(lowerExt)
                || "svg".equals(lowerExt)) {
                isImage = true;
            } else if ("mp4".equals(lowerExt) || "webm".equals(lowerExt) || "mov".equals(lowerExt)
                || "m4v".equals(lowerExt) || "avi".equals(lowerExt) || "mkv".equals(lowerExt)) {
                isVideo = true;
            }
        }
        // 如果判断为图片，但当前Content-Type不是image/*，根据扩展名强制设置正确的类型
        if (isImage) {
            String ct = contentType != null ? contentType.toLowerCase() : null;
            boolean needOverride = (ct == null) || !ct.startsWith("image/");
            if (needOverride) {
                String mapped = null;
                if ("png".equals(lowerExt)) mapped = "image/png";
                else if ("jpg".equals(lowerExt) || "jpeg".equals(lowerExt)) mapped = "image/jpeg";
                else if ("gif".equals(lowerExt)) mapped = "image/gif";
                else if ("bmp".equals(lowerExt)) mapped = "image/bmp";
                else if ("webp".equals(lowerExt)) mapped = "image/webp";
                else if ("svg".equals(lowerExt)) mapped = "image/svg+xml";
                if (StringUtils.isNotEmpty(mapped)) {
                    metadata.setContentType(mapped);
                }
            }
        }
        // 视频类型：若缺失或不以video开头，按扩展名映射常见类型
        if (isVideo) {
            String ct = contentType != null ? contentType.toLowerCase() : null;
            boolean needOverride = (ct == null) || !ct.startsWith("video/");
            if (needOverride) {
                String mapped = null;
                if ("mp4".equals(lowerExt)) mapped = "video/mp4";
                else if ("webm".equals(lowerExt)) mapped = "video/webm";
                else if ("mov".equals(lowerExt) || "m4v".equals(lowerExt)) mapped = "video/mp4";
                else if ("avi".equals(lowerExt)) mapped = "video/x-msvideo";
                else if ("mkv".equals(lowerExt)) mapped = "video/x-matroska";
                if (StringUtils.isNotEmpty(mapped)) {
                    metadata.setContentType(mapped);
                }
            }
        }
        String originalFilename = file.getOriginalFilename();
        if (StringUtils.isNotEmpty(originalFilename))
        {
            // 使用percentEncode方法编码文件名
            String percentEncodedFileName = FileUtils.percentEncode(originalFilename);
            StringBuilder contentDispositionValue = new StringBuilder();
            if (isImage || isVideo) {
                // 图片/视频走 inline，浏览器直接预览，不触发下载
                contentDispositionValue.append("inline; filename=")
                    .append(percentEncodedFileName)
                    .append(";filename*=utf-8''")
                    .append(percentEncodedFileName);
            } else {
                // 其他类型保持附件下载行为
                contentDispositionValue.append("attachment; filename=")
                    .append(percentEncodedFileName)
                    .append(";filename*=utf-8''")
                    .append(percentEncodedFileName);
            }
            metadata.setContentDisposition(contentDispositionValue.toString());
        }
        return metadata;
    }

    private String buildAccessUrl(String objectName)
    {
        String normalizedObjectName = normalizeObjectName(objectName);
        if (StringUtils.isNotEmpty(properties.getCustomDomain()))
        {
            return appendPath(properties.getCustomDomain(), normalizedObjectName);
        }
        String endpoint = properties.getEndpoint();
        String bucketName = properties.getBucketName();
        if (StringUtils.isEmpty(endpoint) || StringUtils.isEmpty(bucketName))
        {
            return normalizedObjectName;
        }
        String cleanedEndpoint = StringUtils.trim(endpoint);
        if (StringUtils.startsWithIgnoreCase(cleanedEndpoint, "http://"))
        {
            cleanedEndpoint = cleanedEndpoint.substring(7);
        }
        else if (StringUtils.startsWithIgnoreCase(cleanedEndpoint, "https://"))
        {
            cleanedEndpoint = cleanedEndpoint.substring(8);
        }
        cleanedEndpoint = StringUtils.strip(cleanedEndpoint, "/");
        return "https://" + bucketName + '.' + cleanedEndpoint + '/' + normalizedObjectName;
    }

    private String appendPath(String base, String path)
    {
        String normalizedBase = StringUtils.stripEnd(StringUtils.trim(base), "/");
        String normalizedPath = StringUtils.stripStart(StringUtils.trim(path), "/");
        return normalizedBase + '/' + normalizedPath;
    }

    private String normalizeObjectName(String objectName)
    {
        String trimmed = StringUtils.trim(objectName);
        String noFrag = StringUtils.substringBefore(trimmed, "#");
        String noQuery = StringUtils.substringBefore(noFrag, "?");
        return StringUtils.strip(noQuery, "/");
    }

    private String extractFilename(String objectName)
    {
        String name = StringUtils.substringAfterLast(objectName, "/");
        return StringUtils.isNotEmpty(name) ? name : objectName;
    }

    @Override
    public boolean repairImageInline(String objectName) {
        String normalizedObjectName = normalizeObjectName(objectName);
        if (StringUtils.isEmpty(normalizedObjectName)) {
            throw new ServiceException("OSS 对象名称不能为空");
        }
        ensureBucketConfigured();
        try {
            ObjectMetadata current = ossClient.getObjectMetadata(properties.getBucketName(), normalizedObjectName);
            String contentType = current.getContentType();
            String filename = extractFilename(normalizedObjectName);
            boolean isImage = StringUtils.isNotEmpty(contentType) && contentType.toLowerCase().startsWith("image/");
            if (!isImage) {
                // 根据扩展名尝试判断图片类型并补充Content-Type
                String ext = StringUtils.substringAfterLast(filename, ".");
                String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
                if (lowerExt != null) {
                    if ("png".equals(lowerExt) || "jpg".equals(lowerExt) || "jpeg".equals(lowerExt)
                        || "gif".equals(lowerExt) || "bmp".equals(lowerExt) || "webp".equals(lowerExt)
                        || "svg".equals(lowerExt)) {
                        isImage = true;
                        if (StringUtils.isEmpty(contentType) || !contentType.toLowerCase().startsWith("image/")) {
                            String mapped = null;
                            if ("png".equals(lowerExt)) mapped = "image/png";
                            else if ("jpg".equals(lowerExt) || "jpeg".equals(lowerExt)) mapped = "image/jpeg";
                            else if ("gif".equals(lowerExt)) mapped = "image/gif";
                            else if ("bmp".equals(lowerExt)) mapped = "image/bmp";
                            else if ("webp".equals(lowerExt)) mapped = "image/webp";
                            else if ("svg".equals(lowerExt)) mapped = "image/svg+xml";
                            if (StringUtils.isNotEmpty(mapped)) {
                                contentType = mapped;
                            }
                        }
                    }
                }
            }

            // 构造新的元数据：设为图片内联预览
            ObjectMetadata newMeta = new ObjectMetadata();
            if (StringUtils.isNotEmpty(contentType)) {
                newMeta.setContentType(contentType);
            }
            String percentEncodedFileName = FileUtils.percentEncode(filename);
            String cd = "inline; filename=" + percentEncodedFileName + ";filename*=utf-8''" + percentEncodedFileName;
            newMeta.setContentDisposition(cd);

            try (OSSObject ossObject = ossClient.getObject(properties.getBucketName(), normalizedObjectName)) {
                ObjectMetadata sourceMeta = ossObject.getObjectMetadata();
                if (sourceMeta != null) {
                    newMeta.setContentLength(sourceMeta.getContentLength());
                }
                ossClient.putObject(properties.getBucketName(), normalizedObjectName, ossObject.getObjectContent(), newMeta);
            }
            return true;
        } catch (OSSException | ClientException | IOException e) {
            log.error("替换 OSS 对象元数据失败，objectName={}", normalizedObjectName, e);
            throw new ServiceException("修复对象元数据为 inline 失败").setDetailMessage(e.getMessage());
        }
    }

    @Override
    public boolean repairImageInlineById(Long id) {
        PubFiles pubFiles = pubFilesService.getById(id);
        if (pubFiles == null) {
            throw new ServiceException("文件不存在");
        }
        String fileUrl = pubFiles.getFileUrl();
        if (StringUtils.isEmpty(fileUrl)) {
            throw new ServiceException("文件URL不存在");
        }
        String objectName = buildObjectNameFromUrl(fileUrl);
        if (StringUtils.isEmpty(objectName)) {
            throw new ServiceException("无法从文件URL中提取对象名");
        }
        return repairImageInline(objectName);
    }
}

