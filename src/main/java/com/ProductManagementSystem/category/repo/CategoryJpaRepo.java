package com.ProductManagementSystem.category.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ProductManagementSystem.category.entity.Category;

public interface CategoryJpaRepo extends JpaRepository<Category, Integer> {

	List<Category> findByName(String name);
}
