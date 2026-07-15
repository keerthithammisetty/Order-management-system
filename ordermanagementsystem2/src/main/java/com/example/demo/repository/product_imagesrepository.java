package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.product_images;
@Repository
public interface product_imagesrepository extends JpaRepository<product_images, Long> {

}
