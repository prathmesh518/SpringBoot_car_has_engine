package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Car;
import com.example.demo.service.CarService;
import com.example.demo.util.ResponseStructure;

@RestController
@RequestMapping("/car")
public class CarController {

	@Autowired 
	CarService cser;
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Car>> createCar(@RequestBody Car c) {
		return cser.createCar(c);
	}
}
