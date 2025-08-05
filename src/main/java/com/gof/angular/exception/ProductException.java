package com.gof.angular.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ProductException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ProductException(String message) {
		super(message);
	}

	
	
}
