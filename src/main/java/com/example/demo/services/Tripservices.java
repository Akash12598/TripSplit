package com.example.demo.services;

import java.util.List;
import java.util.Map;

import com.example.demo.Entity.Trips;

public interface Tripservices
{
	public void createtrip(Trips t1) throws Exception;

	
	public List<Map<String, Object>> getCustomTrips();

}
