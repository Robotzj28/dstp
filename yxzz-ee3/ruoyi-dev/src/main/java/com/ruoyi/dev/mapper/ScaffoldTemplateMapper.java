package com.ruoyi.dev.mapper;

import java.util.List;
import com.ruoyi.dev.domain.ScaffoldTemplate;
import org.apache.ibatis.annotations.Param;

/**
 * 脚手架模板Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-27
 */
public interface ScaffoldTemplateMapper 
{
    /**
     * 查询脚手架模板
     * 
     * @param id 脚手架模板主键
     * @return 脚手架模板
     */
    public ScaffoldTemplate selectScaffoldTemplateById(Long id);

    /**
     * 查询脚手架模板列表
     * 
     * @param scaffoldTemplate 脚手架模板
     * @return 脚手架模板集合
     */
    public List<ScaffoldTemplate> selectScaffoldTemplateList(ScaffoldTemplate scaffoldTemplate);

    /**
     * 分页查询脚手架模板列表
     * 
     * @param scaffoldTemplate 脚手架模板
     * @return 脚手架模板集合
     */
    public List<ScaffoldTemplate> selectScaffoldTemplatePageList(ScaffoldTemplate scaffoldTemplate);

    /**
     * 新增脚手架模板
     * 
     * @param scaffoldTemplate 脚手架模板
     * @return 结果
     */
    public int insertScaffoldTemplate(ScaffoldTemplate scaffoldTemplate);

    /**
     * 修改脚手架模板
     * 
     * @param scaffoldTemplate 脚手架模板
     * @return 结果
     */
    public int updateScaffoldTemplate(ScaffoldTemplate scaffoldTemplate);

    /**
     * 删除脚手架模板
     * 
     * @param id 脚手架模板主键
     * @return 结果
     */
    public int deleteScaffoldTemplateById(Long id);

    List<ScaffoldTemplate> checkTemplateNameUnique(@Param("name") String name);
}
