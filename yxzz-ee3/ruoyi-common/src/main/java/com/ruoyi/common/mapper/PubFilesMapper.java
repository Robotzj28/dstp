package com.ruoyi.common.mapper;

import java.util.List;
import com.ruoyi.common.domain.PubFiles;

/**
 * 公共文件存储Mapper接口
 * 
 * @author ruoyi
 */
public interface PubFilesMapper 
{
    /**
     * 查询公共文件存储
     * 
     * @param id 公共文件存储主键
     * @return 公共文件存储
     */
    public PubFiles selectPubFilesById(Long id);

    /**
     * 根据文件URL查询公共文件存储
     * 
     * @param fileUrl 文件URL
     * @return 公共文件存储
     */
    public PubFiles selectPubFilesByFileUrl(String fileUrl);
    
    /**
     * 根据文件名查询最近上传的公共文件存储
     * 
     * @param fileName 文件名
     * @return 最近的公共文件存储记录
     */
    public PubFiles selectLatestPubFilesByFileName(String fileName);

    /**
     * 查询公共文件存储列表
     * 
     * @param pubFiles 公共文件存储
     * @return 公共文件存储集合
     */
    public List<PubFiles> selectPubFilesList(PubFiles pubFiles);

    /**
     * 新增公共文件存储
     * 
     * @param pubFiles 公共文件存储
     * @return 结果
     */
    public int insertPubFiles(PubFiles pubFiles);

    /**
     * 修改公共文件存储
     * 
     * @param pubFiles 公共文件存储
     * @return 结果
     */
    public int updatePubFiles(PubFiles pubFiles);

    /**
     * 删除公共文件存储
     * 
     * @param id 公共文件存储主键
     * @return 结果
     */
    public int deletePubFilesById(Long id);

    /**
     * 批量删除公共文件存储
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePubFilesByIds(Long[] ids);
}