package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.inventory_audit;
import com.example.demo.service.inventory_auditservice;

@RestController
@RequestMapping("/api/v1")
public class inventory_auditcontroller {
	@Autowired
	inventory_auditservice service;
	@PostMapping("/add16")
	public String add16(@RequestBody inventory_audit w) {
		return service.add16(w);
	}
	@GetMapping("/getall16")
	public List<inventory_audit>getall16(){
		return service.getall16();
		
	}


}
