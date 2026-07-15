package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.product_reviews;
import com.example.demo.service.product_reviewsservice;

@RestController
@RequestMapping("/api/v1")
public class product_reviewscontroller {
	@Autowired
	product_reviewsservice service;
	@PostMapping("/add13")
	public String add13(@RequestBody product_reviews p) {
		return service.add13(p);
	}
	@GetMapping("/getall13")
	public List<product_reviews>getall13(){
		return service.getall13S();
		
	}

}
