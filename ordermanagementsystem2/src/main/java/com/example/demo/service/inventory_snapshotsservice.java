package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.inventory_snapshots;
import com.example.demo.repository.inventory_snapshotsrepository;

@Service
public class inventory_snapshotsservice {
@Autowired
inventory_snapshotsrepository repo;
public String add19(inventory_snapshots i) {
	repo.save(i);
	return "data added";
	
}
public List<inventory_snapshots>getall19(){
	return repo.findAll();
}
}
