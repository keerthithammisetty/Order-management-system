package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.warehouses;
import com.example.demo.repository.warehousesrepository;
@Service

public class warehousesservice {
	@Autowired
	warehousesrepository repo;
	public String add4(warehouses w) {
		repo.save(w);
		return "data added";
		
	}
	public List<warehouses>getall4(){
		return repo.findAll();
	}

}
