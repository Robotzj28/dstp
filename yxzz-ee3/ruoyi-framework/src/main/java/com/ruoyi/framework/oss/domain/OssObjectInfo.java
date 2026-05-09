package com.ruoyi.framework.oss.domain;

/**
 * OSS 对象元信息
 */
public class OssObjectInfo
{
    private final String objectName;
    private final String filename;
    private final String contentType;
    private final long contentLength;

    public OssObjectInfo(String objectName, String filename, String contentType, long contentLength)
    {
        this.objectName = objectName;
        this.filename = filename;
        this.contentType = contentType;
        this.contentLength = contentLength;
    }

    public String getObjectName()
    {
        return objectName;
    }

    public String getFilename()
    {
        return filename;
    }

    public String getContentType()
    {
        return contentType;
    }

    public long getContentLength()
    {
        return contentLength;
    }
}

