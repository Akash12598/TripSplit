package com.example.demo.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.UserProfile;

public interface UserProfile_Services
{

    public void Register(UserProfile u1, MultipartFile image);

    //All Users except acount deleted
    public List<UserProfile> Allinfo();

    //For Delete ac(Softly delete/Enable/Disable)
    public void delete(String profileId);
    
    //For update profile
    public UserProfile updateProfile(
            String profileId,
            String fullname,
            String bio,
            String email,
            String gender,
            MultipartFile image
    );
    
    public UserProfile UserLogin(Long phoneNumber);

}