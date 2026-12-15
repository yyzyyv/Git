package com.config;

import lombok.SneakyThrows;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

@Component
public class CommonConfig {

    /**
     * 从 classpath 读取资源并创建临时文件
     */
    @SneakyThrows
    public String extractResourceToTempFile(String resourcePath, String tempFilePrefix) {
        String cleanPath = resourcePath;
        if (cleanPath.startsWith("classpath:")) {
            cleanPath = cleanPath.substring(10);
        } else {
            // 否则的话返回绝对路径
            return resourcePath;
        }

        ClassPathResource resource = new ClassPathResource(cleanPath);
        if (!resource.exists()) {
            throw new IOException("证书文件不存在: " + cleanPath);
        }

        // 获取文件扩展名
        String fileExtension = "";
        int dotIndex = cleanPath.lastIndexOf('.');
        if (dotIndex > 0) {
            fileExtension = cleanPath.substring(dotIndex);
        }

        // 创建临时文件
        File tempFile = File.createTempFile(tempFilePrefix, fileExtension);
        tempFile.deleteOnExit(); // 程序退出时自动删除

        // 复制内容到临时文件
        try (InputStream inputStream = resource.getInputStream();
             FileOutputStream outputStream = new FileOutputStream(tempFile)) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }

        return tempFile.getAbsolutePath();
    }

}
