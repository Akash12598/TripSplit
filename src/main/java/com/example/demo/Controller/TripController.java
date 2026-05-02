package com.example.demo.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Trips;
import com.example.demo.services.Tripservices;


@RestController
public class TripController
{
	@Autowired
	Tripservices u1;
	
	
	@PostMapping("/CreateTrip")
	public ResponseEntity<String>CreateTrip(@RequestBody Trips t1)
	{
		u1.createtrip(t1);
		return ResponseEntity.ok("Trip Successfully Created");
	}
	
	@GetMapping("/getTrips")
    public List<Map<String, Object>> getTrips()
    {
        return u1.getCustomTrips();
    }

}
