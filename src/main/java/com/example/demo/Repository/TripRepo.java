package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Trips;

public interface TripRepo extends JpaRepository<Trips,Long>
{
	

}
