package com.example.demo.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Car;
import com.example.demo.entity.Engine;
import com.example.demo.repository.CarJpa;
import com.example.demo.repository.EngineJpa;

@Repository
public class EngineDao {

	@Autowired
	EngineJpa ejpa;
	
	@Autowired
	CarJpa cjpa;
	public void createEngine(int id,Engine e) {
		// TODO Auto-generated method stub
		Optional<Car> opt = cjpa.findById(id);
		if(opt.isPresent()) {
			Car car = opt.get();
			car.setE(e);
			ejpa.save(e);
		}
	}

}
