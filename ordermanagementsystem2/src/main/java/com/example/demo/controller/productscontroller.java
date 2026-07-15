package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.products;
import com.example.demo.service.productsservice;
@RestController
@RequestMapping("/api/v1")

public class productscontroller{
	@Autowired
 productsservice service;
 @PostMapping("/add")
	public String add(@RequestBody products p) {
		return service.add(p);
	}
	@GetMapping("/getall")
	public List<products>getall(){
		return service.getall();
		
	}
}
