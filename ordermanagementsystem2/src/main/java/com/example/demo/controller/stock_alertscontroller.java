package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.stock_alerts;
import com.example.demo.service.stock_alertsservice;
@RestController
@RequestMapping("/api/v1")


public class stock_alertscontroller {
	@Autowired
	stock_alertsservice service;
	 @PostMapping("/add9")
		public String add9(@RequestBody stock_alerts s) {
			return service.add9(s);
		}
		@GetMapping("/getall9")
		public List<stock_alerts>getall9(){
			return service.getall9();
			
		}

}
