package com.gof.angular.service;

import java.util.List;

import com.gof.angular.Request.ReviewRquest;
import com.gof.angular.exception.ProductException;
import com.gof.angular.model.Reviews;
import com.gof.angular.model.User;

public interface ReviewService {
	
	public Reviews createReview(ReviewRquest req,User user) throws ProductException;
	
	public List<Reviews> getAllReviews(Long ProductId);
	

}
