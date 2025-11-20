package com.ProductManagementSystem.product.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ProductManagementSystem.product.entity.Product;
import com.ProductManagementSystem.product.repo.ProductJpa;

@Repository
public class ProductDao {

	@Autowired
	ProductJpa jpa;

	public Product addProduct(Product p) {
		return jpa.save(p);
	}

	public Optional<Product> findById(int id) {
		return jpa.findById(id);
	}

	public List<Product> findByName(String name) {
		return jpa.findByName(name);
	}

	public boolean deleteById(int id) {
		Optional<Product> option = jpa.findById(id);
		if (option.isPresent()) {
			Product p = option.get();
			jpa.delete(p);
			return true;
		} else
			return false;
	}
	
	public List<Product> findAll(){
		return jpa.findAll();
	}

}
