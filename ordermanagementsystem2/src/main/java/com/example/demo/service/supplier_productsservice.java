package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.supplier_products;
import com.example.demo.repository.supplier_productsrepository;
@Service

public class supplier_productsservice {
	@Autowired
	supplier_productsrepository repo;
	public String add8(supplier_products i) {
		repo.save(i);
		return "data added";
		
	}
	public List<supplier_products>getall8(){
		return repo.findAll();
	}

}
