package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.reorder_requests;
import com.example.demo.service.reorder_requestsservice;

@RestController
@RequestMapping("/api/v1")
public class reorder_requestscontroller {
	@Autowired
	reorder_requestsservice service;
	@PostMapping("/add17")
	public String add17(@RequestBody reorder_requests p) {
		return service.add17(p);
	}
	@GetMapping("/getall17")
	public List<reorder_requests>getall17(){
		return service.getall17();
		
	}

}
