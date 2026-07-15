package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.categories;
@Repository

public interface categoriesrepository extends JpaRepository<categories, Long> {

}
