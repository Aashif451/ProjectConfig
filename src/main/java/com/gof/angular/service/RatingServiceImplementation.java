package com.gof.angular.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gof.angular.Request.RatingRequest;
import com.gof.angular.exception.ProductException;
import com.gof.angular.model.Product;
import com.gof.angular.model.Rating;
import com.gof.angular.model.User;
import com.gof.angular.repository.RatingRepository;

@Service
public class RatingServiceImplementation implements RatingService{
	
	@Autowired
	private RatingRepository  ratingRepository;
	@Autowired
	private ProductService  productService;
	

	@Override
	public Rating createRating(RatingRequest req, User user) throws ProductException {
		Product product=productService.findProductById(req.getProductId());
		Rating rating=new Rating();
		rating.setProduct(product);
		rating.setUser(user);
		rating.setRating(req.getRating());
		rating.setCreatedAt(LocalDateTime.now());
		
		return ratingRepository.save(rating);
	}

	@Override
	public List<Rating> getProductsRating(Long prodcutId) {
		
		return ratingRepository.getAllPRoductsRating(prodcutId);
	}

}
