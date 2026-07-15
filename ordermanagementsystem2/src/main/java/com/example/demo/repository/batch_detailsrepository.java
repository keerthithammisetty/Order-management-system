package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.batch_details;
@Repository
public interface batch_detailsrepository extends JpaRepository<batch_details, Long> {

}
