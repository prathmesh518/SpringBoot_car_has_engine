package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Engine;
import com.example.demo.service.EngineService;
import com.example.demo.util.ResponseStructure;

@RestController
@RequestMapping("/engine")
public class EngineController {

	@Autowired
	EngineService eser;
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Engine>> createEngine(@RequestParam int id,@RequestBody Engine e) {
		return eser.createEngine(id, e);
	}
}
