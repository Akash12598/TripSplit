package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.UserProfile;

public interface UserProfile_Repo extends JpaRepository<UserProfile, String>
{

    // only active users
    List<UserProfile> findByIsDeletedFalse();

    // find using profileId
    Optional<UserProfile> findByProfileId(String profileId);

}