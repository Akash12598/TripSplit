package com.example.demo.services;

import java.util.List;
import java.util.Map;

import com.example.demo.Entity.Organizer;

public interface OrganizerServices 
{
	public void CreateTrip(Organizer o1);
	
	public List<Map<String,Object>>getOrganizerTrips();


}
