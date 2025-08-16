package com.ProductManagementSystem.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ProductManagementSystem.entity.Product;
import com.ProductManagementSystem.repo.ProductJpa;

@Repository
public class ProductDao {

	@Autowired
	ProductJpa jpa;
	
	public Product addProduct(Product p) {
		return jpa.save(p);
	}
}
