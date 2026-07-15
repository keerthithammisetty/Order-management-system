package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.product_pricing_history;
import com.example.demo.service.product_pricing_historyservice;

@RestController
@RequestMapping("/api/v1")

public class product_pricing_historycontroller {
@Autowired
product_pricing_historyservice service;
@PostMapping("/add10")
public String add10(@RequestBody product_pricing_history p) {
	return service.add10(p);
}
@GetMapping("/getall10")
public List<product_pricing_history>getall10(){
	return service.getall10();
	
}

}
