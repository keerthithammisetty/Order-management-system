package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.inventory;
import com.example.demo.repository.inventoryrepository;
@Service

public class inventoryservice {
	@Autowired
	inventoryrepository repo;
	public String add3(inventory i) {
		repo.save(i);
		return "data added";
		
	}
	public List<inventory>getall3(){
		return repo.findAll();
	}

}
