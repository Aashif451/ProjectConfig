package com.gof.angular.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gof.angular.exception.OrderException;
import com.gof.angular.exception.UserException;
import com.gof.angular.model.Address;
import com.gof.angular.model.Orders;
import com.gof.angular.model.User;
import com.gof.angular.service.OrderService;
import com.gof.angular.service.UserService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	
	@Autowired
	private OrderService orderService;
	@Autowired
	private UserService userService;
	@PostMapping("/")
	public ResponseEntity<Orders> createOrder(@RequestBody Address shippingAddress,@RequestHeader("Authorization") String jwt) throws UserException{
		System.out.println("hii this is shipping Address"+shippingAddress);
		User  user=userService.findUserProfileByJwt(jwt);
		System.out.println("hii this is users"+user.getEmail());
		Orders order=orderService.createOrder(user, shippingAddress);
		System.out.println("order"+order);
		
		return new ResponseEntity<Orders>(order,HttpStatus.CREATED);
		
		
	}
	
	@GetMapping("/user")
	public ResponseEntity<List<Orders>> userOrderHistory(@RequestHeader("Authorization")String jwt)throws UserException{
		User user=userService.findUserProfileByJwt(jwt);
		List<Orders> orders=orderService.userOrderHistory(user.getId());
		
		return new ResponseEntity<>(orders,HttpStatus.CREATED);
		
	}
	@GetMapping("/{id}")
	public ResponseEntity<Orders>finOrderById(
			@PathVariable ("id")Long orderId,
			@RequestHeader("Authorization") String jwt
			)throws UserException,OrderException{
		User user=userService.findUserProfileByJwt(jwt);
		Orders order=orderService.findOrderById(orderId);
		
		return new ResponseEntity<>(order,HttpStatus.ACCEPTED);
	}

}
