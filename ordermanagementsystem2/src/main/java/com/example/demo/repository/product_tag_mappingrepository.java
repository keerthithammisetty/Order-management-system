package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.product_tag_mapping;
@Repository
public interface product_tag_mappingrepository extends JpaRepository<product_tag_mapping, Long> {

}
