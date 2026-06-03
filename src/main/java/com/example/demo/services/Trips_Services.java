package com.example.demo.services;

import com.example.demo.Entity.Trips;

public interface Trips_Services 
{
	 void CreateTrip(Trips trip, String userId);

	    Trips UpdateTrip(String tripId, Trips trip);

	    void DeleteTrip(String tripId);

	    Trips GetTripById(String tripId);
	    
	public java.util.List<Trips> GetAllActiveTrips();
}
