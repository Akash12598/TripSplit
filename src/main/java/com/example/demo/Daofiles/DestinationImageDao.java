package com.example.demo.Daofiles;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.DestinationImage;
import com.example.demo.Repository.DestinationImageRepository;

@Repository
public class DestinationImageDao {

    @Autowired
    private DestinationImageRepository repository;

    public DestinationImage getActiveImage(String destination) {
        return repository.findTopByDestinationAndActiveTrue(destination);
    }

    public DestinationImage save(DestinationImage img) {
        return repository.save(img);
    }

    public void saveAndFlush(DestinationImage img) {
        repository.save(img);
    }
}