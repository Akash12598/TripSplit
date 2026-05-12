package com.example.demo.Controller;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.UserProfile;
import com.example.demo.services.UserProfile_Services;

@RestController
@CrossOrigin(origins = "*")
public class UserProfile_Controller
{

    @Autowired
    UserProfile_Services u1;

    @PostMapping("/Userregister")
    public ResponseEntity<Map<String, String>> register(

            @RequestParam("fullname") String fullname,
            @RequestParam("username") String username,
            @RequestParam("gender") String gender,
            @RequestParam("date_of_birth") Date dob,
            @RequestParam("email") String email,
            @RequestParam("bio") String bio,
            @RequestParam("city") String city,
            @RequestParam("state") String state,
            @RequestParam("country") String country,
            @RequestParam("phone_number") Long phone_number,
            @RequestParam("profile_image_url") MultipartFile image

    ) 
    {

        UserProfile user = new UserProfile();
        user.setFullName(fullname);
        user.setUsername(username);
        user.setGender(gender);
        user.setDateOfBirth(dob);
        user.setEmail(email);
        user.setBio(bio);
        user.setCity(city);
        user.setState(state);
        user.setCountry(country);
        user.setPhoneNumber(phone_number);
        user.setTrustScore(0);
        user.setTotalTripsCompleted(0);

        u1.Register(user, image);

        Map<String, String> response = new HashMap<>();

        response.put("message", "User Registered Successfully");

        return ResponseEntity.ok(response);
    }

    @GetMapping("/UserShow")
    public List<UserProfile> show()
    {
        return u1.Allinfo();
    }

    @DeleteMapping("/User/Delete/{profileId}")
    public ResponseEntity<String> Delete(@PathVariable String profileId)
    {

        u1.delete(profileId);
        return ResponseEntity.ok("User Account Disabled Successfully");

    }
    
    @PutMapping("/updateProfile/{profileId}")
    public ResponseEntity<Map<String, String>>
    updateProfile(

            @PathVariable String profileId,
            @RequestParam("fullname")
            String fullname,
            @RequestParam("bio")
            String bio,
            @RequestParam("email")
            String email,
            @RequestParam("gender")
            String gender,
            @RequestParam(
                    value = "profile_image_url",
                    required = false)

            MultipartFile image
    )
    {
        u1.updateProfile(

                profileId,

                fullname,

                bio,

                email,

                gender,

                image
        );

        Map<String, String> response =
                new HashMap<>();

        response.put(
                "message",
                "Profile Updated Successfully"
        );

        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/UserLogin")
    public ResponseEntity<?> login(

            @RequestParam("phone_number")
            Long phoneNumber
    )
    {
        UserProfile user =
                u1.UserLogin(phoneNumber);

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "message",
                "Login Successful"
        );

        response.put(
                "user",
                user
        );

        return ResponseEntity.ok(response);
    }

}