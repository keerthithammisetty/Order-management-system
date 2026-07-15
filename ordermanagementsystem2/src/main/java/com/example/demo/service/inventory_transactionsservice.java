package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.inventory_transactions;
import com.example.demo.repository.inventory_transactionsrepository;
@Service

public class inventory_transactionsservice {
	@Autowired
	inventory_transactionsrepository repo;
	public String add6(inventory_transactions i) {
		repo.save(i);
		return "data added";
		
	}
	public List<inventory_transactions>getall6(){
		return repo.findAll();
	}


}
