package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.services.ImageService;

@RestController
public class ImageController 
{

	@Autowired
    private ImageService service;

    // 🔥 GET IMAGE (CACHE + AI fallback)
    @GetMapping("/{destination}")
    public String getImage(@PathVariable String destination) throws Exception {
        return service.generateImage(destination);
    }

    // 😡 DISLIKE → regenerate
    @PostMapping("/regenerate/{destination}")
    public String regenerate(@PathVariable String destination) throws Exception {
        return service.regenerateImage(destination);
    }

    // 📤 manual upload
    @PostMapping("/upload")
    public String upload(@RequestParam String destination,
                         @RequestParam String imageUrl) {

        return service.saveManualImage(destination, imageUrl);
    }
}
