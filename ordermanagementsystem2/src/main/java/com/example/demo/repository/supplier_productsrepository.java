package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.supplier_products;
@Repository

public interface supplier_productsrepository extends JpaRepository<supplier_products,Long> {

}
