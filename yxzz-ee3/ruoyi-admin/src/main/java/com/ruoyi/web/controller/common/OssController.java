package com.ruoyi.web.controller.common;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Map;

import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.framework.config.properties.OssProperties;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.oss.IOssService;
import com.ruoyi.framework.oss.domain.OssObjectInfo;
import com.ruoyi.framework.oss.domain.OssUploadResult;
import com.ruoyi.common.domain.PubFiles;
import com.ruoyi.common.service.IPubFilesService;

/**
 * 阿里云 OSS 通用接口
 */
@RestController
@RequestMapping("/common/oss")
@ConditionalOnProperty(prefix = "aliyun.oss", name = "enabled", havingValue = "true")
@ConditionalOnBean(IOssService.class)
public class OssController
{
    private final IOssService ossService;
    private final OssProperties ossProperties;
    private final IPubFilesService pubFilesService;

    // 保留单一构造函数，注入必要依赖
    public OssController(IOssService ossService, OssProperties ossProperties, IPubFilesService pubFilesService)
    {
        this.ossService = ossService;
        this.ossProperties = ossProperties;
        this.pubFilesService = pubFilesService;
    }

    /**
     * 上传文件到 OSS
     */

    @PostMapping("/upload")
    @Anonymous
    public AjaxResult upload(@RequestParam("file") MultipartFile file)
    {
        OssUploadResult result = ossService.upload(file);
        AjaxResult ajax = AjaxResult.success();
        ajax.put("id", result.getId());
        ajax.put("objectName", result.getObjectName());
        ajax.put("url", result.getUrl());
        ajax.put("originalFilename", result.getOriginalFilename());
        ajax.put("size", result.getSize());
        ajax.put("contentType", result.getContentType());
        
        // 如果是大文件异步上传，返回上传任务ID
        if (result.getId() == null && result.getObjectName() != null && !result.getObjectName().isEmpty()) {
            ajax.put("uploadId", result.getObjectName());
            ajax.put("isAsyncUpload", true);
        } else {
            ajax.put("isAsyncUpload", false);
        }
        
        return ajax;
    }
    
    /**
     * 查询上传状态
     */
    @GetMapping("/upload/status")
    @Anonymous
    public AjaxResult getUploadStatus(@RequestParam("uploadId") String uploadId)
    {
        try {
            Map<String, Object> status = ossService.getUploadStatus(uploadId);
            return AjaxResult.success(status);
        } catch (ServiceException e) {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 下载 OSS 文件
     */
    @GetMapping("/download")
    @Anonymous
    public void download(
            @RequestParam(value = "objectName", required = false) String objectName,
            @RequestParam(value = "id", required = false) Long id,
            @RequestParam(value = "preview", defaultValue = "false") boolean preview,
            HttpServletResponse response)
    {
        OssObjectInfo info;
        String actualObjectName;
        
        // 兼容误传：若 objectName 为纯数字且未提供 id，则按 id 处理
        if (id == null && objectName != null && objectName.matches("\\d+")) {
            try {
                id = Long.valueOf(objectName);
            } catch (NumberFormatException ignore) {
                // 非数字则保持原逻辑
            }
        }
        
        if (id != null) {
            // 通过ID下载
            info = ossService.getObjectInfoById(id);
            actualObjectName = info.getObjectName();
        } else if (objectName != null) {
            // 通过objectName下载
            info = ossService.getObjectInfo(objectName);
            actualObjectName = objectName;
        } else {
            throw new ServiceException("必须提供 objectName 或 id 参数");
        }
        
        response.setContentType(info.getContentType());
        response.setContentLengthLong(info.getContentLength());
        try
        {
            // 判断是否是图片类型或是否强制预览
            boolean isImage = info.getContentType() != null && info.getContentType().startsWith("image/");
            if (preview || isImage) {
                // 设置为内联显示（预览模式）
                FileUtils.setInlineResponseHeader(response, info.getFilename());
            } else {
                // 设置为附件下载
                FileUtils.setAttachmentResponseHeader(response, info.getFilename());
            }
            ossService.download(actualObjectName, response.getOutputStream());
        }
        catch (UnsupportedEncodingException e)
        {
            throw new ServiceException("文件名编码失败").setDetailMessage(e.getMessage());
        }
        catch (IOException e)
        {
            throw new ServiceException("写入文件流失败").setDetailMessage(e.getMessage());
        }
    }

    /**
     * 获取预览地址或直接预览文件
     */
    @GetMapping("/preview")
    @Anonymous
    public void preview(
            @RequestParam(value = "objectName", required = false) String objectName,
            @RequestParam(value = "id", required = false) Long id,
            @RequestParam(value = "filename", required = false) String filename,
            @RequestParam(value = "url", required = false) String url,
            HttpServletResponse response)
    {
        String actualObjectName = null;
        boolean isImage = false;
        String filenameHint = null;
        String contentTypeHint = null;

        // 兼容误传：若 objectName 为纯数字且未提供 id，则按 id 处理
        if (id == null && objectName != null && objectName.matches("\\d+")) {
            try {
                id = Long.valueOf(objectName);
            } catch (NumberFormatException ignore) {
            }
        }

        if (id != null) {
            // 通过ID：仅解析URL得到objectName，避免不必要的OSS元数据调用
            PubFiles pf = pubFilesService.getById(id);
            if (pf == null) {
                throw new ServiceException("文件不存在");
            }
            filenameHint = pf.getFileName();
            contentTypeHint = pf.getFileType();
            String parsedObjectName = extractObjectNameFromUrl(pf.getFileUrl());
            if (StringUtils.isEmpty(parsedObjectName)) {
                throw new ServiceException("无法从记录URL解析对象名");
            }
            actualObjectName = parsedObjectName;
            isImage = StringUtils.isNotEmpty(contentTypeHint) && contentTypeHint.startsWith("image/");
            if (!isImage && StringUtils.isNotEmpty(filenameHint)) {
                String ext = StringUtils.substringAfterLast(filenameHint, ".");
                String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
                isImage = lowerExt != null && (lowerExt.equals("png") || lowerExt.equals("jpg") || lowerExt.equals("jpeg")
                        || lowerExt.equals("gif") || lowerExt.equals("bmp") || lowerExt.equals("webp") || lowerExt.equals("svg"));
            }
        } else if (StringUtils.isNotEmpty(objectName)) {
            // 通过objectName：使用扩展名判断是否为图片
            actualObjectName = objectName;
            String ext = StringUtils.substringAfterLast(objectName, ".");
            String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
            isImage = lowerExt != null && (lowerExt.equals("png") || lowerExt.equals("jpg") || lowerExt.equals("jpeg")
                    || lowerExt.equals("gif") || lowerExt.equals("bmp") || lowerExt.equals("webp") || lowerExt.equals("svg"));
        } else if (StringUtils.isNotEmpty(filename)) {
            // 通过文件名：查询记录并解析objectName，同时利用记录的contentType或扩展名判断是否为图片
            PubFiles pf = pubFilesService.getLatestByFileName(filename);
            if (pf == null || StringUtils.isEmpty(pf.getFileUrl())) {
                throw new ServiceException("未找到该文件名的记录");
            }
            filenameHint = pf.getFileName();
            contentTypeHint = pf.getFileType();
            String parsedObjectName = extractObjectNameFromUrl(pf.getFileUrl());
            if (StringUtils.isEmpty(parsedObjectName)) {
                throw new ServiceException("无法从记录URL解析对象名");
            }
            actualObjectName = parsedObjectName;
            isImage = StringUtils.isNotEmpty(contentTypeHint) && contentTypeHint.startsWith("image/");
            if (!isImage && StringUtils.isNotEmpty(filenameHint)) {
                String ext = StringUtils.substringAfterLast(filenameHint, ".");
                String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
                isImage = lowerExt != null && (lowerExt.equals("png") || lowerExt.equals("jpg") || lowerExt.equals("jpeg")
                        || lowerExt.equals("gif") || lowerExt.equals("bmp") || lowerExt.equals("webp") || lowerExt.equals("svg"));
            }
        } else if (StringUtils.isNotEmpty(url)) {
            // 通过URL：解析objectName并依据扩展名判断是否为图片
            String parsedObjectName = extractObjectNameFromUrl(url);
            if (StringUtils.isEmpty(parsedObjectName)) {
                throw new ServiceException("无法从URL解析对象名");
            }
            actualObjectName = parsedObjectName;
            String ext = StringUtils.substringAfterLast(parsedObjectName, ".");
            String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
            isImage = lowerExt != null && (lowerExt.equals("png") || lowerExt.equals("jpg") || lowerExt.equals("jpeg")
                    || lowerExt.equals("gif") || lowerExt.equals("bmp") || lowerExt.equals("webp") || lowerExt.equals("svg"));
        } else {
            throw new ServiceException("必须提供 objectName、id、filename 或 url 参数");
        }

        try {
            if (isImage) {
                // 图片：优先尝试获取元数据；失败则回退为按扩展名推断
                try {
                    OssObjectInfo info = ossService.getObjectInfo(actualObjectName);
                    response.setContentType(info.getContentType());
                    response.setContentLengthLong(info.getContentLength());
                    FileUtils.setInlineResponseHeader(response, info.getFilename());
                } catch (ServiceException ex) {
                    String ct = contentTypeHint;
                    String ext = StringUtils.substringAfterLast(actualObjectName, ".");
                    String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
                    if (StringUtils.isEmpty(ct)) {
                        if ("jpg".equals(lowerExt) || "jpeg".equals(lowerExt)) ct = "image/jpeg";
                        else if ("png".equals(lowerExt)) ct = "image/png";
                        else if ("gif".equals(lowerExt)) ct = "image/gif";
                        else if ("bmp".equals(lowerExt)) ct = "image/bmp";
                        else if ("webp".equals(lowerExt)) ct = "image/webp";
                        else if ("svg".equals(lowerExt)) ct = "image/svg+xml";
                        else ct = "application/octet-stream";
                    }
                    response.setContentType(ct);
                    String fname = StringUtils.isNotEmpty(filenameHint) ? filenameHint : StringUtils.substringAfterLast(actualObjectName, "/");
                    FileUtils.setInlineResponseHeader(response, fname);
                }
                ossService.download(actualObjectName, response.getOutputStream());
            } else {
                // 非图片：永久预览改为服务端流式内联输出，且容错元数据失败
                try {
                    OssObjectInfo info = ossService.getObjectInfo(actualObjectName);
                    response.setContentType(info.getContentType());
                    response.setContentLengthLong(info.getContentLength());
                    FileUtils.setInlineResponseHeader(response, info.getFilename());
                } catch (ServiceException ex) {
                    String ct = contentTypeHint;
                    String ext = StringUtils.substringAfterLast(actualObjectName, ".");
                    String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
                    if (StringUtils.isEmpty(ct)) {
                        if ("mp4".equals(lowerExt)) ct = "video/mp4";
                        else if ("mp3".equals(lowerExt)) ct = "audio/mpeg";
                        else if ("wav".equals(lowerExt)) ct = "audio/wav";
                        else if ("ogg".equals(lowerExt)) ct = "audio/ogg";
                        else if ("webm".equals(lowerExt)) ct = "video/webm";
                        else if ("pdf".equals(lowerExt)) ct = "application/pdf";
                        else ct = "application/octet-stream";
                    }
                    response.setContentType(ct);
                    String fname = StringUtils.isNotEmpty(filenameHint) ? filenameHint : StringUtils.substringAfterLast(actualObjectName, "/");
                    FileUtils.setInlineResponseHeader(response, fname);
                }
                ossService.download(actualObjectName, response.getOutputStream());
            }
        } catch (ServiceException ex) {
            // 显式映射 OSS 错误码到 HTTP 状态码
            String dm = ex.getDetailMessage();
            try {
                if (dm != null) {
                    if (dm.contains("NoSuchKey")) {
                        response.resetBuffer();
                        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                        response.setContentType("application/json;charset=UTF-8");
                        byte[] body = "{\"error\":\"OSS对象不存在\",\"code\":\"NoSuchKey\"}".getBytes(java.nio.charset.StandardCharsets.UTF_8);
                        response.getOutputStream().write(body);
                        return;
                    } else if (dm.contains("AccessDenied") || dm.contains("Forbidden")) {
                        response.resetBuffer();
                        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                        response.setContentType("application/json;charset=UTF-8");
                        byte[] body = "{\"error\":\"OSS访问被拒绝\",\"code\":\"AccessDenied\"}".getBytes(java.nio.charset.StandardCharsets.UTF_8);
                        response.getOutputStream().write(body);
                        return;
                    }
                }
            } catch (IOException io) {
                throw new ServiceException("预览文件失败").setDetailMessage(io.getMessage());
            }
            throw ex;
        } catch (IOException e) {
            throw new ServiceException("预览文件失败").setDetailMessage(e.getMessage());
        }
    }

    /**
     * 获取预览地址（不重定向，直接返回URL），便于客户端未自动跟随重定向的场景
     */
    @GetMapping("/preview/url")
    @Anonymous
    public AjaxResult previewUrl(
            @RequestParam(value = "objectName", required = false) String objectName,
            @RequestParam(value = "id", required = false) Long id,
            @RequestParam(value = "filename", required = false) String filename,
            @RequestParam(value = "url", required = false) String url,
            HttpServletRequest request)
    {
        String actualObjectName = null;
        boolean isImage = false;
        String filenameHint = null;
        String contentTypeHint = null;

        if (id == null && objectName != null && objectName.matches("\\d+")) {
            try {
                id = Long.valueOf(objectName);
            } catch (NumberFormatException ignore) {
            }
        }

        if (id != null) {
            PubFiles pf = pubFilesService.getById(id);
            if (pf == null) {
                return AjaxResult.error("文件不存在");
            }
            filenameHint = pf.getFileName();
            contentTypeHint = pf.getFileType();
            String parsedObjectName = extractObjectNameFromUrl(pf.getFileUrl());
            if (StringUtils.isEmpty(parsedObjectName)) {
                return AjaxResult.error("无法从记录URL解析对象名");
            }
            actualObjectName = parsedObjectName;
            String ext = StringUtils.substringAfterLast(actualObjectName, ".");
            String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
            isImage = StringUtils.isNotEmpty(contentTypeHint) && contentTypeHint.startsWith("image/");
            if (!isImage) {
                isImage = lowerExt != null && (lowerExt.equals("png") || lowerExt.equals("jpg") || lowerExt.equals("jpeg")
                        || lowerExt.equals("gif") || lowerExt.equals("bmp") || lowerExt.equals("webp") || lowerExt.equals("svg"));
            }
        } else if (StringUtils.isNotEmpty(objectName)) {
            actualObjectName = objectName;
            String ext = StringUtils.substringAfterLast(actualObjectName, ".");
            String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
            isImage = lowerExt != null && (lowerExt.equals("png") || lowerExt.equals("jpg") || lowerExt.equals("jpeg")
                    || lowerExt.equals("gif") || lowerExt.equals("bmp") || lowerExt.equals("webp") || lowerExt.equals("svg"));
        } else if (StringUtils.isNotEmpty(filename)) {
            PubFiles pf = pubFilesService.getLatestByFileName(filename);
            if (pf == null || StringUtils.isEmpty(pf.getFileUrl())) {
                return AjaxResult.error("未找到该文件名的记录");
            }
            filenameHint = pf.getFileName();
            contentTypeHint = pf.getFileType();
            String parsedObjectName = extractObjectNameFromUrl(pf.getFileUrl());
            if (StringUtils.isEmpty(parsedObjectName)) {
                return AjaxResult.error("无法从记录URL解析对象名");
            }
            actualObjectName = parsedObjectName;
            String ext = StringUtils.substringAfterLast(actualObjectName, ".");
            String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
            isImage = StringUtils.isNotEmpty(contentTypeHint) && contentTypeHint.startsWith("image/");
            if (!isImage) {
                isImage = lowerExt != null && (lowerExt.equals("png") || lowerExt.equals("jpg") || lowerExt.equals("jpeg")
                        || lowerExt.equals("gif") || lowerExt.equals("bmp") || lowerExt.equals("webp") || lowerExt.equals("svg"));
            }
        } else if (StringUtils.isNotEmpty(url)) {
            String parsedObjectName = extractObjectNameFromUrl(url);
            if (StringUtils.isEmpty(parsedObjectName)) {
                return AjaxResult.error("无法从URL解析对象名");
            }
            actualObjectName = parsedObjectName;
            String ext = StringUtils.substringAfterLast(actualObjectName, ".");
            String lowerExt = StringUtils.isNotEmpty(ext) ? ext.toLowerCase() : null;
            isImage = lowerExt != null && (lowerExt.equals("png") || lowerExt.equals("jpg") || lowerExt.equals("jpeg")
                    || lowerExt.equals("gif") || lowerExt.equals("bmp") || lowerExt.equals("webp") || lowerExt.equals("svg"));
        } else {
            return AjaxResult.error("必须提供 objectName、id、filename 或 url 参数");
        }

        String previewUrl;
        try {
            // 永久预览：返回本服务的预览接口地址
            String scheme = request.getScheme();
            String host = request.getServerName();
            int port = request.getServerPort();
            String base = scheme + "://" + host + ((port == 80 || port == 443) ? "" : (":" + port));
            if (id != null) {
                previewUrl = base + "/common/oss/preview?id=" + id;
            } else {
                String encodedObjectName = java.net.URLEncoder.encode(actualObjectName, java.nio.charset.StandardCharsets.UTF_8.name());
                previewUrl = base + "/common/oss/preview?objectName=" + encodedObjectName;
            }
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
        AjaxResult res = AjaxResult.success();
        res.put("objectName", actualObjectName);
        res.put("isImage", isImage);
        res.put("previewUrl", previewUrl);
        res.put("permanent", true);
        return res;
    }

    /**
     * 修复已有对象的元数据为图片内联预览
     * 优先通过 id 修复；若未提供 id，则使用 objectName
     */
    @PostMapping("/repair-inline")
    public AjaxResult repairInline(
            @RequestParam(value = "objectName", required = false) String objectName,
            @RequestParam(value = "id", required = false) Long id)
    {
        if (id == null && (objectName == null || objectName.isEmpty())) {
            return AjaxResult.error("必须提供 objectName 或 id 参数");
        }
        boolean changed;
        if (id != null) {
            changed = ossService.repairImageInlineById(id);
        } else {
            changed = ossService.repairImageInline(objectName);
        }
        AjaxResult res = AjaxResult.success();
        res.put("changed", changed);
        return res;
    }

    private String extractObjectNameFromUrl(String fileUrl) {
        if (StringUtils.isEmpty(fileUrl)) {
            return null;
        }
        try {
            String cleaned = StringUtils.substringBefore(StringUtils.substringBefore(StringUtils.trim(fileUrl), "#"), "?");
            // 优先使用 URI 解析，兼容虚拟主机样式与路径样式两种 OSS URL
            java.net.URI uri = new java.net.URI(cleaned);
            String path = uri.getPath();
            String normalizedPath = StringUtils.strip(StringUtils.trim(path), "/");
            if (ossProperties != null && StringUtils.isNotEmpty(ossProperties.getCustomDomain())) {
                // 自定义域名下，路径就是对象名
                return normalizedPath;
            } else if (ossProperties != null) {
                String endpoint = ossProperties.getEndpoint();
                String bucketName = ossProperties.getBucketName();
                if (StringUtils.isEmpty(endpoint) || StringUtils.isEmpty(bucketName)) {
                    // 配置不全时，尽力返回路径
                    return normalizedPath;
                }
                String cleanedEndpoint = StringUtils.trim(endpoint);
                if (StringUtils.startsWithIgnoreCase(cleanedEndpoint, "http://")) {
                    cleanedEndpoint = cleanedEndpoint.substring(7);
                } else if (StringUtils.startsWithIgnoreCase(cleanedEndpoint, "https://")) {
                    cleanedEndpoint = cleanedEndpoint.substring(8);
                }
                cleanedEndpoint = StringUtils.strip(cleanedEndpoint, "/");

                String host = uri.getHost();
                String expectedHost = bucketName + '.' + cleanedEndpoint; // 虚拟主机样式 host
                if (StringUtils.equalsIgnoreCase(host, expectedHost)) {
                    // https://<bucket>.<endpoint>/<object>
                    return normalizedPath;
                }
                if (StringUtils.equalsIgnoreCase(host, cleanedEndpoint)) {
                    // 路径样式：https://<endpoint>/<bucket>/<object>
                    if (StringUtils.startsWith(normalizedPath, bucketName + "/")) {
                        return StringUtils.substringAfter(normalizedPath, bucketName + "/");
                    }
                }
                // 兜底：尝试从完整URL中截取
                String urlPattern = bucketName + '.' + cleanedEndpoint + '/';
                String after = StringUtils.substringAfter(cleaned, urlPattern);
                if (StringUtils.isNotEmpty(after)) {
                    return StringUtils.strip(StringUtils.trim(after), "/");
                }
                String marker = "/" + bucketName + "/";
                String afterMarker = StringUtils.substringAfter(cleaned, marker);
                if (StringUtils.isNotEmpty(afterMarker)) {
                    return StringUtils.strip(StringUtils.trim(afterMarker), "/");
                }
                // 最后返回路径
                return normalizedPath;
            } else {
                // 无法获取OSS配置，直接返回路径部分
                return normalizedPath;
            }
        } catch (Exception e) {
            throw new ServiceException("解析URL失败").setDetailMessage(e.getMessage());
        }
    }
}

