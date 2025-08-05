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

import com.gof.angular.Request.ReviewRquest;
import com.gof.angular.exception.ProductException;
import com.gof.angular.exception.UserException;
import com.gof.angular.model.Reviews;
import com.gof.angular.model.User;
import com.gof.angular.service.ReviewService;
import com.gof.angular.service.UserService;
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

	@Autowired
	private UserService  userService;
	
	@Autowired
	private ReviewService reviewService;
	
	@PostMapping("/create")
	public  ResponseEntity<Reviews> createReview (@RequestBody ReviewRquest req,
			@RequestHeader("Authorization") String jwt) throws UserException,ProductException{
		User  user=userService.findUserProfileByJwt(jwt);
		Reviews  reviews=reviewService.createReview(req, user);
		
		return new ResponseEntity<>(reviews,HttpStatus.CREATED);
		
	}
	@GetMapping("/product/{productid}")
	public ResponseEntity<List<Reviews>> getProdductRating (@PathVariable  Long productId,
			@RequestHeader("Authorization")String jwt) throws UserException,ProductException{
	
		User  user=userService.findUserProfileByJwt(jwt);
		List<Reviews>  reviews=reviewService.getAllReviews(productId);
		
		return new ResponseEntity<>(reviews,HttpStatus.ACCEPTED);
		
		
	}

}
