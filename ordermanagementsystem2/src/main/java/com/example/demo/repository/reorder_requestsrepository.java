package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.reorder_requests;
@Repository
public interface reorder_requestsrepository extends JpaRepository< reorder_requests, Long> {

}
