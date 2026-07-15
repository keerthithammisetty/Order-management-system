package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.damaged_products;
@Repository

public interface damaged_productsrepository extends JpaRepository<damaged_products, Long> {

}
