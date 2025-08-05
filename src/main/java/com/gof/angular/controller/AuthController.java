package com.gof.angular.controller;

import java.time.LocalDateTime;

import org.apache.catalina.authenticator.SpnegoAuthenticator.AuthenticateAction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gof.angular.Request.LoginRequest;
import com.gof.angular.config.JwtProvider;
import com.gof.angular.exception.UserException;
import com.gof.angular.model.Cart;
import com.gof.angular.model.User;
import com.gof.angular.repository.UserRepository;
import com.gof.angular.response.AuthResponse;
import com.gof.angular.service.CartService;
import com.gof.angular.service.CustomUserServiceImplementation;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private UserRepository repository;

	@Autowired
	private JwtProvider jwtProvider;

	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private CartService cartService;

	@Autowired
	private CustomUserServiceImplementation customUserServiceImplementation;

	@PostMapping("/signup")
	public ResponseEntity<AuthResponse> createUserHandler(@RequestBody User user) throws UserException {
		System.out.println("user Data from Front End"+user.toString());
		String email = user.getEmail();
		String password = user.getPassword();
		String firstName = user.getFirstName();
		String lastName = user.getLastName();
		

		User isEmailExist = repository.findByEmail(email);

		if (isEmailExist != null) {
			throw new UserException("Email is already used with another account");

		}

		User CreateUser = new User();
		CreateUser.setEmail(email);
		CreateUser.setPassword(passwordEncoder.encode(password));
		CreateUser.setFirstName(firstName);
		CreateUser.setLastName(lastName);
		CreateUser.setCreatedAt(LocalDateTime.now());

		User saveUser = repository.save(CreateUser);
		
		Cart cart=cartService.createCart(saveUser);
		Authentication authentication = new UsernamePasswordAuthenticationToken(email, password);
		SecurityContextHolder.getContext().setAuthentication(authentication);
		String token = jwtProvider.generateToken(authentication);

		AuthResponse authResponse = new AuthResponse();
		authResponse.setJwt(token);
		authResponse.setMessage("signup success");
		System.out.println("auth Response with jwt"+authResponse.toString());
		return new ResponseEntity<AuthResponse>(authResponse, HttpStatus.CREATED);

	}

	@PostMapping("/signin")
	public ResponseEntity<AuthResponse> loginUserHandler(@RequestBody LoginRequest LoginRequest) {
		String userName = LoginRequest.getEmail();
		System.out.println("user name is:-"+userName);
		String password = LoginRequest.getPassword();
		Authentication authentication = Authenticate(userName, password);
		System.out.println("token------>>>  1");
		SecurityContextHolder.getContext().setAuthentication(authentication);
		System.out.println("token------>>>  2");

		String token = jwtProvider.generateToken(authentication);
		System.out.println("token------>>>"+token);
		AuthResponse authResponse = new AuthResponse();
		authResponse.setJwt(token);
		
		
		authResponse.setMessage("signin success");
		return new ResponseEntity<AuthResponse>(authResponse, HttpStatus.CREATED);


	
	}

	private Authentication Authenticate(String userName, String password) {
		UserDetails userDetails = customUserServiceImplementation.loadUserByUsername(userName);
		if (userDetails == null) {
			System.out.println("userdetails is :-"+userDetails);
			throw new BadCredentialsException("Invalid UserName");
		}
		if (!passwordEncoder.matches(password, userDetails.getPassword())) {
			System.out.println("userDetails.getPassword()"+userDetails.getPassword());
			throw new BadCredentialsException("invalid password");
		}

		return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
	}
}
