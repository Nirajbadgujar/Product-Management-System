package com.ProductManagementSystem.category.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ProductManagementSystem.category.dao.CategoryDao;
import com.ProductManagementSystem.category.entity.Category;
import com.ProductManagementSystem.product.util.ResponseStructure;

@Service
public class CategoryService {

	@Autowired
	CategoryDao dao;

	public ResponseEntity<ResponseStructure<Category>> createCategory(Category p) {
		dao.createCategory(p);
		ResponseStructure<Category> res = new ResponseStructure<Category>();
		res.setData(p);
		res.setDate(LocalDateTime.now());
		res.setMessage("Added");
		res.setStatuscode(HttpStatus.ACCEPTED.value());
		ResponseEntity<ResponseStructure<Category>> re = new ResponseEntity<ResponseStructure<Category>>(res,
				HttpStatus.ACCEPTED);
		return re;
	}

	public ResponseEntity<ResponseStructure<Category>> findById(int id) {
		Optional<Category> option = dao.findById(id);
		if (option.isPresent()) {
			Category p = option.get();
			ResponseStructure<Category> res = new ResponseStructure<>();
			res.setStatuscode(HttpStatus.OK.value());
			res.setDate(LocalDateTime.now());
			res.setMessage("Found");
			res.setData(p);
			ResponseEntity<ResponseStructure<Category>> re = new ResponseEntity<ResponseStructure<Category>>(res,
					HttpStatus.OK);
			return re;
		} else {
			ResponseStructure<Category> res = new ResponseStructure<Category>();
			res.setMessage("Not Found");
			res.setStatuscode(HttpStatus.NOT_FOUND.value());
			res.setDate(LocalDateTime.now());
			ResponseEntity<ResponseStructure<Category>> re = new ResponseEntity<ResponseStructure<Category>>(res,
					HttpStatus.NOT_FOUND);
			return re;
		}
	}

	public ResponseEntity<ResponseStructure<List<Category>>> findByName(String name) {
		List<Category> li = dao.findByName(name);
		if (!li.isEmpty()) {
			ResponseStructure<List<Category>> res = new ResponseStructure<>();
			res.setData(li);
			res.setMessage("Found");
			res.setStatuscode(HttpStatus.OK.value());
			res.setDate(LocalDateTime.now());
			ResponseEntity<ResponseStructure<List<Category>>> re = new ResponseEntity<ResponseStructure<List<Category>>>(
					res, HttpStatus.OK);
			return re;
		} else {
			ResponseStructure<List<Category>> res = new ResponseStructure<>();
			res.setMessage("Not Found");
			res.setStatuscode(HttpStatus.NOT_FOUND.value());
			res.setDate(LocalDateTime.now());
			ResponseEntity<ResponseStructure<List<Category>>> re = new ResponseEntity<ResponseStructure<List<Category>>>(
					res, HttpStatus.NOT_FOUND);
			return re;
		}
	}

	public ResponseEntity<ResponseStructure<Category>> deleteById(int id) {
		if (dao.deleteById(id) == true) {
			ResponseStructure<Category> res = new ResponseStructure<Category>();
			res.setMessage("Deleted Successfully");
			res.setStatuscode(HttpStatus.OK.value());
			res.setDate(LocalDateTime.now());
			return new ResponseEntity<>(res, HttpStatus.OK);
		} else {
			ResponseStructure<Category> res = new ResponseStructure<Category>();
			res.setMessage("Not Found");
			res.setStatuscode(HttpStatus.NOT_FOUND.value());
			res.setDate(LocalDateTime.now());
			return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
		}
	}

	public ResponseEntity<ResponseStructure<List<Category>>> findAll() {
		List<Category> li = dao.findAll();
		if (!li.isEmpty()) {
			ResponseStructure<List<Category>> res = new ResponseStructure<>();
			res.setStatuscode(HttpStatus.OK.value());
			res.setDate(LocalDateTime.now());
			res.setMessage("Found" + li.size() + " Items");
			res.setData(li);
			return new ResponseEntity<>(res, HttpStatus.OK);
		} else {
			ResponseStructure<List<Category>> res = new ResponseStructure<>();
			res.setStatuscode(HttpStatus.NOT_FOUND.value());
			res.setDate(LocalDateTime.now());
			res.setMessage("Not found");
			return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
		}
	}
}
