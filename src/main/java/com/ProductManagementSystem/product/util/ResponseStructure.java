package com.ProductManagementSystem.product.util;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ResponseStructure<T> {

	private T data;
	private String message;
	private LocalDateTime date;
	private int statuscode;

}
