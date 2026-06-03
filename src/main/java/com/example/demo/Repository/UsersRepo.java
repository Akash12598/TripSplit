package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.Entity.Users;

public interface UsersRepo extends JpaRepository<Users,String>
{
    @Query(value = "SELECT * FROM users ORDER BY last_login_at DESC LIMIT 1", nativeQuery = true)
    Users findLatestLoggedInUser();
}
