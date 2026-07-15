package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.stock_alerts;
@Repository

public interface stock_alertsrepository extends JpaRepository<stock_alerts, Long> {

}
