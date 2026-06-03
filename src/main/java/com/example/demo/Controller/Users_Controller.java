package com.example.demo.Controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.services.Users_Services;

@RestController

public class Users_Controller
{

    @Autowired
    Users_Services u1;

    @GetMapping("/login/{phone}")
    public ResponseEntity<Map<String, Object>> login(@PathVariable Long phone)
    {
        Map<String, Object> result = u1.UserLogin(phone);
        
        return ResponseEntity.ok(result);
    }

}