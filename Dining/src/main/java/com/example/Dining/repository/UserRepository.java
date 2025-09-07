package com.example.Dining.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Dining.model.User;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
    Boolean existsByName(String name);

    
} 
