package com.example.demo.services;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cloudinary.Cloudinary;
import com.example.demo.Entity.DestinationImage;
import com.example.demo.Repository.DestinationImageRepository;


@Service
public class ImageService {

    @Autowired
    private Cloudinary cloudinary;

    @Autowired
    private DestinationImageRepository repository;

    // 🔥 MAIN METHOD (CACHE + AI FALLBACK)
    public String generateImage(String destination) throws Exception {

        // 1️⃣ CHECK DB FIRST
        DestinationImage existing =
                repository.findTopByDestinationAndActiveTrue(destination);

        if (existing != null) {
            return existing.getImageUrl(); // DB HIT (NO AI CALL)
        }

        // 2️⃣ IF NOT EXISTS → GENERATE IMAGE
        String url = createAIImage(destination);

        // 3️⃣ SAVE TO DB
        DestinationImage img = new DestinationImage();
        img.setDestination(destination);
        img.setImageUrl(url);
        img.setActive(true);
        img.setAiGenerated(true);
        img.setVersion(1);

        repository.save(img);

        return url;
    }

    // 🔥 ACTUAL AI IMAGE GENERATION (YOUR ORIGINAL LOGIC)
    private String createAIImage(String destination) throws Exception {

        String prompt =
                "Beautiful travel destination of "
                + destination
                + ", cinematic lighting, ultra realistic, 4k, mountains, nature, no humans, no text";

        String encodedPrompt =
                URLEncoder.encode(prompt, StandardCharsets.UTF_8);

        String apiUrl =
                "https://image.pollinations.ai/prompt/" + encodedPrompt;

        URL url = new URL(apiUrl);

        HttpURLConnection connection =
                (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("GET");

        InputStream inputStream =
                connection.getInputStream();

        File file = File.createTempFile("trip_image", ".jpg");

        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(inputStream.readAllBytes());
        }

        Map uploadResult =
                cloudinary.uploader().upload(file, Map.of(
                        "folder", "splittrip"
                ));

        file.delete();

        return uploadResult.get("secure_url").toString();
    }

    // 😡 DISLIKE → REGENERATE IMAGE
    public String regenerateImage(String destination) throws Exception {

        DestinationImage old =
                repository.findTopByDestinationAndActiveTrue(destination);

        if (old != null) {
            old.setActive(false);
            repository.save(old);
        }

        String url = createAIImage(destination);

        DestinationImage img = new DestinationImage();
        img.setDestination(destination);
        img.setImageUrl(url);
        img.setActive(true);
        img.setAiGenerated(true);
        img.setVersion(old == null ? 1 : old.getVersion() + 1);

        repository.save(img);

        return url;
    }

    // 📤 MANUAL IMAGE UPLOAD SUPPORT
    public String saveManualImage(String destination, String cloudUrl) {

        DestinationImage old =
                repository.findTopByDestinationAndActiveTrue(destination);

        if (old != null) {
            old.setActive(false);
            repository.save(old);
        }

        DestinationImage img = new DestinationImage();
        img.setDestination(destination);
        img.setImageUrl(cloudUrl);
        img.setActive(true);
        img.setAiGenerated(false);

        repository.save(img);

        return cloudUrl;
    }
}