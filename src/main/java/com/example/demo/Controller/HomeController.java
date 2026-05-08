package com.example.demo.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Entity.Trips;
import com.example.demo.Entity.Userss;
import com.example.demo.services.UserssServices;

@RestController
@CrossOrigin(origins = "*")
public class HomeController 
{
	@Autowired
	UserssServices u1;
	
	@RequestMapping("/")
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
	        @RequestParam("email") String email,
	        @RequestParam("phone") String phone,
	        @RequestParam("dob") String dob,
	        @RequestParam("gender") String gender,
	        @RequestParam("username") String username,
	        @RequestParam("langauge") String langauge,
	        @RequestParam("image") MultipartFile image)
	{
	    Userss user = new Userss();

	    user.setFullname(fullname);
	    user.setEmail(email);
	    user.setPhone(phone);
	    user.setDob(dob);
	    user.setGender(gender);
	    user.setUsername(username);
	    user.setLangauge(langauge);

	    u1.Register(user, image);
	    Map<String,String> response = new HashMap<>();

	    response.put(
	        "message",
	        "User Registered Successfully"
	    );


	    return ResponseEntity.ok(response);
	}

	
	    
	
	@GetMapping("/UserShow")
	public List<Userss>three()
	{
		List<Userss>l1=u1.Allinfo();
		return l1;
		
	}
	
	@DeleteMapping("/User/Delete/{id}")
	public ResponseEntity<String> Delete(@PathVariable int id)
	{
		u1.delete(id);
		return ResponseEntity.ok("Record Deleted");
	}
	
	
	
	
	
	
}
