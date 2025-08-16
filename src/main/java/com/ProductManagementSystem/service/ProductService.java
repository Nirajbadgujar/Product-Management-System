package com.ProductManagementSystem.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.ProductManagementSystem.dao.ProductDao;
import com.ProductManagementSystem.entity.Product;
import com.ProductManagementSystem.util.ResponseStructure;

@Service
public class ProductService {

	@Autowired
	ProductDao dao;

	public ResponseEntity<ResponseStructure<Product>> addProduct(Product p) {
		dao.addProduct(p);
		ResponseStructure<Product> res = new ResponseStructure<Product>();
		res.setData(p);
		res.setDate(LocalDateTime.now());
		res.setMessage("Added");
		res.setStatuscode(HttpStatus.ACCEPTED.value());
		ResponseEntity<ResponseStructure<Product>> re = new ResponseEntity<ResponseStructure<Product>>(res,
				HttpStatus.ACCEPTED);
		return re;
	}
}
