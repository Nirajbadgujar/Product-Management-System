package com.ProductManagementSystem.category.util;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResponseStructure<T> {
	
	private int statuscode;
	private String message;
	private T data;
	private LocalDateTime date;
	

}
