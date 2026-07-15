package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.product_reviews;
@Repository
public interface product_reviewsrepository extends JpaRepository<product_reviews, Long> {

}
