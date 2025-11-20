package com.ProductManagementSystem.category.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ProductManagementSystem.category.entity.Category;
import com.ProductManagementSystem.category.service.CategoryService;
import com.ProductManagementSystem.product.util.ResponseStructure;

@RequestMapping("/category")
@RestController
public class CategoryController {

	@Autowired
	CategoryService service;

	@PostMapping("/add")
	public ResponseEntity<ResponseStructure<Category>> addProduct(Category p) {
		return service.createCategory(p);
	}

	@GetMapping("/findbyid/{id}")
	public ResponseEntity<ResponseStructure<Category>> findById(@PathVariable int id) {
		return service.findById(id);
	}

	@GetMapping("/findbyname")
	public ResponseEntity<ResponseStructure<List<Category>>> findByName(@RequestParam String name) {
		return service.findByName(name);
	}

	@GetMapping("/deletebyid")
	public ResponseEntity<ResponseStructure<Category>> deleteById(@RequestParam int id) {
		return service.deleteById(id);
	}

	@GetMapping("/findall")
	public ResponseEntity<ResponseStructure<List<Category>>> findall() {
		return service.findAll();
	}
}