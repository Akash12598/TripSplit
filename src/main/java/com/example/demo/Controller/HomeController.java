package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Trips;
import com.example.demo.Entity.Userss;
import com.example.demo.services.UserssServices;

@RestController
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
	
	@PostMapping("/Register")
	public ResponseEntity<String> Register(@RequestBody Userss u2)
	{
		u1.Register(u2);
		return ResponseEntity.ok("Register Succesfull");
	}

	@GetMapping("/Show")
	public List<Userss>three()
	{
		List<Userss>l1=u1.Allinfo();
		return l1;
		
	}
	
	@DeleteMapping("/Delete/{id}")
	public ResponseEntity<String> Delete(@PathVariable int id)
	{
		u1.delete(id);
		return ResponseEntity.ok("Record Deleted");
	}
	
	
	
	
	
	
}
