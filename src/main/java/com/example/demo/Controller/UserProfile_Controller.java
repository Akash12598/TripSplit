package com.example.demo.Controller;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.UserProfile;
import com.example.demo.services.UserProfile_Services;

@RestController
@CrossOrigin(origins = "*")
public class UserProfile_Controller 
{
	@Autowired
	UserProfile_Services u1;
	
	@RequestMapping("/Home")
	public String demo()
	{
		return "Hello World";
	}
	
	@GetMapping("/one")
	public ResponseEntity<String> one()
	{
		return ResponseEntity.ok("MAVEN START");
	}
	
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

	) {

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

	    // default values
	    user.setTrustScore("0");
	    user.setTotalTripsCompleted(0);

	    u1.Register(user, image);

	    Map<String, String> response = new HashMap<>();

	    response.put("message", "User Registered Successfully");

	    return ResponseEntity.ok(response);
	}
	
	
	
	@GetMapping("/UserShow")
	public List<UserProfile>three()
	{
		List<UserProfile>l1=u1.Allinfo();
		return l1;
		
	}
	
	@DeleteMapping("/User/Delete/{profileId}")
	public ResponseEntity<String> Delete(@PathVariable String profileId)
	{
	    u1.delete(profileId);

	    return ResponseEntity.ok("User Account Disabled Successfully");
	}
	

}
