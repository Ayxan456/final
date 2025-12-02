package com.example.finalshop.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.finalshop.entity.UserEntity;


public interface UserRepository extends JpaRepository<UserEntity, Long> {
	// JpaRepository -> CRUD əməliyyatlarını avtomatik yaradır

    boolean existsByEmail(String email);     
    // Email olub olmadigini bxir

    boolean existsByUsername(String username);
    // Username i yoxlayir var yox

    Optional<UserEntity> findByUsername(String username);
    
    // Username i yazani tapir 
    Optional<UserEntity> findByEmail(String email);
}
