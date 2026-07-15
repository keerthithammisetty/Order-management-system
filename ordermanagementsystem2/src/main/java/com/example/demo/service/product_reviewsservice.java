package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.product_pricing_history;
import com.example.demo.models.product_reviews;
import com.example.demo.repository.product_reviewsrepository;

@Service
public class product_reviewsservice {
@Autowired
product_reviewsrepository repo;
public String add13(product_reviews p) {
	repo.save(p);
	return "data added";
	
}
public List<product_reviews>getall13S(){
	return repo.findAll();
}
}
