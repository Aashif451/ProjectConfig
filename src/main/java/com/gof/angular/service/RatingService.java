package com.gof.angular.service;

import java.util.List;

import com.gof.angular.Request.RatingRequest;
import com.gof.angular.exception.ProductException;
import com.gof.angular.model.Rating;
import com.gof.angular.model.User;

public interface RatingService {
	
	public Rating createRating(RatingRequest req, User user) throws ProductException;
	
	public List<Rating> getProductsRating(Long prodcutId);
}
