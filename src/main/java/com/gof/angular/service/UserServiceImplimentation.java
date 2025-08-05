package com.gof.angular.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gof.angular.config.JwtProvider;
import com.gof.angular.exception.UserException;
import com.gof.angular.model.User;
import com.gof.angular.repository.UserRepository;

@Service
public class UserServiceImplimentation implements UserService {

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private JwtProvider jwtProvider;

	@Override
	public User findUserById(Long userid) throws UserException {
		Optional<User> user = userRepository.findById(userid);
		if (user.isPresent())
			return user.get();

		throw new UserException("user not found with Id:"+userid);
	}

	@Override
	public User findUserProfileByJwt(String jwt) throws UserException {
		System.out.println("jwt token"+jwt);
		String email=jwtProvider.getEmailFromToken(jwt);
		System.out.println("email id "+email);
		User user=userRepository.findByEmail(email);
		
		
		if(user==null) {
			throw new UserException("user not found with email"+email);
		}
		System.out.println("getFirstName"+user.getFirstName()+"getEmail"+user.getEmail());
		
		return user;
	}

}
