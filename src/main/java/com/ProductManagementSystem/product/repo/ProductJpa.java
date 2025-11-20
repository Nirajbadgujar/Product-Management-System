package com.ProductManagementSystem.product.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProductManagementSystem.product.entity.Product;

public interface ProductJpa extends JpaRepository<Product, Integer>{

	List<Product> findByName(String name);
}
