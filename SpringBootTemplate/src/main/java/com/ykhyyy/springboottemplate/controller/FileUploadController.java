package com.ykhyyy.springboottemplate.controller;

import com.ykhyyy.springboottemplate.utils.ImageUrlUtil;
import com.ykhyyy.springboottemplate.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 文件上传控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/file")
@Tag(name = "文件上传", description = "文件上传相关接口")
public class FileUploadController {

    @Value("${file.upload.path}")
    private String uploadPath;

    @PostMapping("/upload")
    @Operation(summary = "文件上传", description = "上传文件（支持图片、视频等所有格式）")
    public Result<Map<String, Object>> uploadFile(
            @Parameter(description = "上传的文件", required = true)
            @RequestParam("file") MultipartFile file,
            HttpServletRequest request) {
        
        if (file.isEmpty()) {
            return Result.error("上传文件不能为空");
        }

        try {
            // 获取原始文件名
            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null) {
                return Result.error("文件名不能为空");
            }

            // 获取文件扩展名
            String fileExtension = "";
            int lastDotIndex = originalFilename.lastIndexOf('.');
            if (lastDotIndex > 0) {
                fileExtension = originalFilename.substring(lastDotIndex);
            }

            // 生成新的文件名（UUID + 时间戳 + 扩展名）
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            String newFileName = UUID.randomUUID().toString().replace("-", "") + "_" + timestamp + fileExtension;

            // 创建上传目录（如果不存在）
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                boolean created = uploadDir.mkdirs();
                if (!created) {
                    log.error("创建上传目录失败: {}", uploadPath);
                    return Result.error("创建上传目录失败");
                }
            }

            // 构建文件保存路径
            Path filePath = Paths.get(uploadPath, newFileName);
            
            // 保存文件
            Files.copy(file.getInputStream(), filePath);

            // 构建用于数据库存储的文件路径（格式：:8079/files/xxx.jpg）
            String dbFilePath = ImageUrlUtil.getFilePath(newFileName);

            // 构建完整的网络访问地址（格式：http://ip:8079/files/xxx.jpg）
            String fullUrl = ImageUrlUtil.buildFullImageUrl(newFileName);

            // 构建返回信息
            Map<String, Object> fileInfo = new HashMap<>();
            fileInfo.put("originalName", originalFilename);
            fileInfo.put("fileName", newFileName);
            fileInfo.put("fileSize", file.getSize());
            fileInfo.put("contentType", file.getContentType());
            fileInfo.put("dbPath", dbFilePath);  // 用于存储到数据库的路径
            fileInfo.put("url", fullUrl);  // 完整的网络访问地址
            fileInfo.put("uploadTime", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            log.info("文件上传成功: {} -> {}, 访问地址: {}", originalFilename, newFileName, fullUrl);
            return Result.success(fileInfo);

        } catch (IOException e) {
            log.error("文件上传失败: {}", e.getMessage(), e);
            return Result.error("文件上传失败: " + e.getMessage());
        }
    }

}
