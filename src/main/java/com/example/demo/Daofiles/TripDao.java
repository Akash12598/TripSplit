package com.example.demo.Daofiles;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Trips;
import com.example.demo.Repository.TripRepo;
import com.example.demo.services.ImageService;
import com.example.demo.services.Tripservices;

@Service
public class TripDao implements Tripservices
{
	@Autowired
	TripRepo tt;
	@Autowired
	ImageService imageService;

	@Override
	public void createtrip(Trips t1) throws Exception
	{
	    String imageUrl =
	            imageService.generateImage(
	                    t1.getDestination());

	    t1.setImageurl(imageUrl);

	    tt.save(t1);
	}

	@Override
	public List<Map<String, Object>> getCustomTrips() 
	{List<Trips> trips = tt.findAll();

    return trips.stream().map(t -> 
    {
        Map<String, Object> map = new HashMap<>();
        map.put("grouptype",t.getGrouptype());
        map.put("budget", t.getBudget());
        map.put("destination", t.getDestination());
        map.put("origincity",t.getOrigincity());
        map.put("groupsize",t.getGroupsize());
        map.put("StartDate", t.getStartdt());
        map.put("imageurl", t.getImageurl());
        return map;
    })
    		.toList();
	
	}

}
