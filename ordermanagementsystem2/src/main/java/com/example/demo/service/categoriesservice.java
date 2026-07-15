package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.categories;
import com.example.demo.repository.categoriesrepository;
@Service
public class categoriesservice {
	@Autowired
	categoriesrepository repo;
	public String add1(categories c) {
		repo.save(c);
		return "data added";
		
	}
	public List<categories>getall1(){
		return repo.findAll();
	}


}
