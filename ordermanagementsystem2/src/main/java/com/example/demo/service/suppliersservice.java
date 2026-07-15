package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.suppliers;
import com.example.demo.repository.suppliersrepository;
@Service

public class suppliersservice {
	@Autowired
	suppliersrepository repo;
	public String add7(suppliers i) {
		repo.save(i);
		return "data added";
		
	}
	public List<suppliers>getall7(){
		return repo.findAll();
	}


}
