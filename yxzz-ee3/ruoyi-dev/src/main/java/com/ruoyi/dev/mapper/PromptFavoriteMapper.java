package com.ruoyi.dev.mapper;

import com.ruoyi.dev.domain.PromptFavorite;
import java.util.List;
import org.apache.ibatis.annotations.Param;

/**
 * 提示词收藏Mapper接口
 */
public interface PromptFavoriteMapper {
    /** 新增收藏 */
    int insertFavorite(PromptFavorite favorite);

    /** 取消收藏（软删除） */
    int deleteFavorite(@Param("promptId") String promptId, @Param("userId") Long userId);

    /** 是否已收藏 */
    int existsFavorite(@Param("promptId") String promptId, @Param("userId") Long userId);

    /** 查询我的收藏列表 */
    List<PromptFavorite> selectFavoritesByUserId(@Param("userId") Long userId);
}