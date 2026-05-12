package com.example.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.UserProfile;

public interface UserProfile_Repo extends JpaRepository<UserProfile, String>
{    
	//for check phone and username are unique 
    Optional<UserProfile> findByPhoneNumber(Long phoneNumber);

	Optional<UserProfile> findByUsername(String username);

	// only active users
    List<UserProfile> findByIsDeletedFalse();

    // find using profileId for update data
    Optional<UserProfile> findByProfileId(String profileId);
    
}