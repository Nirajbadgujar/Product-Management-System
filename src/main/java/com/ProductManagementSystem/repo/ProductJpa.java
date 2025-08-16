package com.ProductManagementSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProductManagementSystem.entity.Product;

public interface ProductJpa extends JpaRepository<Product, Integer>{

}
