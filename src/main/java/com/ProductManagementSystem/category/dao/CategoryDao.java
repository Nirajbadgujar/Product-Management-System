package com.ProductManagementSystem.category.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.ProductManagementSystem.category.entity.Category;
import com.ProductManagementSystem.category.repo.CategoryJpaRepo;

@Repository
public class CategoryDao {

	@Autowired
	CategoryJpaRepo jpa;

	public Category createCategory(Category c) {
		return jpa.save(c);
	}

	public Optional<Category> findById(int id) {
		return jpa.findById(id);
	}

	public List<Category> findByName(String name) {
		return jpa.findByName(name);
	}

	public boolean deleteById(int id) {
		Optional<Category> option = jpa.findById(id);
		if (option.isPresent()) {
			Category p = option.get();
			jpa.delete(p);
			return true;
		} else
			return false;
	}

	public List<Category> findAll() {
		return jpa.findAll();
	}
}
