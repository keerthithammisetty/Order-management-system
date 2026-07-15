package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.warehouses;
@Repository

public interface warehousesrepository extends JpaRepository<warehouses, Long> {

}
