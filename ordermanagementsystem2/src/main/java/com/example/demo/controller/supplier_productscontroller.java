package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.supplier_products;
import com.example.demo.service.supplier_productsservice;
@RestController
@RequestMapping("/api/v1")

public class supplier_productscontroller {
	@Autowired
	supplier_productsservice service;
	 @PostMapping("/add8")
		public String add7(@RequestBody supplier_products s) {
			return service.add8(s);
		}
		@GetMapping("/getall7")
		public List<supplier_products>getall8(){
			return service.getall8();
			
		}

}
