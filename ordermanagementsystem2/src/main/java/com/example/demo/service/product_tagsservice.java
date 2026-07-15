package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.product_tags;
import com.example.demo.repository.product_tagsrepository;
@Service

public class product_tagsservice {
	@Autowired
	product_tagsrepository repo;
	public String add14(product_tags p) {
		repo.save(p);
		return "data added";
		
	}
	public List<product_tags>getall14(){
		return repo.findAll();
	}

}
