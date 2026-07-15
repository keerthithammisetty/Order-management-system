package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.stock_alerts;
import com.example.demo.repository.stock_alertsrepository;
@Service

public class stock_alertsservice {
	@Autowired
	stock_alertsrepository repo;
	public String add9(stock_alerts s) {
		repo.save(s);
		return "data added";
		
	}
	public List<stock_alerts>getall9(){
		return repo.findAll();
	}


}
