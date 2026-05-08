package com.example.demo.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Trips;

import com.example.demo.services.Tripservices;


@RestController
@CrossOrigin(origins = "*")
public class TripController	
{
	@Autowired
	Tripservices u1;


	 @PostMapping("/CreateTrip")
	    public ResponseEntity<?> createTrip(
	            @RequestBody Trips t1)
	    {
	        try
	        {
	            u1.createtrip(t1);

	            return ResponseEntity.ok(
	                    "Trip Successfully Created");
	        }
	        catch (Exception e)
	        {
	            return ResponseEntity.badRequest()
	                    .body(e.getMessage());
	        }
	    }


    @GetMapping("/getTrips")
    public List<Map<String, Object>> getTrips() {
    
        return u1.getCustomTrips();
    }

   
}
