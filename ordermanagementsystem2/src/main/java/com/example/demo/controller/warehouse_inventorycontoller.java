package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.warehouse_inventory;
import com.example.demo.service.warehouse_inventoryservice;
@RestController
@RequestMapping("/api/v1")

public class warehouse_inventorycontoller {
	@Autowired
	warehouse_inventoryservice service;
	 @PostMapping("/add5")
		public String add4(@RequestBody warehouse_inventory w) {
			return service.add5(w);
		}
		@GetMapping("/getall4")
		public List<warehouse_inventory>getall5(){
			return service.getall5();
			
		}



}
