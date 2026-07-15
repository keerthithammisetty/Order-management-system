package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.batch_details;
import com.example.demo.repository.batch_detailsrepository;

@Service
public class batch_detailsservice {
	@Autowired
	batch_detailsrepository repo;
	public String add18(batch_details b) {
		repo.save(b);
		return "data added";
		
	}
	public List<batch_details>getall18(){
		return repo.findAll();
	}

}
