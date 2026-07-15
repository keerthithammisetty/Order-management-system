package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.products;
import com.example.demo.models.reorder_requests;
import com.example.demo.repository.reorder_requestsrepository;

@Service
public class reorder_requestsservice {
	@Autowired
	reorder_requestsrepository repo;
	public String add17(reorder_requests r) {
		repo.save(r);
		return "data added";
		
	}
	public List<reorder_requests>getall17(){
		return repo.findAll();
	}

}
