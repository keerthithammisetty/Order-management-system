package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.product_tag_mapping;
import com.example.demo.service.product_tag_mappingservice;

@RestController
@RequestMapping("/api/v1")

public class product_tag_mappingcontroller {
	@Autowired
	product_tag_mappingservice service;
	@PostMapping("/add15")
	public String add15(@RequestBody product_tag_mapping p) {
		return service.add15(p);
	}
	@GetMapping("/getall15")
	public List<product_tag_mapping>getall15(){
		return service.getall15();
		
	}

}
