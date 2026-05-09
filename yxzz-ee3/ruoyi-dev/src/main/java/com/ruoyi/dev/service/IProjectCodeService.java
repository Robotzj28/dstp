package com.ruoyi.dev.service;

import com.ruoyi.dev.domain.ProjectCode;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 项目代码Service接口
 */
public interface IProjectCodeService {
    /**
     * 查询列表（不分页）
     */
    List<ProjectCode> list(ProjectCode projectCode);

    /**
     * 分页查询
     */
    List<ProjectCode> page(ProjectCode projectCode);

    /**
     * 新增
     */
    Long create(ProjectCode projectCode);

    /**
     * 详情
     */
    ProjectCode detail(Long codeId);

    /**
     * 修改
     */
    int update(ProjectCode projectCode);

    /**
     * 删除（逻辑删除）
     */
    int remove(Long codeId);

    /**
     * 根据项目ID批量删除项目代码，并删除本地文件
     * @param projectId 项目ID
     * @return 受影响的记录数
     */
    int removeByProjectId(Long projectId);

    /**
     * 上传文件并保存项目信息（支持ZIP压缩包自动解压）
     * @param projectId 项目ID
     * @param functionId 功能点ID
     * @param category
     * @param file 上传文件
     * @return 新增的项目代码ID
     */
    Long upload(Long projectId, Long functionId, String category, MultipartFile file);

    /**
     * 下载项目代码（将文件流写入响应）
     * @param codeId 项目代码ID
     * @param request HttpServletRequest
     * @param response HttpServletResponse
     */
    void download(Long codeId, HttpServletRequest request, HttpServletResponse response);

    /**
     * 批量上传目录下的多个文件（不保留相对路径，全部平铺保存到指定目录）
     * @param projectId 项目ID
     * @param functionId 功能点ID
     * @param category
     * @param files 多个上传文件
     * @return 新增的项目代码ID列表
     */
    List<Long> uploadFiles(Long projectId, Long functionId, String category, MultipartFile[] files);
}