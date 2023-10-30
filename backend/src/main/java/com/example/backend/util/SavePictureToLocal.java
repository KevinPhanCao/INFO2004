package com.example.backend.util;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.jsoup.nodes.Element;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Base64;
import java.util.Objects;

public class SavePictureToLocal {
    public static Long GetRecentTime(){
       return System.currentTimeMillis()/1000;
    }
    public static String saveRichTxt(String richText) throws IOException {
        Document document = Jsoup.parse(richText);
        Elements imgElements = document.select("img[src]");

        for (Element imgElement : imgElements) {
            String src = imgElement.attr("src");

            // Check if the URL is a data URL
            if (src.startsWith("data:image")) {
                String newUrl = saveDataUrlImageToStorage(src);
                imgElement.attr("src", newUrl);
            } else if (isExternalURL(src)) {
                String newUrl = saveImageFromExternalURLToStorage(src);
                imgElement.attr("src", newUrl);
            }
        }
        return document.html();
    }
    public static String saveDataUrlImageToStorage(String dataUrl) throws IOException {
        String base64Image = dataUrl.split(",")[1];
        byte[] imageBytes = Base64.getDecoder().decode(base64Image);
        InputStream inputStream = new ByteArrayInputStream(imageBytes);
        // Assume .png as the default format for now, you can extract the format from the data URL if needed
        return saveImageToStorage(inputStream, "dataImage.png");
    }
    public static String saveImageFromExternalURLToStorage(String imageUrl) throws IOException {
        // 下载图像
        URL url = new URL(imageUrl);
        URLConnection connection = url.openConnection();
        String originalFileName = Paths.get(url.getPath()).getFileName().toString(); // 获取URL的文件名
        try (InputStream inputStream = connection.getInputStream()) {
            return saveImageToStorage(inputStream, originalFileName);
        }
    }
    public static String saveImageToStorage(InputStream inputStream, String originalFileName) throws IOException {
        String fileExtension = getFileExtension(originalFileName);
        String baseDir = "backend/src/main/resources/public/RichTextImages";
        Path dirPath = Paths.get(baseDir);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath);
        }
        // 构建文件路径
        String newFileName = "RichTextImage_" + System.currentTimeMillis() + fileExtension;
        Path filePath = dirPath.resolve(newFileName);
        int counter = 1;
        while (Files.exists(filePath)) {
            newFileName = "RichTextImage_" + System.currentTimeMillis() + "_" + counter + fileExtension;
            filePath = dirPath.resolve(newFileName);
            counter++;
        }
        Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
        // 返回相对路径或URL，这里我们返回相对路径，但使用正斜杠。
        return "http://localhost:8080/RichTextImages/" + newFileName;
    }

    public static boolean isExternalURL(String src) {
        String yourServerDomain = "http://localhost:8080"; // 你的服务器域名或者基础URL
        return !src.startsWith(yourServerDomain);
    }

    public static String getFileExtension(String originalFileName) {
        int dotIndex = originalFileName.lastIndexOf(".");
        if (dotIndex < 0) {
            return ""; // No extension found
        }
        return originalFileName.substring(dotIndex);
    }

    public static String saveCoverFileToStorage(MultipartFile file) throws IOException {
        // Define the base directory.
        String baseDir = "backend/src/main/resources/public/EventCoverUploads";

        // Create the directory if it doesn't exist
        Path dirPath = Paths.get(baseDir);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath);
        }

        // Get the file extension from the original file name
        String fileExtension = getFileExtension(Objects.requireNonNull(file.getOriginalFilename()));

        // Construct file path with userId
        String newFileName = "Cover" + GetRecentTime() + fileExtension;
        Path filePath = dirPath.resolve(newFileName);
//        int counter = 1;
//        while (Files.exists(filePath)) {
//            newFileName = newFileName + "_" + counter + fileExtension;
//            filePath = dirPath.resolve(newFileName);
//            counter++;
//        }


        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Return the path or URL. Here we return the relative path, but with forward slashes.
        return "http://localhost:8080/EventCoverUploads/" + newFileName;

    }
    public static String saveFileToStorage(MultipartFile file, String originalFileName) throws IOException {
        // Define the base directory.
        String baseDir = "uploads";

        // Create the directory if it doesn't exist
        Path dirPath = Paths.get(baseDir);
        if (!Files.exists(dirPath)) {
            Files.createDirectories(dirPath);
        }

        // Get the file extension from the original file name
        String fileExtension = getFileExtension(Objects.requireNonNull(file.getOriginalFilename()));

        // Construct file path with userId
        String newFileName = originalFileName + fileExtension;
        Path filePath = dirPath.resolve(newFileName);

        // Check for file name collision and adjust the file name if necessary
        int counter = 1;
        while (Files.exists(filePath)) {
            newFileName = originalFileName + "_" + counter + fileExtension;
            filePath = dirPath.resolve(newFileName);
            counter++;
        }

        // Save the file to the file system
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Return the path or URL. Here we return the relative path.
        return filePath.toString();
    }

}
