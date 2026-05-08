package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.DestinationImage;

public interface DestinationImageRepository
extends JpaRepository<DestinationImage, Long> 
{
DestinationImage findTopByDestinationAndActiveTrue(String destination);
}
