package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.inventory_snapshots;
import com.example.demo.service.inventory_snapshotsservice;

@RestController
@RequestMapping("/api/v1")
public class inventory_snapshotscontroller {
	@Autowired
	inventory_snapshotsservice service;
	@PostMapping("/add19")
	public String add19(@RequestBody inventory_snapshots w) {
		return service.add19(w);
	}
	@GetMapping("/getall19")
	public List<inventory_snapshots>getall19(){
		return service.getall19();
		
	}

}
