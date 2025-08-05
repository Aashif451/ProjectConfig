package com.gof.angular.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gof.angular.exception.OrderException;
import com.gof.angular.model.Orders;
import com.gof.angular.response.ApiResponse;
import com.gof.angular.service.OrderService;

@RestController
@RequestMapping("/api/admin/Orderss")
public class AdminOrderController {
	@Autowired
	private OrderService orderService;
	
	@GetMapping("/")
	public ResponseEntity<List<Orders>> getAllOrdersHandler(){
		List<Orders> Orderss=orderService.getAllOrder();
		return new ResponseEntity<List<Orders>>(Orderss,HttpStatus.ACCEPTED);
	}
	
	@PutMapping("/{OrdersId}/confirmed")
	public ResponseEntity<Orders> ConfirmedOrdersHandler(@PathVariable Long OrderId,@RequestHeader("Authorization") String jwt) throws OrderException{
		Orders Orders=orderService.confirmedOrder(OrderId);
		return new ResponseEntity<Orders>(Orders,HttpStatus.OK);
		
	}
	
	@PutMapping("/{OrdersId}/ship")
	public ResponseEntity<Orders> ShippedOrdersHandler(@PathVariable Long OrderId,@RequestHeader("Authorization") String jwt) throws OrderException{
		Orders Orders=orderService.shippedOrder(OrderId);
		return new ResponseEntity<Orders>(Orders,HttpStatus.OK);
		
	}
	@PutMapping("/{OrdersId}/deliver")
	public ResponseEntity<Orders> DeliverOrdersHandler(@PathVariable Long OrderId,@RequestHeader("Authorization") String jwt) throws OrderException{
		Orders Orders=orderService.deliveredOrder(OrderId);
		return new ResponseEntity<Orders>(Orders,HttpStatus.OK);
		
	}
	
	
	@PutMapping("/{OrdersId}/delete")
	public ResponseEntity<ApiResponse> DeleteOrdersHandler(@PathVariable Long OrderId,@RequestHeader("Authorization") String jwt) throws OrderException{
		orderService.deleteOrder(OrderId);
		ApiResponse apiResponse=new ApiResponse();
		apiResponse.setStatus(true);
		apiResponse.setMessage("Orders Deleted Successfully");
		return new ResponseEntity<>(apiResponse,HttpStatus.OK);
		
	}
	
	

}
