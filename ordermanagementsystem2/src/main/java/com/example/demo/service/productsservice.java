package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.products;
import com.example.demo.repository.productsrepository;
@Service

public class productsservice {
	@Autowired
	productsrepository repo;
	public String add(products p) {
		repo.save(p);
		return "data added";
		
	}
	public List<products>getall(){
		return repo.findAll();
	}

}




