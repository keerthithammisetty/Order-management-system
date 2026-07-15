package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.warehouse_inventory;
import com.example.demo.repository.warehouse_inventoryrepository;
@Service

public class warehouse_inventoryservice {
	@Autowired
	warehouse_inventoryrepository repo;
	public String add5(warehouse_inventory w) {
		repo.save(w);
		return "data added";
		
	}
	public List<warehouse_inventory>getall5(){
		return repo.findAll();
	}
	

}
