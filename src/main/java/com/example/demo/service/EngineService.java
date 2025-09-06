package com.example.demo.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dao.EngineDao;
import com.example.demo.entity.Engine;
import com.example.demo.util.ResponseStructure;

@Service
public class EngineService {

	@Autowired
	EngineDao edao;
	
	public ResponseEntity<ResponseStructure<Engine>> createEngine(int id,Engine e) {
		// TODO Auto-generated method stub
		edao.createEngine(id,e);
		ResponseStructure<Engine> res=new ResponseStructure<Engine>();
		res.setData(e);
		res.setMessage("Added");
		res.setStatuscode(HttpStatus.ACCEPTED.value());
		res.setLaocaldatetime(LocalDateTime.now());
		ResponseEntity<ResponseStructure<Engine>> re=new ResponseEntity<ResponseStructure<Engine>>(res,HttpStatus.ACCEPTED);
		return re;
	}

	
}
