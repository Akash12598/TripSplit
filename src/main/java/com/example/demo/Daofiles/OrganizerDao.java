package com.example.demo.Daofiles;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Organizer;
import com.example.demo.Repository.OrganizerRepo;
import com.example.demo.services.OrganizerServices;

@Service
public class OrganizerDao implements OrganizerServices 
{
	@Autowired
	OrganizerRepo r1;

	@Override
	public void CreateTrip(Organizer o1) 
	{
		r1.save(o1);
	}

	@Override
	public List<Map<String, Object>> getOrganizerTrips() 
	{
	    List<Organizer> trips = r1.findAll();

	    return trips.stream().map(t -> 
	    {
	        Map<String, Object> map = new HashMap<>();
	        
	        map.put("Cost", t.getTotalcost());
	        map.put("title", t.getTitle());  
	        map.put("origincity", t.getOrigincity());
	        map.put("Destination",t.getDestination());
	        map.put("Days",t.getDayplan());
	        map.put("OrganizerName", t.getOrganizerName());
	        return map;
	    }).toList();   
	}

	
	
}  