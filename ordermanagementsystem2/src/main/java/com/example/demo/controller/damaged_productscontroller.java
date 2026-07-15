package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.damaged_products;
import com.example.demo.service.damaged_productssevice;

@RestController
@RequestMapping("/api/v1")
public class damaged_productscontroller {
	@Autowired
	damaged_productssevice service;
	@PostMapping("/add12")
	public String add12(@RequestBody damaged_products d) {
		return service.add12(d);
	}
	@GetMapping("/getall12")
	public List<damaged_products>getall12(){
		return service.getall12();
		
	}

}
