package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.product_images;
import com.example.demo.service.product_imagesservice;

@RestController
@RequestMapping("/api/v1")
public class product_imagescontroller {
	@Autowired
	product_imagesservice service;
	@PostMapping("/add2")
	public String add2(@RequestBody product_images p) {
		return service.add2(p);
	}
	@GetMapping("/getall2")
	public List<product_images>getall2(){
		return service.getall2();
		
	}
	

}
