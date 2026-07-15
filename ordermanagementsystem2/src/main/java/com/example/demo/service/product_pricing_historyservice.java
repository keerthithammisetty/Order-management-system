package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.product_pricing_history;
import com.example.demo.repository.product_pricing_historyrepository;
@Service

public class product_pricing_historyservice {
	@Autowired
	product_pricing_historyrepository repo;
	public String add10(product_pricing_history p) {
		repo.save(p);
		return "data added";
		
	}
	public List<product_pricing_history>getall10(){
		return repo.findAll();
	}

}
