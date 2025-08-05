package com.gof.angular.service;

import com.gof.angular.exception.CartItemException;
import com.gof.angular.exception.UserException;
import com.gof.angular.model.Cart;
import com.gof.angular.model.CartItem;
import com.gof.angular.model.Product;

public interface CartItemService {
	
	public CartItem createCartItem(CartItem cartItem);
	
	public CartItem updateCartItem(Long userid,Long id,CartItem cartItem)throws CartItemException,UserException;
	public CartItem isCartItemExist(Cart cart,Product product,String size,Long userId);
	
	public void remveCartItem(Long userId,Long cartItemId)throws CartItemException,UserException;
	
	public CartItem findCartItemById(Long cartItemId)throws CartItemException;
	
}

