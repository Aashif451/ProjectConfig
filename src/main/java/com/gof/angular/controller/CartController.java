package com.gof.angular.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gof.angular.Request.AddItemRequest;
import com.gof.angular.exception.ProductException;
import com.gof.angular.exception.UserException;
import com.gof.angular.model.Cart;
import com.gof.angular.model.User;
import com.gof.angular.response.ApiResponse;
import com.gof.angular.service.CartService;
import com.gof.angular.service.UserService;

@RestController
@RequestMapping("/api/cart")
//@Tag(name="Cart Management",description="find user Cart, add item to Cart")
public class CartController {

	@Autowired
	private CartService cartService;
	@Autowired
	private UserService userService;

	@GetMapping("/")
	public ResponseEntity<Cart> findUserCart(@RequestHeader("Authorization") String jwt) throws UserException {
		User user = userService.findUserProfileByJwt(jwt);
		System.out.println("user"+user.getId());
		Cart cart = cartService.findUserCart(user.getId());

		return new ResponseEntity<Cart>(cart, HttpStatus.OK);

	}
@PostMapping("/add")
	public ResponseEntity<ApiResponse> addItemToCart(@RequestBody AddItemRequest req,
			@RequestHeader("Authorization") String jwt) throws UserException,ProductException{
		User user=userService.findUserProfileByJwt(jwt);
		cartService.addCartItem(user.getId(), req);
		ApiResponse  apiResponse=new ApiResponse();
		apiResponse.setMessage("Item added to cart");
		apiResponse.setStatus(true);
		return new ResponseEntity<>(apiResponse,HttpStatus.OK);
	}
}
