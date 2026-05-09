package com.ruoyi.framework.oss.domain;

/**
 * OSS 上传结果
 */
public class OssUploadResult
{
    private final Long id;
    private final String objectName;
    private final String url;
    private final String originalFilename;
    private final long size;
    private final String contentType;

    public OssUploadResult(Long id, String objectName, String url, String originalFilename, long size, String contentType)
    {
        this.id = id;
        this.objectName = objectName;
        this.url = url;
        this.originalFilename = originalFilename;
        this.size = size;
        this.contentType = contentType;
    }

    public Long getId()
    {
        return id;
    }

    public String getObjectName()
    {
        return objectName;
    }

    public String getUrl()
    {
        return url;
    }

    public String getOriginalFilename()
    {
        return originalFilename;
    }

    public long getSize()
    {
        return size;
    }

    public String getContentType()
    {
        return contentType;
    }
}

