package com.ProductManagementSystem.product.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ProductManagementSystem.product.dao.ProductDao;
import com.ProductManagementSystem.product.entity.Product;
import com.ProductManagementSystem.product.util.ResponseStructure;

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

	public ResponseEntity<ResponseStructure<Product>> findById(int id) {
		Optional<Product> option = dao.findById(id);
		if (option.isPresent()) {
			Product p = option.get();
			ResponseStructure<Product> res = new ResponseStructure<>();
			res.setStatuscode(HttpStatus.OK.value());
			res.setDate(LocalDateTime.now());
			res.setMessage("Found");
			res.setData(p);
			ResponseEntity<ResponseStructure<Product>> re = new ResponseEntity<ResponseStructure<Product>>(res,
					HttpStatus.OK);
			return re;
		} else {
			ResponseStructure<Product> res = new ResponseStructure<Product>();
			res.setMessage("Not Found");
			res.setStatuscode(HttpStatus.NOT_FOUND.value());
			res.setDate(LocalDateTime.now());
			ResponseEntity<ResponseStructure<Product>> re = new ResponseEntity<ResponseStructure<Product>>(res,
					HttpStatus.NOT_FOUND);
			return re;
		}
	}

	public ResponseEntity<ResponseStructure<List<Product>>> findByName(String name) {
		List<Product> li = dao.findByName(name);
		if (!li.isEmpty()) {
			ResponseStructure<List<Product>> res = new ResponseStructure<>();
			res.setData(li);
			res.setMessage("Found");
			res.setStatuscode(HttpStatus.OK.value());
			res.setDate(LocalDateTime.now());
			ResponseEntity<ResponseStructure<List<Product>>> re = new ResponseEntity<ResponseStructure<List<Product>>>(
					res, HttpStatus.OK);
			return re;
		} else {
			ResponseStructure<List<Product>> res = new ResponseStructure<>();
			res.setMessage("Not Found");
			res.setStatuscode(HttpStatus.NOT_FOUND.value());
			res.setDate(LocalDateTime.now());
			ResponseEntity<ResponseStructure<List<Product>>> re = new ResponseEntity<ResponseStructure<List<Product>>>(
					res, HttpStatus.NOT_FOUND);
			return re;
		}
	}

	public ResponseEntity<ResponseStructure<Product>> deleteById(int id) {
		if (dao.deleteById(id) == true) {
			ResponseStructure<Product> res = new ResponseStructure<Product>();
			res.setMessage("Deleted Successfully");
			res.setStatuscode(HttpStatus.OK.value());
			res.setDate(LocalDateTime.now());
			return new ResponseEntity<>(res, HttpStatus.OK);
		} else {
			ResponseStructure<Product> res = new ResponseStructure<Product>();
			res.setMessage("Not Found");
			res.setStatuscode(HttpStatus.NOT_FOUND.value());
			res.setDate(LocalDateTime.now());
			return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
		}
	}

	public ResponseEntity<ResponseStructure<List<Product>>> findAll() {
		List<Product> li = dao.findAll();
		if (!li.isEmpty()) {
			ResponseStructure<List<Product>> res = new ResponseStructure<>();
			res.setStatuscode(HttpStatus.OK.value());
			res.setDate(LocalDateTime.now());
			res.setMessage("Found" + li.size() + " Items");
			res.setData(li);
			return new ResponseEntity<>(res, HttpStatus.OK);
		} else {
			ResponseStructure<List<Product>> res = new ResponseStructure<>();
			res.setStatuscode(HttpStatus.NOT_FOUND.value());
			res.setDate(LocalDateTime.now());
			res.setMessage("Not found");
			return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
		}
	}

	public ResponseEntity<ResponseStructure<Product>> updateProduct(int id, Product updatedProduct) {
		Optional<Product> option = dao.findById(id);

		if (option.isPresent()) {
			Product existingProduct = option.get();
			System.out.println(existingProduct.getId());

			System.out.println(updatedProduct.getName());
			if (updatedProduct.getName() != null) {
				existingProduct.setName(updatedProduct.getName());
			}
			System.out.println(updatedProduct.getId());

			if (updatedProduct.getPrice() != 0) {
				existingProduct.setPrice(updatedProduct.getPrice());
			}

			if (updatedProduct.getQuantity() != 0) {
				existingProduct.setQuantity(updatedProduct.getQuantity());
			}

			Product save = dao.addProduct(existingProduct);

			ResponseStructure<Product> res = new ResponseStructure<>();
			res.setStatuscode(HttpStatus.OK.value());
			res.setDate(LocalDateTime.now());
			res.setMessage("Updated");
			res.setData(save);

			return new ResponseEntity<>(res, HttpStatus.OK);
		} else {
			ResponseStructure<Product> res = new ResponseStructure<>();
			res.setStatuscode(HttpStatus.NOT_FOUND.value());
			res.setDate(LocalDateTime.now());
			res.setMessage("Not Found");

			return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
		}
	}

}
