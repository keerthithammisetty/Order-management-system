package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.damaged_products;
import com.example.demo.repository.damaged_productsrepository;
@Service

public class damaged_productssevice {
	@Autowired
	damaged_productsrepository repo;
	public String add12(damaged_products p) {
		repo.save(p);
		return "data added";
		
	}
	public List<damaged_products>getall12(){
		return repo.findAll();
	}

}
