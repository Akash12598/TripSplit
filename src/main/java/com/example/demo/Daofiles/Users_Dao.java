package com.example.demo.Daofiles;
import com.example.demo.services.Jwt_Token_Service;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.UserProfile;
import com.example.demo.Entity.Users;
import com.example.demo.Enums_Files.Acount_status;
import com.example.demo.Repository.UserProfile_Repo;
import com.example.demo.Repository.UsersRepo;
import com.example.demo.services.Users_Services;

@Service
public class Users_Dao implements Users_Services
{

    @Autowired
    private UserProfile_Repo profileRepo;

    @Autowired
    private UsersRepo usersRepo;
    
    @Autowired
    private Jwt_Token_Service jwtService;

    @Override
    public Map<String, Object> UserLogin(Long phoneNumber)
    {
        Map<String, Object> response = new HashMap<>();
        // FIND USER FROM PROFILE TABLE
        Optional<UserProfile> profile =
                profileRepo.findByPhoneNumber(phoneNumber);
        
        if(profile.isPresent())
        {
            UserProfile existingUser = profile.get();
            Users user = new Users();
            user.setUserId(existingUser.getUserId());
            user.setPhoneNumber(existingUser.getPhoneNumber());
            user.setCreatedAt(existingUser.getCreatedAt());
            user.setUpdatedAt(existingUser.getUpdatedAt());
            user.setDeletedAt(existingUser.getDeletedAt());
            user.setIs_phone_verified(true);
            if(existingUser.getDeletedAt() != null)
            {
                user.setAcStatus(Acount_status.Unactive);
            }
            else
            {
                user.setAcStatus(Acount_status.Active);
            }
            user.setLast_login_At(LocalDateTime.now());
            usersRepo.save(user);
          String token = jwtService.generateToken(existingUser.getUserId());
            
            
            // RESPONSE
            response.put("message", "LOGIN SUCCESSFUL");
            response.put("userId", existingUser.getUserId());
            response.put("token", token);
            response.put("userId", existingUser.getUserId());
            response.put("fullName", existingUser.getFullName());
            response.put("username", existingUser.getUsername());
            response.put("gender", existingUser.getGender());
            response.put("dateOfBirth", existingUser.getDateOfBirth());
            response.put("profileImageUrl", existingUser.getProfileImageUrl());
            response.put("bio", existingUser.getBio());
            response.put("city", existingUser.getCity());
            response.put("state", existingUser.getState());
            response.put("country", existingUser.getCountry());
            response.put("trustScore", existingUser.getTrustScore());
            response.put("totalTripsCompleted", existingUser.getTotalTripsCompleted());
            response.put("phoneNumber", existingUser.getPhoneNumber());
            return response;
           
            
        }
        response.put("message", "MOBILE NUMBER NOT REGISTERED");	
        return response;
    }
}