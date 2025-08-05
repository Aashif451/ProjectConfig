package com.gof.angular.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gof.angular.exception.CartItemException;
import com.gof.angular.exception.UserException;
import com.gof.angular.model.User;
import com.gof.angular.response.ApiResponse;
import com.gof.angular.service.CartItemService;
import com.gof.angular.service.UserService;

@RestController

@RequestMapping("/api/cartItem")
public class CartItemController {
	
	@Autowired
	private UserService userService;
	@Autowired
	private CartItemService cartItemService;
	
	@DeleteMapping("/{cartItemId}")
	public ResponseEntity<ApiResponse> deleteCartItem(@PathVariable Long cartItemId,@RequestHeader("Authorization") String jwt) throws UserException,CartItemException{
		
		
		User user=userService.findUserProfileByJwt(jwt);
		cartItemService.remveCartItem(user.getId(), cartItemId);
		ApiResponse apiResponse=new ApiResponse();
		apiResponse.setMessage("Item deleted from the cart");
		apiResponse.setStatus(true);
		
		return new ResponseEntity<>(apiResponse,HttpStatus.OK);
		
	}

}
