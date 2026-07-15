package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.inventory_audit;
@Repository
public interface inventory_auditrepository extends JpaRepository< inventory_audit, Long> {

}
