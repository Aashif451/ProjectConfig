package com.gof.angular.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gof.angular.exception.CartItemException;
import com.gof.angular.exception.UserException;
import com.gof.angular.model.Cart;
import com.gof.angular.model.CartItem;
import com.gof.angular.model.Product;
import com.gof.angular.model.User;
import com.gof.angular.repository.CartItemRepository;
import com.gof.angular.repository.CartRepository;

@Service
public class CartItemServiceImplementation implements CartItemService{
	@Autowired
	private CartItemRepository cartItemRepository; 
	@Autowired
	private UserService userService;
	@Autowired
	private CartRepository cartRepository;
	
	
	@Override
	public CartItem createCartItem(CartItem cartItem) {
		cartItem.setQuantity(1);
		 cartItem.setPrice(cartItem.getProduct().getPrice()*cartItem.getQuantity());
		 cartItem.setDiscountedPrice(cartItem.getProduct().getDiscountedPrice()*cartItem.getQuantity());
		 CartItem createdCartItem=cartItemRepository.save(cartItem);
		 return createdCartItem;
	}

	@Override
	public CartItem updateCartItem(Long userid, Long id, CartItem cartItem) throws CartItemException, UserException {
		CartItem item=findCartItemById(id);
		User user =userService.findUserById(userid);
		if(user.getId().equals(userid)) {
			item.setQuantity(cartItem.getQuantity());
			item.setPrice(item.getQuantity()*item.getProduct().getPrice());
			item.setDiscountedPrice(item.getProduct().getDiscountedPrice()*item.getQuantity());
			
			
		}
		return cartItemRepository.save(item);
		
	
	}
 
	@Override
	public CartItem isCartItemExist(Cart cart, Product product, String size, Long userId) {
		CartItem cartItem=cartItemRepository.isCartItemExist(cart, product, size, userId);
		return cartItem;
	}

	@Override
	public void remveCartItem(Long userId, Long cartItemId) throws CartItemException, UserException {
		CartItem cartItem=findCartItemById(cartItemId);
		User user=userService.findUserById(cartItem.getUserId());
		User regUser=userService.findUserById(userId);
		if(user.getId().equals(regUser.getId())) {
			cartItemRepository.deleteById(cartItemId);
		}else
		{
			throw  new UserException("You can't remove another user item");
		}
		
	}

	@Override
	public CartItem findCartItemById(Long cartItemId) throws CartItemException {
		Optional<CartItem> opt=cartItemRepository.findById(cartItemId);
		if(opt.isPresent()) {
			return opt.get();
			
		}else {
			throw new CartItemException
			("cardItem not found with id:"+cartItemId);
		}
 	}

}
