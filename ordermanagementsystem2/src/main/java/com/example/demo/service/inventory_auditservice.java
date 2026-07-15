package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.inventory_adjustments;
import com.example.demo.models.inventory_audit;
import com.example.demo.repository.inventory_auditrepository;

@Service
public class inventory_auditservice {
	@Autowired
	inventory_auditrepository repo;
	public String add16(inventory_audit i) {
		repo.save(i);
		return "data added";
		
	}
	public List<inventory_audit>getall16(){
		return repo.findAll();
	}

}
