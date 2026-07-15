package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.inventory_transactions;
@Repository

public interface inventory_transactionsrepository extends JpaRepository<inventory_transactions, Long> {

}
