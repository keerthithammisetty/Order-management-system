package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.warehouses;
import com.example.demo.service.warehousesservice;
@RestController
@RequestMapping("/api/v1")

public class warehousescontoller {
	@Autowired
	warehousesservice service;
	 @PostMapping("/add4")
		public String add4(@RequestBody warehouses i) {
			return service.add4(i);
		}
		@GetMapping("/getall4")
		public List<warehouses>getall4(){
			return service.getall4();
			
		}


}
