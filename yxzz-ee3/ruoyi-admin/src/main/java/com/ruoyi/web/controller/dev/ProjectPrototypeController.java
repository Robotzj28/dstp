package com.ruoyi.web.controller.dev;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dev.domain.ProjectPrototype;
import com.ruoyi.dev.service.IProjectPrototypeService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.utils.StringUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * 原型预览Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/api/prototypes")
public class ProjectPrototypeController extends BaseController {
    
    @Autowired
    private IProjectPrototypeService projectPrototypeService;

    /**
     * 获取原型列表
     */

    @GetMapping("/list")
    public TableDataInfo list(@RequestParam Long projectId) {
        
        try {
            startPage();
            // 构建查询参数
            Map<String, Object> params = new HashMap<>();
            params.put("projectId", projectId);
            List<ProjectPrototype> list = projectPrototypeService.selectProjectPrototypeListWithParams(params);
            return getDataTable(list);
            
        } catch (Exception e) {
            logger.error("获取原型预览列表失败", e);
            return getDataTable(null);
        }
    }

    /**
     * 创建原型
     */

    @Log(title = "原型预览", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult create(@RequestBody ProjectPrototype projectPrototype) {
        
        try {
            // 参数验证
            if (projectPrototype.getProjectId() == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            int result = projectPrototypeService.insertProjectPrototype(projectPrototype);
            
            if (result > 0) {
                Map<String, Object> data = new HashMap<>();
                data.put("id", projectPrototype.getId());
                return AjaxResult.success("创建成功", data);
            } else {
                return AjaxResult.error("创建失败");
            }
            
        } catch (Exception e) {
            logger.error("创建原型预览失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 原型详情
     */

    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam Long id) {
        
        try {

            ProjectPrototype prototype = projectPrototypeService.selectProjectPrototypeById(id);
            return AjaxResult.success(prototype);
            
        } catch (Exception e) {
            logger.error("获取原型预览详情失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 更新原型
     */

    @Log(title = "原型预览", businessType = BusinessType.UPDATE)
    @PutMapping("/update")
    public AjaxResult update(@RequestBody ProjectPrototype projectPrototype) {
        
        try {
            // 参数验证
            if (projectPrototype.getProjectId() == null) {
                return AjaxResult.error("项目ID不能为空");
            }
            int result = projectPrototypeService.updateProjectPrototype(projectPrototype);
            
            if (result > 0) {
                return AjaxResult.success("更新成功");
            } else {
                return AjaxResult.error("更新失败");
            }
            
        } catch (Exception e) {
            logger.error("更新原型预览失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 删除原型
     */

    @Log(title = "原型预览", businessType = BusinessType.DELETE)
    @DeleteMapping("/remove")
    public AjaxResult remove(Long id) {
        int result = projectPrototypeService.deleteProjectPrototypeById(id);
        if (result > 0) {
            return AjaxResult.success("删除成功");
        } else {
            return AjaxResult.error("删除失败");
        }
    }

    /**
     * 上传ZIP文件并解压到指定目录（profile/preview/{fileName}）
     */
    @Log(title = "原型预览", businessType = BusinessType.INSERT)
    @PostMapping("/upload")
    public AjaxResult upload(@RequestParam("file") MultipartFile file,
                             @RequestParam("fileName") String fileName) {
        try {
            if (file == null || file.isEmpty()) {
                return AjaxResult.error("文件不能为空");
            }
            if (StringUtils.isEmpty(fileName)) {
                return AjaxResult.error("文件名不能为空");
            }
            String originalName = file.getOriginalFilename();
            if (originalName == null || !originalName.toLowerCase().endsWith(".zip")) {
                return AjaxResult.error("仅支持zip格式文件");
            }

            // 安全处理文件名，避免路径穿越
            //String safeName = fileName.replaceAll("[^a-zA-Z0-9._-]", "_");
            // 使用ZIP包名（去掉扩展名）作为子目录，避免包含后缀
            String cleanedName = originalName.replace('\\', '/');
            int slashIndex = cleanedName.lastIndexOf('/');
            if (slashIndex >= 0) {
                cleanedName = cleanedName.substring(slashIndex + 1);
            }
            String zipBaseName = cleanedName;
            int dotIndex = zipBaseName.lastIndexOf('.');
            if (dotIndex > 0) {
                zipBaseName = zipBaseName.substring(0, dotIndex);
            }
            String targetDirPath = RuoYiConfig.getProfile() + "/preview/" + fileName + "/" + zipBaseName;
            File targetDir = new File(targetDirPath);
            // 如果目录已存在，执行全部覆盖：删除后重建
            if (targetDir.exists()) {
                try {
                    org.apache.commons.io.FileUtils.deleteDirectory(targetDir);
                } catch (IOException e) {
                    logger.error("清空目标目录失败，无法覆盖", e);
                    return AjaxResult.error("清空目标目录失败，无法覆盖: " + e.getMessage());
                }
            }
            if (!targetDir.exists()) {
                targetDir.mkdirs();
            }
            
            int fileCount = unzipToDirectory(file, targetDir);
            
            Map<String, Object> data = new HashMap<>();
            data.put("targetDir", targetDirPath);
            data.put("fileCount", fileCount);
            return AjaxResult.success("上传并解压成功（已覆盖同名目录）", data);
        } catch (Exception e) {
            logger.error("上传原型ZIP失败", e);
            return AjaxResult.error("上传失败：" + e.getMessage());
        }
    }

    // 安全解压，防止Zip Slip
    private int unzipToDirectory(MultipartFile zipFile, File destDir) throws IOException {
        int filesCount = 0;
        try (ZipInputStream zis = new ZipInputStream(zipFile.getInputStream())) {
            ZipEntry entry;
            byte[] buffer = new byte[8192];
            while ((entry = zis.getNextEntry()) != null) {
                String entryName = entry.getName();
                if (entryName == null || entryName.trim().isEmpty()) {
                    zis.closeEntry();
                    continue;
                }
                entryName = entryName.replace('\\', '/');
                while (entryName.startsWith("/")) {
                    entryName = entryName.substring(1);
                }
                File outFile = newFile(destDir, entryName);
                boolean isDirectory = entry.isDirectory() || entryName.endsWith("/");
                if (isDirectory) {
                    outFile.mkdirs();
                } else {
                    File parent = outFile.getParentFile();
                    if (!parent.exists()) parent.mkdirs();
                    try (FileOutputStream fos = new FileOutputStream(outFile)) {
                        int len;
                        while ((len = zis.read(buffer)) > 0) {
                            fos.write(buffer, 0, len);
                        }
                    }
                    filesCount++;
                }
                zis.closeEntry();
            }
        }
        return filesCount;
    }

    private File newFile(File destinationDir, String entryName) throws IOException {
        File destFile = new File(destinationDir, entryName);
        String destDirPath = destinationDir.getCanonicalPath();
        String destFilePath = destFile.getCanonicalPath();

        if (!destFilePath.startsWith(destDirPath + File.separator) && !destFilePath.equals(destDirPath)) {
            throw new IOException("非法条目路径: " + entryName);
        }
        return destFile;
    }
}
