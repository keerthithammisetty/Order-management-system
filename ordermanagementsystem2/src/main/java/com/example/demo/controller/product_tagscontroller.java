package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.example.demo.models.product_tags;
import com.example.demo.service.product_tagsservice;

@RestController
@RequestMapping("/api/v1")

public class product_tagscontroller {
	@Autowired
	product_tagsservice service;
	@PostMapping("/add14")
	public String add14(@RequestBody product_tags c) {
		return service.add14(c);
	}
	@GetMapping("/getall14")
	public List<product_tags>getall14(){
		return service.getall14();
		
	}

}
