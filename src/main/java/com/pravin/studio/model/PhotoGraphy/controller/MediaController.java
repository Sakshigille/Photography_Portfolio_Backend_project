package com.pravin.studio.model.PhotoGraphy.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.pravin.studio.model.PhotoGraphy.entity.Media;
import com.pravin.studio.model.PhotoGraphy.service.MediaService;

@RestController
@RequestMapping("/api/media")
@CrossOrigin("http://localhost:4200")
public class MediaController {
	
	private final MediaService mediaService;

    public MediaController(MediaService mediaService) {
        this.mediaService = mediaService;
    }

    @PostMapping("/upload")
    public ResponseEntity<Media> uploadMedia(@RequestParam("file") MultipartFile file,
                                             @RequestParam("type") String type) {
        try {
            Media media = mediaService.uploadFile(file, type);
            return ResponseEntity.ok(media);
        } catch (IOException e) {
            return ResponseEntity.status(500).body(null);
        }
    }

    @GetMapping
    public ResponseEntity<List<Media>> getAllMedia() {
        return ResponseEntity.ok(mediaService.getAllMedia());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMedia(@PathVariable Long id) {
        boolean deleted = mediaService.deleteMedia(id);
        return deleted ? ResponseEntity.ok("Deleted Successfully") :
                         ResponseEntity.status(500).body("Failed to Delete");
    }

}
