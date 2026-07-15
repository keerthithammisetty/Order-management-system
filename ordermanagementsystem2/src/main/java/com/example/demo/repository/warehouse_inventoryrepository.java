package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.warehouse_inventory;
@Repository

public interface warehouse_inventoryrepository extends JpaRepository<warehouse_inventory,Long>{

}
