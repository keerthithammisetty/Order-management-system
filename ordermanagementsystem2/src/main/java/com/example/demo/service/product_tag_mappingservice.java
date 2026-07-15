package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.product_tag_mapping;
import com.example.demo.models.product_tags;
import com.example.demo.repository.product_tag_mappingrepository;
@Service
public class product_tag_mappingservice {
	@Autowired
	product_tag_mappingrepository repo;
	public String add15(product_tag_mapping p) {
		repo.save(p);
		return "data added";
		
	}
	public List<product_tag_mapping>getall15(){
		return repo.findAll();
	}
	

}
