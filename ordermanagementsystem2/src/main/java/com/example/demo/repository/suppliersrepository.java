package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.suppliers;
@Repository

public interface suppliersrepository extends JpaRepository<suppliers, Long> {

}
