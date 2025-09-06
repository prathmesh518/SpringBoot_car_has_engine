package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Engine;

public interface EngineJpa extends JpaRepository<Engine, Integer>{

}
