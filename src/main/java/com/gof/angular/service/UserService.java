package com.gof.angular.service;

import com.gof.angular.exception.UserException;
import com.gof.angular.model.User;

public interface UserService {
	
	
	public User findUserById(Long userid) throws UserException;
	
	public User findUserProfileByJwt(String jwt) throws UserException;

}
