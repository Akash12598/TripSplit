package com.example.demo.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.UserProfile;

public interface UserProfile_Services
{

    public void Register(UserProfile u1, MultipartFile image);

    public List<UserProfile> Allinfo();

    public void delete(String profileId);
    
    public UserProfile updateProfile(
            String profileId,
            String fullname,
            String bio,
            String email,
            String gender,
            MultipartFile image
    );

}