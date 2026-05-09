package com.ruoyi.web.controller.creation;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.framework.oss.IOssService;
import com.ruoyi.framework.oss.domain.OssUploadResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * 创作中心上传接口（富文本图片、文章封面）
 */
@RestController
@RequestMapping("/api")
public class CreationUploadController extends BaseController {

    @Autowired(required = false)
    private IOssService ossService;

    /**
     * 富文本图片上传（字段名：image）
     */
    @PostMapping(value = "/upload-image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public AjaxResult uploadImage(@RequestPart("image") MultipartFile image) {
        // 优先上传到 OSS（当已启用并注入成功时）
        if (ossService != null) {
            OssUploadResult result = ossService.upload(image);
            return success(Map.of(
                "id", result.getId(),
                "url", result.getUrl(),
                "objectName", result.getObjectName(),
                "originalFilename", result.getOriginalFilename(),
                "size", result.getSize(),
                "contentType", result.getContentType()
            ));
        }
        // 未启用 OSS 时，回退为本地占位路径（前端可正常显示，但不持久化）
        String url = "/upload/images/" + image.getOriginalFilename();
        return success(Map.of("url", url));
    }

    /**
     * 文章封面上传（字段名：file）
     */
    @PostMapping(value = "/upload-cover", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public AjaxResult uploadCover(@RequestPart("file") MultipartFile file) {
        // 优先上传到 OSS（当已启用并注入成功时）
        if (ossService != null) {
            OssUploadResult result = ossService.upload(file);
            return success(Map.of(
                "id", result.getId(),
                "url", result.getUrl(),
                "objectName", result.getObjectName(),
                "originalFilename", result.getOriginalFilename(),
                "size", result.getSize(),
                "contentType", result.getContentType()
            ));
        }
        // 未启用 OSS 时，回退为本地占位路径（前端可正常显示，但不持久化）
        String url = "/upload/covers/" + file.getOriginalFilename();
        return success(Map.of("url", url));
    }
}