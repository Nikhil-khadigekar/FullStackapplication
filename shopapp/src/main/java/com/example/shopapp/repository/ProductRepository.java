package com.example.shopapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shopapp.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}