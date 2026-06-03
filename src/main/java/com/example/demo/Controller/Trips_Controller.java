package com.example.demo.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Entity.Trips;
import com.example.demo.services.Jwt_Token_Service;
import com.example.demo.services.Trips_Services;

@RestController
public class Trips_Controller
{

    @Autowired
    private Trips_Services s1;
    
    @Autowired
    private Jwt_Token_Service jwtService;

    @Autowired
    private Trips_Services tripService;

    @PostMapping("/CreateTrip")
    public ResponseEntity<?> createTrip(
            @RequestHeader("Authorization")
            String authHeader,

            @RequestBody Trips trip)
    {
        String token =
                authHeader.substring(7);

        String userId =
                jwtService.extractUserId(token);

        tripService.CreateTrip(
                trip,
                userId);

        return ResponseEntity.ok(
                "Trip Created Successfully");
    }


    @PutMapping("/UpdateTrip/{tripId}")
    public ResponseEntity<?> UpdateTrip(@PathVariable String tripId, @RequestBody Trips trips)
    {
        try
        {
            Trips updated = s1.UpdateTrip(tripId, trips);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) 
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } 
        catch (Exception e) 
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    @DeleteMapping("/DeleteTrip/{tripId}")
    public ResponseEntity<?> DeleteTrip(@PathVariable String tripId)
    {
        try
        {
            s1.DeleteTrip(tripId);
            return ResponseEntity.ok("Trip Deleted Successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/GetTrip/{tripId}")
    public ResponseEntity<?> GetTrip(@PathVariable String tripId)
    {
        try 
        {
            Trips trip = s1.GetTripById(tripId);
            if (trip == null)
            {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Trip not found or has been deleted");
            }
            return ResponseEntity.ok(trip);
        } 
        catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/GetAllTrips")
    public ResponseEntity<?> GetAllTrips()
    {
        try 
        {
            List<Trips> trips = s1.GetAllActiveTrips();
            return ResponseEntity.ok(trips);
        } 
        catch (Exception e) 
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }
}