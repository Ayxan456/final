package com.example.finalshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.finalshop.entity.ContactMessageEntity;

public interface ContactRepository extends JpaRepository<ContactMessageEntity, Long> {
}
