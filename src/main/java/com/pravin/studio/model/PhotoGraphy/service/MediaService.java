package com.pravin.studio.model.PhotoGraphy.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path; // ✅ Correct import
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value; // ✅ Correct import
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.pravin.studio.model.PhotoGraphy.dao.MediaRepository;
import com.pravin.studio.model.PhotoGraphy.entity.Media;

@Service
public class MediaService {
	
	private final MediaRepository mediaRepository;
    private final String uploadDir;

    // ✅ Constructor-based injection ensures `uploadDir` is properly injected
    public MediaService(MediaRepository mediaRepository, @Value("${file.upload-dir}") String uploadDir) {
        this.mediaRepository = mediaRepository;
        this.uploadDir = uploadDir;
    }

    public Media uploadFile(MultipartFile file, String type) throws IOException {
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path filePath = Paths.get(uploadDir, fileName); // ✅ Use Paths.get() for Java 8 compatibility
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        Media media = new Media();
        media.setType(type);
        media.setFilename(fileName);
        media.setFileUrl("/uploads/" + fileName);
        return mediaRepository.save(media);
    }

    public List<Media> getAllMedia() {
        return mediaRepository.findAll();
    }

    public boolean deleteMedia(Long id) {
        Optional<Media> mediaOptional = mediaRepository.findById(id);
        if (mediaOptional.isPresent()) {
            Media media = mediaOptional.get();
            try {
                Files.deleteIfExists(Paths.get(uploadDir, media.getFilename())); // ✅ Corrected usage
                mediaRepository.delete(media);
                return true;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return false;
    }
}
