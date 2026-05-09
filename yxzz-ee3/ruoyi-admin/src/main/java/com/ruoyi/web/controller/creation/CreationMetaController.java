package com.ruoyi.web.controller.creation;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.dev.service.creation.ICreationMetaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 创作中心元数据控制器
 * 提供分类、标签、热门标签、推荐作者与统计信息接口
 */
@RestController
@RequestMapping("/creation/meta")
public class CreationMetaController {

    @Autowired
    private ICreationMetaService metaService;

    /**
     * 分类列表
     */
    @GetMapping("/categories")
    public AjaxResult categories() {
        return AjaxResult.success(metaService.categories());
    }

    /**
     * 标签列表
     */
    @GetMapping("/tags")
    public AjaxResult tags() {
        return AjaxResult.success(metaService.tags());
    }

    /**
     * 热门标签
     */
    @GetMapping("/hot-tags")
    public AjaxResult hotTags() {
        return AjaxResult.success(metaService.hotTags());
    }

    /**
     * 推荐作者
     */
    @GetMapping("/recommend-authors")
    public AjaxResult recommendAuthors() {
        return AjaxResult.success(metaService.recommendAuthors());
    }

    /**
     * 社区统计
     */
    @GetMapping("/stats")
    public AjaxResult stats() {
        return AjaxResult.success(metaService.communityStats());
    }
}