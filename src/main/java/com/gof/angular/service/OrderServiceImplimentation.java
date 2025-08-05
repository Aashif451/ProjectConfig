package com.gof.angular.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.gof.angular.exception.OrderException;
import com.gof.angular.model.Address;
import com.gof.angular.model.Cart;
import com.gof.angular.model.CartItem;
import com.gof.angular.model.OrderItem;
import com.gof.angular.model.Orders;
import com.gof.angular.model.User;
import com.gof.angular.repository.AddressRepository;
import com.gof.angular.repository.CartRepository;
import com.gof.angular.repository.OrderItemRepository;
import com.gof.angular.repository.OrderRepository;
import com.gof.angular.repository.UserRepository;


@Service
public class OrderServiceImplimentation implements OrderService{
	
	
	@Autowired
	private CartRepository  cartRepository;
	@Autowired
	private CartService cartService;
	@Autowired
	private AddressRepository addressRepository;
	@Autowired
	private OrderItemService orderItemService;
	@Autowired
	private OrderItemRepository orederItemRepository;
	@Autowired
	private ProductService productService;
	@Autowired
	private OrderRepository orderRepository;
	@Autowired
	private UserRepository userRepository;
	
//	6.47
//	working in order service
	

	@Override
	public Orders createOrder(User user, Address shippingAddress) {
		
		shippingAddress.setUser(user);
		Address address=addressRepository.save(shippingAddress);
		user.getAddresses().add(address);
		userRepository.save(user);
		
		Cart cart=cartService.findUserCart(user.getId());
		List<OrderItem> orderItems=new ArrayList<>();
		for (CartItem item:cart.getCartItems()) {
			OrderItem orderItem =new OrderItem();
			
			orderItem.setPrice(item.getPrice());
			orderItem.setProduct(item.getProduct());
			orderItem.setQuantity(item.getQuantity());
			orderItem.setSize(item.getSize());
			orderItem.setUserId(item.getUserId());
			orderItem.setDiscountedPrice(item.getDiscountedPrice());
			
			OrderItem createOrderItem=orederItemRepository.save(orderItem);
			
			orderItems.add(createOrderItem);
			
			
			
		}
		
		Orders createdOrder=new Orders();
		
		createdOrder.setUser(user);
		createdOrder.setOrderItems(orderItems);
		createdOrder.setTotalPrice(cart.getTotalPrice());
		createdOrder.setTotalDiscountedPrice(cart.getTotalDiscountPrice());
		createdOrder.setDiscount(cart.getDiscount());
		createdOrder.setTotalItem(cart.getTotalItem());
		createdOrder.setShippingAddress(shippingAddress);
		createdOrder.setOrderDate(LocalDateTime.now());
		createdOrder.setOrderStatus("PENDING");
		createdOrder.getPaymentDetails().setStatus("PENDING");
		createdOrder.setCreateAt(LocalDateTime.now());
		Orders savedOrder=orderRepository.save(createdOrder);
		
		for(OrderItem item:orderItems) {
			item.setOrder(savedOrder);
			orederItemRepository.save(item);
		}
		
		
		
		
		return savedOrder;
	}

	@Override
	public String deleteOrder(Long productId) throws OrderException {
		Orders orders=findOrderById(productId);
		orderRepository.delete(orders);
		return "order id deleted for this orderid----->"+productId;
	}

	@Override
	public Orders placedOrder(Long orderid) throws OrderException {
		Orders order=findOrderById(orderid);
		order.setOrderStatus("PLACED");
		order.getPaymentDetails().setStatus("COMPLETED");
		return order;
	}

	@Override
	public Orders findOrderById(Long id) throws OrderException {
		Optional<Orders> opt=orderRepository.findById(id);
		if(opt.isPresent()) {
			return opt.get();
			
		}
		
	throw new OrderException("order not exist with id"+id);
	}

	@Override
	public Orders confirmedOrder(Long id) throws OrderException {
		Orders orders=findOrderById(id);
		orders.setOrderStatus("CONFIRMED");
		
		return orderRepository.save(orders);
	}

	@Override
	public Orders deliveredOrder(Long id) throws OrderException {
		Orders orders=findOrderById(id);
		orders.setOrderStatus("DELIVERED");
		
		return orderRepository.save(orders);
	}

	@Override
	public Orders shippedOrder(Long id) throws OrderException {
		Orders orders=findOrderById(id);
		orders.setOrderStatus("SHIPPED");
		
		return orderRepository.save(orders);
	}

	@Override
	public Orders canceledOrder(Long id) throws OrderException {
		Orders orders=findOrderById(id);
		orders.setOrderStatus("CANCELED");
		
		return orderRepository.save(orders);
	}

	@Override
	public List<Orders> userOrderHistory(Long userid) {
		List<Orders> orders=orderRepository.getUsersOrders(userid);
		return orders;
	}

	@Override
	public List<Orders> getAllOrder() {
		
		return orderRepository.findAll();
	}

}
