package com.gof.angular.service;

import com.gof.angular.Request.AddItemRequest;
import com.gof.angular.exception.ProductException;
import com.gof.angular.model.Cart;
import com.gof.angular.model.User;

public interface CartService {
	
	
	public Cart createCart(User user);
	public String addCartItem(Long userId,AddItemRequest req) throws ProductException;
	public Cart findUserCart(Long userId);
	

}
