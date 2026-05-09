package com.ruoyi.dev.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 脚手架模板对象 scaffold_template
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public class ScaffoldTemplate extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 模板名称 */
    @Excel(name = "模板名称")
    private String name;

    /** 模板描述 */
    @Excel(name = "模板描述")
    private String description;

    /** 模板类型 */
    @Excel(name = "模板类型")
    private String type;

    /** 模板分类 */
    @Excel(name = "模板分类")
    private String category;

    /** 标签 */
    @Excel(name = "标签")
    private String tags;

    /** 版本号 */
    @Excel(name = "版本号")
    private String version;

    /** 模板文件路径 */
    @Excel(name = "模板文件路径")
    private String templatePath;

    /** 相对路径 */
    @Excel(name = "相对路径")
    private String relativePath;

    /** 文件大小(字节) */
    @Excel(name = "文件大小(字节)")
    private Long fileSize;

    /** 文件数量 */
    @Excel(name = "文件数量")
    private Integer fileCount;

    /** 创建者ID */
    @Excel(name = "创建者ID")
    private Long creatorId;

    /** 创建者姓名 */
    @Excel(name = "创建者姓名")
    private String creatorName;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    /** 是否公开 */
    @Excel(name = "是否公开")
    private String isPublic;

    /** 最后更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最后更新时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date lastUpdateTime;

    /** 删除标志 */
    private String delFlag;

    /** 文件扩展名 */
    private String fileExtension;

    /** 源码解压路径 */
    @Excel(name = "源码路径")
    private String sourceCodePath;

    /** Git仓库地址 */
    @Excel(name = "Git仓库地址")
    private String gitRepoUrl;

    /** Git分支名称 */
    @Excel(name = "Git分支")
    private String gitBranch;

    /** 是否已初始化Git仓库 */
    @Excel(name = "Git初始化状态")
    private Integer gitInitialized;

    private Integer isUpdateFile;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }
    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }
    public void setCategory(String category) 
    {
        this.category = category;
    }

    public String getCategory() 
    {
        return category;
    }
    public void setTags(String tags) 
    {
        this.tags = tags;
    }

    public String getTags() 
    {
        return tags;
    }
    public void setVersion(String version) 
    {
        this.version = version;
    }

    public String getVersion() 
    {
        return version;
    }
    public void setTemplatePath(String templatePath) 
    {
        this.templatePath = templatePath;
    }

    public String getTemplatePath() 
    {
        return templatePath;
    }
    public void setRelativePath(String relativePath) 
    {
        this.relativePath = relativePath;
    }

    public String getRelativePath() 
    {
        return relativePath;
    }
    public void setFileSize(Long fileSize) 
    {
        this.fileSize = fileSize;
    }

    public Long getFileSize() 
    {
        return fileSize;
    }
    public void setFileCount(Integer fileCount) 
    {
        this.fileCount = fileCount;
    }

    public Integer getFileCount() 
    {
        return fileCount;
    }
    public void setCreatorId(Long creatorId) 
    {
        this.creatorId = creatorId;
    }

    public Long getCreatorId() 
    {
        return creatorId;
    }
    public void setCreatorName(String creatorName) 
    {
        this.creatorName = creatorName;
    }

    public String getCreatorName() 
    {
        return creatorName;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setIsPublic(String isPublic) 
    {
        this.isPublic = isPublic;
    }

    public String getIsPublic() 
    {
        return isPublic;
    }
    public void setLastUpdateTime(Date lastUpdateTime) 
    {
        this.lastUpdateTime = lastUpdateTime;
    }

    public Date getLastUpdateTime() 
    {
        return lastUpdateTime;
    }
    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    public void setFileExtension(String fileExtension) 
    {
        this.fileExtension = fileExtension;
    }

    public String getFileExtension() 
    {
        return fileExtension;
    }

    public void setSourceCodePath(String sourceCodePath) 
    {
        this.sourceCodePath = sourceCodePath;
    }

    public String getSourceCodePath() 
    {
        return sourceCodePath;
    }

    public void setGitRepoUrl(String gitRepoUrl) 
    {
        this.gitRepoUrl = gitRepoUrl;
    }

    public String getGitRepoUrl() 
    {
        return gitRepoUrl;
    }

    public void setGitBranch(String gitBranch) 
    {
        this.gitBranch = gitBranch;
    }

    public String getGitBranch() 
    {
        return gitBranch;
    }

    public void setGitInitialized(Integer gitInitialized) 
    {
        this.gitInitialized = gitInitialized;
    }

    public Integer getGitInitialized() 
    {
        return gitInitialized;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("description", getDescription())
            .append("type", getType())
            .append("category", getCategory())
            .append("tags", getTags())
            .append("version", getVersion())
            .append("templatePath", getTemplatePath())
            .append("relativePath", getRelativePath())
            .append("fileSize", getFileSize())
            .append("fileCount", getFileCount())
            .append("creatorId", getCreatorId())
            .append("creatorName", getCreatorName())
            .append("status", getStatus())
            .append("isPublic", getIsPublic())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .append("lastUpdateTime", getLastUpdateTime())
            .append("delFlag", getDelFlag())
            .append("fileExtension", getFileExtension())
            .append("sourceCodePath", getSourceCodePath())
            .append("gitRepoUrl", getGitRepoUrl())
            .append("gitBranch", getGitBranch())
            .append("gitInitialized", getGitInitialized())
            .append("remark", getRemark())
            .toString();
    }

    public Integer getIsUpdateFile() {
        return isUpdateFile;
    }

    public void setIsUpdateFile(Integer isUpdateFile) {
        this.isUpdateFile = isUpdateFile;
    }
}
