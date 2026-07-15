package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.categories;
import com.example.demo.service.categoriesservice;
@RestController
@RequestMapping("/api/v1")

public class categoriescontroller {
	@Autowired
	categoriesservice service;
	@PostMapping("/add1")
	public String add1(@RequestBody categories c) {
		return service.add1(c);
	}
	@GetMapping("/getall1")
	public List<categories>getall1(){
		return service.getall1();
		
	}

}
