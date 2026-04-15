package com.example.recruitment.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.recruitment.model.Producer;

public interface ProducerRepository extends JpaRepository<Producer, UUID>{
    Producer findByName(String name);
}
