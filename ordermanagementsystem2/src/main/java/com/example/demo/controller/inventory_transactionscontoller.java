package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.inventory_transactions;
import com.example.demo.service.inventory_transactionsservice;
@RestController
@RequestMapping("/api/v1")

public class inventory_transactionscontoller {
	@Autowired
	inventory_transactionsservice service;
	 @PostMapping("/add6")
		public String add6(@RequestBody inventory_transactions w) {
			return service.add6(w);
		}
		@GetMapping("/getall6")
		public List<inventory_transactions>getall6(){
			return service.getall6();
			
		}


}
