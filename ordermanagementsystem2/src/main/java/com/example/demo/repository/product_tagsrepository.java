package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.product_tags;
@Repository

public interface product_tagsrepository extends JpaRepository<product_tags, Long> {

}
