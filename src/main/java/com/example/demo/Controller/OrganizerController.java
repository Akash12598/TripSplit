package com.example.demo.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Organizer;
import com.example.demo.services.OrganizerServices;

@RestController
public class OrganizerController 
{
	@Autowired
	OrganizerServices o1;
	
	
	@PostMapping("/CreateOrganizerTrip")
	public ResponseEntity<String> CreateTrips(@RequestBody Organizer s1)
	{
		o1.CreateTrip(s1);
		return ResponseEntity.ok("SuccesFully Created Trip By Oranizer");
	}
	
	
	@GetMapping("/GetOrganizerTrips")
	public List<Map<String,Object>>GetTrips()
	{
		return o1.getOrganizerTrips();
	}
	
	

	
	
}