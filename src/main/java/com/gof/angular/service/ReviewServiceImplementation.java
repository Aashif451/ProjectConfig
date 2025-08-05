package com.gof.angular.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gof.angular.Request.ReviewRquest;
import com.gof.angular.exception.ProductException;
import com.gof.angular.model.Product;
import com.gof.angular.model.Reviews;
import com.gof.angular.model.User;
import com.gof.angular.repository.ProductRepository;
import com.gof.angular.repository.ReviewRepository;

@Service
public class ReviewServiceImplementation implements ReviewService{
	@Autowired
	private ReviewRepository reviewRepository;
	@Autowired
	private ProductService productService;
	@Autowired
	private ProductRepository productRepository;

	@Override
	public Reviews createReview(ReviewRquest req, User user) throws ProductException {
		Product product=productService.findProductById(req.getProductId());
		Reviews reviews=new Reviews();
		reviews.setUser(user);
		reviews.setReviews(null);
		reviews.setCreatedAt(LocalDateTime.now());
		
		return reviewRepository.save(reviews);
	}

	@Override
	public List<Reviews> getAllReviews(Long ProductId) {
		return reviewRepository.getAllProductsReviews(ProductId);
	}

}
