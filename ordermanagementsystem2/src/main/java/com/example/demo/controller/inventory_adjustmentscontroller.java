package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.inventory_adjustments;
import com.example.demo.service.inventory_adjustmentsservice;

@RestController
@RequestMapping("/api/v1")
public class inventory_adjustmentscontroller {
	@Autowired
	inventory_adjustmentsservice service;
	@PostMapping("/add11")
	public String add11(@RequestBody inventory_adjustments i) {
		return service.add11(i);
	}
	@GetMapping("/getall11")
	public List<inventory_adjustments>getall11(){
		return service.getall11();
		
	}


}
