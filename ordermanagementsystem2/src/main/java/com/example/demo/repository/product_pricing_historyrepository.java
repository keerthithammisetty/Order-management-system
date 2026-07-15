package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.product_pricing_history;
@Repository

public interface product_pricing_historyrepository extends JpaRepository<product_pricing_history, Long> {

}
