package com.example.demo.Config;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cloudinary.Cloudinary;

@Configuration
public class CloudinaryConfig
{
    @Value("${cloudinary.cloud-name}")
    private String cloudName;

    @Value("${cloudinary.api-key}")
    private String apiKey;

    @Value("${cloudinary.api-secret}")
    private String apiSecret;

    @Bean
    public Cloudinary cloudinary()
    {
        Map<String, String> config = new HashMap<>();

        config.put("cloud_name", "dp2wpckmo");
        config.put("api_key", "163862486828768");
        config.put("api_secret", "lsLn3wqt1OGfyqVhTYoijojDM74");

        return new Cloudinary(config);
    }
}
