package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.batch_details;
import com.example.demo.service.batch_detailsservice;

@RestController
@RequestMapping("/api/v1")

public class batch_detailscontroller {
	@Autowired
	batch_detailsservice service;
	@PostMapping("/add18")
	public String add18(@RequestBody batch_details c) {
		return service.add18(c);
	}
	@GetMapping("/getall18")
	public List<batch_details>getall18(){
		return service.getall18();
		
	}

}
