package com.gof.angular.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gof.angular.exception.OrderException;
import com.gof.angular.model.Address;
import com.gof.angular.model.Orders;
import com.gof.angular.model.User;


public interface OrderService {

	public Orders createOrder(User user, Address shippingAddress);

	public String deleteOrder(Long productId) throws OrderException;

	public Orders placedOrder(Long orderid) throws OrderException;

	public Orders findOrderById(Long id) throws OrderException;

	public Orders confirmedOrder(Long id) throws OrderException;
	

	public Orders deliveredOrder(Long id) throws OrderException;

	public Orders shippedOrder(Long id) throws OrderException;
	

	public Orders canceledOrder(Long id) throws OrderException;

	public List<Orders> userOrderHistory(Long userid);

	public List<Orders> getAllOrder();

}
