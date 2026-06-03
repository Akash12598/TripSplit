package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Trips;

public interface Trips_Repo extends JpaRepository<Trips,String>
{
    java.util.List<Trips> findByDeletedAtIsNull();
}
