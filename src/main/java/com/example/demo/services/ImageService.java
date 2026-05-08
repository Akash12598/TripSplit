package com.example.demo.services;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.Base64;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.cloudinary.Cloudinary;

@Service
public class ImageService
{
    @Autowired
    private Cloudinary cloudinary;

    @Value("${gemini.api.key}")
    private String openAiKey;

    public String generateImage(String destination) throws Exception
    {
        String prompt =
            "A real travel photograph of "
            + destination
            + ", famous places and natural beauty of "
            + destination
            + ", DSLR photography, realistic lighting, realistic sky, natural colors, travel magazine style, no cartoon, no text, no watermark";

        RestTemplate restTemplate =
                new RestTemplate();

        HttpHeaders headers =
                new HttpHeaders();

        headers.setContentType(
                MediaType.APPLICATION_JSON);

        headers.setBearerAuth(openAiKey);

        JSONObject body =
                new JSONObject();

        body.put("model", "gpt-image-1");

        body.put("prompt", prompt);

        body.put("size", "1024x1024");

        JSONObject quality =
                new JSONObject();

        HttpEntity<String> request =
                new HttpEntity<>(
                        body.toString(),
                        headers);

        ResponseEntity<String> response =
                restTemplate.postForEntity(
                        "https://api.openai.com/v1/images/generations",
                        request,
                        String.class);

        JSONObject json =
                new JSONObject(
                        response.getBody());

        JSONArray data =
                json.getJSONArray("data");

        String b64 =
                data.getJSONObject(0)
                        .getString("b64_json");

        byte[] imageBytes =
                Base64.getDecoder()
                        .decode(b64);

        File file =
                File.createTempFile(
                        "trip",
                        ".png");

        try(FileOutputStream fos =
                    new FileOutputStream(file))
        {
            fos.write(imageBytes);
        }

        Map uploadResult =
                cloudinary.uploader().upload(
                        file,
                        Map.of(
                                "folder",
                                "splittrip"));

        file.delete();

        return uploadResult
                .get("secure_url")
                .toString();
    }
}