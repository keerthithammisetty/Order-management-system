package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.inventory;
import com.example.demo.service.inventoryservice;
@RestController
@RequestMapping("/api/v1")

public class inventorycontroller {
	@Autowired
	inventoryservice service;
	 @PostMapping("/add3")
		public String add3(@RequestBody inventory i) {
			return service.add3(i);
		}
		@GetMapping("/getall3")
		public List<inventory>getall3(){
			return service.getall3();
			
		}

}
