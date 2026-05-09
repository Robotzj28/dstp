package com.ruoyi.dev.service.impl;

import java.text.DecimalFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import com.ruoyi.common.utils.uuid.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dev.domain.ResearchRecord;
import com.ruoyi.dev.mapper.ResearchRecordMapper;
import com.ruoyi.dev.service.IResearchRecordService;

/**
 * 调研记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-01-16
 */
@Service
public class ResearchRecordServiceImpl implements IResearchRecordService 
{
    private static final Logger log = LoggerFactory.getLogger(ResearchRecordServiceImpl.class);

    @Autowired
    private ResearchRecordMapper researchRecordMapper;

    // 文件大小限制：5GB
    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024 * 1024L;

    // 支持的文件类型
    private static final String[] ALLOWED_FILE_TYPES = {
        "doc", "docx", "pdf", "txt", "md", "xlsx", "xls", "ppt", "pptx",
        "jpg", "jpeg", "png", "gif", "bmp", "webp", "svg",
        "mp4", "avi", "mov", "wmv", "flv", "mkv", "webm",
        "mp3", "wav", "flac", "aac", "ogg",
        "zip", "rar", "7z", "tar", "gz"
    };

    // URL格式验证正则
    private static final Pattern URL_PATTERN = Pattern.compile(
        "^(https?|ftp)://[\\w\\-]+(\\.[\\w\\-]+)+([\\w\\-\\.,@?^=%&amp;:/~\\+#]*[\\w\\-\\@?^=%&amp;/~\\+#])?$"
    );

    /**
     * 查询调研记录
     * 
     * @param id 调研记录主键
     * @return 调研记录
     */
    @Override
    public ResearchRecord selectResearchRecordById(String id)
    {
        ResearchRecord record = researchRecordMapper.selectResearchRecordById(id);
        if (record != null) {
            record.setFileSizeDisplay(formatFileSize(record.getFileSize()));
        }
        return record;
    }

    /**
     * 查询调研记录详情（包含场景信息）
     * 
     * @param id 调研记录主键
     * @return 调研记录详情
     */
    @Override
    public ResearchRecord selectResearchRecordDetailById(String id)
    {
        ResearchRecord record = selectResearchRecordById(id);
        if (record != null) {
            // 这里可以根据需要查询场景信息
            // TODO: 添加场景信息查询逻辑
        }
        return record;
    }

    /**
     * 查询调研记录列表
     * 
     * @param researchRecord 调研记录
     * @return 调研记录
     */
    @Override
    public List<ResearchRecord> selectResearchRecordList(ResearchRecord researchRecord)
    {
        List<ResearchRecord> records = researchRecordMapper.selectResearchRecordList(researchRecord);
        records.forEach(record -> {
            record.setFileSizeDisplay(formatFileSize(record.getFileSize()));
        });
        return records;
    }

    /**
     * 分页查询调研记录列表
     * 
     * @param query 查询条件
     * @return 调研记录集合
     */
    @Override
    public List<ResearchRecord> page(Map<String, Object> query)
    {
        List<ResearchRecord> records = researchRecordMapper.page(query);
        records.forEach(record -> {
            record.setFileSizeDisplay(formatFileSize(record.getFileSize()));
        });
        return records;
    }

    /**
     * 根据场景ID查询调研记录列表
     * 
     * @param scenarioId 场景ID
     * @return 调研记录集合
     */
    @Override
    public List<ResearchRecord> selectResearchRecordListByScenarioId(Long scenarioId)
    {
        List<ResearchRecord> records = researchRecordMapper.selectResearchRecordListByScenarioId(scenarioId);
        records.forEach(record -> {
            record.setFileSizeDisplay(formatFileSize(record.getFileSize()));
        });
        return records;
    }

    /**
     * 新增调研记录
     * 
     * @param researchRecord 调研记录
     * @return 结果
     */
    @Override
    @Transactional
    public int insertResearchRecord(ResearchRecord researchRecord)
    {

        // 设置创建信息
        String currentUser = SecurityUtils.getNickName();
        Long currentUserId = SecurityUtils.getUserId();
        Date now = DateUtils.getNowDate();
        researchRecord.setId(UUID.randomUUID().toString());
        researchRecord.setUploader(currentUser);
        researchRecord.setUploaderId(String.valueOf(currentUserId));
        researchRecord.setUploadTime(now);
        researchRecord.setViewCount(0);
        researchRecord.setDownloadCount(0);
        researchRecord.setDelFlag("0");
        researchRecord.setCreateBy(currentUser);
        researchRecord.setCreateUserId(String.valueOf(currentUserId));
        researchRecord.setCreateTime(now);
        researchRecord.setUpdateBy(currentUser);
        researchRecord.setUpdateUserId(String.valueOf(currentUserId));
        researchRecord.setUpdateTime(now);

        // 设置文件扩展名
        if (StringUtils.isNotEmpty(researchRecord.getFileName())) {
            researchRecord.setFileExtension(getFileExtension(researchRecord.getFileName()));
        }
        int result = researchRecordMapper.insertResearchRecord(researchRecord);
        log.info("用户 {} 创建了调研记录，记录ID: {}, 标题: {}",
                currentUser, researchRecord.getId(), researchRecord.getTitle());
        
        return result;
    }

    /**
     * 修改调研记录
     * 
     * @param researchRecord 调研记录
     * @return 结果
     */
    @Override
    @Transactional
    public int updateResearchRecord(ResearchRecord researchRecord)
    {
        // 参数验证
        if (StringUtils.isEmpty(researchRecord.getId())) {
            throw new ServiceException("记录ID不能为空");
        }

        // 检查记录是否存在
        ResearchRecord existingRecord = researchRecordMapper.selectResearchRecordById(researchRecord.getId());
        if (existingRecord == null) {
            throw new ServiceException("调研记录不存在");
        }


        // 设置更新信息
        String currentUser = SecurityUtils.getNickName();
        Long currentUserId = SecurityUtils.getUserId();
        researchRecord.setUpdateBy(currentUser);
        researchRecord.setUpdateUserId(String.valueOf(currentUserId));
        researchRecord.setUpdateTime(DateUtils.getNowDate());

        int result = researchRecordMapper.updateResearchRecord(researchRecord);
        
        log.info("用户 {} 更新了调研记录，记录ID: {}", currentUser, researchRecord.getId());
        
        return result;
    }

    /**
     * 批量删除调研记录
     * 
     * @param ids 需要删除的调研记录主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteResearchRecordByIds(String[] ids)
    {
        for (String id : ids) {
            if (!checkPermission(id, "delete")) {
                throw new ServiceException("无权限删除调研记录: " + id);
            }
        }
        int result = researchRecordMapper.deleteResearchRecordByIds(ids);
        
        log.info("用户 {} 批量删除了调研记录，数量: {}", SecurityUtils.getUsername(), ids.length);
        
        return result;
    }

    /**
     * 删除调研记录信息
     * 
     * @param id 调研记录主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteResearchRecordById(String id)
    {
        if (!checkPermission(id, "delete")) {
            throw new ServiceException("无权限删除该调研记录");
        }

        int result = researchRecordMapper.deleteResearchRecordById(id);
        
        log.info("用户 {} 删除了调研记录，记录ID: {}", SecurityUtils.getUsername(), id);
        
        return result;
    }

    /**
     * 记录查看操作
     * 
     * @param id 调研记录主键
     * @return 结果
     */
    @Override
    public int recordView(String id)
    {
        // TODO: 记录操作日志
        return researchRecordMapper.increaseViewCount(id);
    }

    /**
     * 记录下载操作
     * 
     * @param id 调研记录主键
     * @return 结果
     */
    @Override
    public int recordDownload(String id)
    {
        // TODO: 记录操作日志
        return researchRecordMapper.increaseDownloadCount(id);
    }

    /**
     * 统计场景下的调研记录数量
     * 
     * @param scenarioId 场景ID
     * @return 数量
     */
    @Override
    public int countByScenarioId(Long scenarioId)
    {
        return researchRecordMapper.countByScenarioId(scenarioId);
    }

    /**
     * 统计项目下的调研记录数量
     * 
     * @param projectId 项目ID
     * @return 数量
     */
    @Override
    public int countByProjectId(String projectId)
    {
        return researchRecordMapper.countByProjectId(projectId);
    }

    /**
     * 格式化文件大小显示
     * 
     * @param sizeInBytes 文件大小（字节）
     * @return 格式化后的大小字符串
     */
    @Override
    public String formatFileSize(Long sizeInBytes)
    {
        if (sizeInBytes == null || sizeInBytes <= 0) {
            return "0B";
        }

        final String[] units = new String[] { "B", "KB", "MB", "GB", "TB" };
        int unitIndex = 0;
        double size = sizeInBytes.doubleValue();

        while (size >= 1024 && unitIndex < units.length - 1) {
            size /= 1024;
            unitIndex++;
        }

        DecimalFormat df = new DecimalFormat("#.##");
        return df.format(size) + units[unitIndex];
    }

    /**
     * 验证文件URL的有效性
     * 
     * @param fileUrl 文件URL
     * @return 是否有效
     */
    @Override
    public boolean validateFileUrl(String fileUrl)
    {
        if (StringUtils.isEmpty(fileUrl)) {
            return false;
        }
        return URL_PATTERN.matcher(fileUrl).matches();
    }

    /**
     * 获取文件扩展名
     * 
     * @param fileName 文件名
     * @return 文件扩展名
     */
    @Override
    public String getFileExtension(String fileName)
    {
        if (StringUtils.isEmpty(fileName)) {
            return "";
        }
        
        int lastDotIndex = fileName.lastIndexOf(".");
        if (lastDotIndex > 0 && lastDotIndex < fileName.length() - 1) {
            return fileName.substring(lastDotIndex + 1).toLowerCase();
        }
        
        return "";
    }

    /**
     * 检查用户是否有权限操作调研记录
     * 
     * @param recordId 调研记录ID
     * @param operation 操作类型（view/edit/delete）
     * @return 是否有权限
     */
    @Override
    public boolean checkPermission(String recordId, String operation)
    {
        // 获取当前用户信息
        Long currentUserId = SecurityUtils.getUserId();
        String currentUsername = SecurityUtils.getUsername();
        
        // 查询记录信息
        ResearchRecord record = researchRecordMapper.selectResearchRecordById(recordId);
        if (record == null) {
            return false;
        }

        // 查看权限：项目成员都可以查看
        if ("view".equals(operation)) {
            // TODO: 检查项目成员权限
            return true;
        }

        // 编辑/删除权限：仅上传人和项目负责人可以操作
        if ("edit".equals(operation) || "delete".equals(operation)) {
            // 检查是否为上传人
            if (String.valueOf(currentUserId).equals(record.getUploaderId()) ||
                currentUsername.equals(record.getUploader())) {
                return true;
            }
            
            // TODO: 检查是否为项目负责人
            return false;
        }

        return false;
    }

    /**
     * 验证调研记录参数
     * 
     * @param researchRecord 调研记录
     */
    private void validateResearchRecord(ResearchRecord researchRecord)
    {
        if (researchRecord.getScenarioId() == null || researchRecord.getScenarioId() <= 0) {
            throw new ServiceException("场景ID不能为空");
        }

        if (StringUtils.isEmpty(researchRecord.getTitle())) {
            throw new ServiceException("调研标题不能为空");
        }

        if (StringUtils.isEmpty(researchRecord.getResearchType())) {
            throw new ServiceException("调研类型不能为空");
        }

        // 验证调研类型
        String[] validTypes = {"interview", "survey", "analysis", "document", "other"};
        boolean validType = false;
        for (String type : validTypes) {
            if (type.equals(researchRecord.getResearchType())) {
                validType = true;
                break;
            }
        }
        if (!validType) {
            throw new ServiceException("调研类型无效");
        }

        if (StringUtils.isEmpty(researchRecord.getFileName())) {
            throw new ServiceException("文件名称不能为空");
        }

        if (StringUtils.isEmpty(researchRecord.getFileUrl())) {
            throw new ServiceException("文件URL不能为空");
        }

        if (!validateFileUrl(researchRecord.getFileUrl())) {
            throw new ServiceException("文件URL格式无效");
        }

        if (researchRecord.getFileSize() == null || researchRecord.getFileSize() <= 0) {
            throw new ServiceException("文件大小不能为空");
        }

        if (researchRecord.getFileSize() > MAX_FILE_SIZE) {
            throw new ServiceException("文件大小不能超过5GB");
        }

        // 验证文件类型
        String fileExtension = getFileExtension(researchRecord.getFileName());
        if (StringUtils.isNotEmpty(fileExtension)) {
            boolean validFileType = false;
            for (String allowedType : ALLOWED_FILE_TYPES) {
                if (allowedType.equals(fileExtension)) {
                    validFileType = true;
                    break;
                }
            }
            if (!validFileType) {
                throw new ServiceException("不支持的文件类型: " + fileExtension);
            }
        }
    }
}
