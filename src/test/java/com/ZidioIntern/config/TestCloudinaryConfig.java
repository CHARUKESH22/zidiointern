package com.ZidioIntern.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import com.cloudinary.Cloudinary;
import java.util.HashMap;

@TestConfiguration
public class TestCloudinaryConfig {
    
    @Bean
    public Cloudinary cloudinaryTest() {
        // Create a mock Cloudinary instance for tests
        return new Cloudinary(new HashMap<String, String>() {{
            put("cloud_name", "test_cloud_name");
            put("api_key", "test_api_key");
            put("api_secret", "test_api_secret");
        }});
    }
}