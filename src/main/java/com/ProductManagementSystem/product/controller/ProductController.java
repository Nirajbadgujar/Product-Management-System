package com.ProductManagementSystem.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ProductManagementSystem.product.entity.Product;
import com.ProductManagementSystem.product.service.ProductService;
import com.ProductManagementSystem.product.util.ResponseStructure;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RequestMapping("/product")
@RestController
public class ProductController {

	@Autowired
	ProductService service;

	@PostMapping("/add")
	public ResponseEntity<ResponseStructure<Product>> addProduct(Product p) {
		return service.addProduct(p);
	}

	@GetMapping("/findbyid/{id}")
	public ResponseEntity<ResponseStructure<Product>> findById(@PathVariable int id) {
		return service.findById(id);
	}

	@GetMapping("/findbyname")
	public ResponseEntity<ResponseStructure<List<Product>>> findByName(@RequestParam String name) {
		return service.findByName(name);
	}

	@GetMapping("/deletebyid")
	public ResponseEntity<ResponseStructure<Product>> deleteById(@RequestParam int id) {
		return service.deleteById(id);
	}

	@GetMapping("/findall")
	public ResponseEntity<ResponseStructure<List<Product>>> findall() {
		return service.findAll();
	}

	@PutMapping("/updateproduct/{id}")
	public ResponseEntity<ResponseStructure<Product>> updateProduct(@PathVariable int id, @RequestBody Product p) {
		System.out.println(p.getId());
		System.out.println(p.getName());
		System.out.println(p.getPrice());
		return service.updateProduct(id, p);
	}
	
	@Value("${my.parameter}")
//	@Value("${spring.jpa.show-sql}")
	private String key;
	@PostMapping("/gethi")
	public String getHi() {
		System.out.println(key);
		return "Hello";
	}

	
	
}
