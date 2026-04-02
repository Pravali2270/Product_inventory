package com.pravallika.inventory.util;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
@Component
public class FileUploadUtil {

    public String saveFile(String uploadDir, MultipartFile file) throws IOException {
        //create directory if not exist
        //Convert folder name ("uploads/") to a file system path.
        Path uploadPath= Paths.get(uploadDir);

        if(!Files.exists(uploadPath)){
            Files.createDirectories(uploadPath);
        }

        //generate unique filename
        String fileName=System.currentTimeMillis()+"_"+file.getOriginalFilename();

        //Resolve full path: uploads/12345_image.png
        //Final path where file will be stored.
        Path filePath=uploadPath.resolve(fileName);

        // copy actual file bytes to destination path
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        return fileName;

    }
}
