package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.inventory_adjustments;
import com.example.demo.repository.inventory_adjustmentsrepository;
@Service

public class inventory_adjustmentsservice {
	@Autowired
	inventory_adjustmentsrepository repo;
	public String add11(inventory_adjustments p) {
		repo.save(p);
		return "data added";
		
	}
	public List<inventory_adjustments>getall11(){
		return repo.findAll();
	}


}
