package com.example.demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Car;
import com.example.demo.repository.CarJpa;

@Repository
public class CarDao {

	@Autowired
	CarJpa cjpa;
	public Car createCar(Car c) {
		// TODO Auto-generated method stub
		return cjpa.save(c);
	}

	
}
