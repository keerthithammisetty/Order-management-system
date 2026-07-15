package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.models.suppliers;
import com.example.demo.service.suppliersservice;
@RestController
@RequestMapping("/api/v1")

public class supplierscontroller {
	@Autowired
	suppliersservice service;
	 @PostMapping("/add7")
		public String add7(@RequestBody suppliers s) {
			return service.add7(s);
		}
		@GetMapping("/getall7")
		public List<suppliers>getall7(){
			return service.getall7();
			
		}

}
