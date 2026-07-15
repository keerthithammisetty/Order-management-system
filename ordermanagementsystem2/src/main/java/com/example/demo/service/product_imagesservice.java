package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.inventory;
import com.example.demo.models.product_images;
import com.example.demo.repository.product_imagesrepository;

@Service
public class product_imagesservice {
	@Autowired
	product_imagesrepository repo;
	public String add2(product_images p) {
		repo.save(p);
		return "data added";
		
	}
	public List<product_images>getall2(){
		return repo.findAll();
	}


}
