package com.example.demo.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dao.CarDao;
import com.example.demo.entity.Car;
import com.example.demo.util.ResponseStructure;

@Service
public class CarService {

	@Autowired
	CarDao cdao;
	public ResponseEntity<ResponseStructure<Car>> createCar(Car c) {
		// TODO Auto-generated method stub
	   
		cdao.createCar(c);
		ResponseStructure<Car> res=new ResponseStructure<Car>();
		res.setData(c);
		res.setMessage("Added");
		res.setStatuscode(HttpStatus.ACCEPTED.value());
		res.setLaocaldatetime(LocalDateTime.now());
		ResponseEntity<ResponseStructure<Car>> re=new ResponseEntity<ResponseStructure<Car>>(res,HttpStatus.ACCEPTED);
		return re;
	}

	
}
