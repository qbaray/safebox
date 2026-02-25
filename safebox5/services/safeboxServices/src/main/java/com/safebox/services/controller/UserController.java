package com.safebox.services.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.safebox.model.service.ws.response.ServiceResponse;
import com.safebox.model.service.ws.user.RegisterUserRequest;
import com.safebox.model.service.ws.user.ValidateUserRequest;
import com.safebox.model.service.ws.user.ValidateUserResponse;
import com.safebox.services.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	private final UserService userService = new UserService(); 	
	
	@CrossOrigin
	@RequestMapping(value = "/token/validate", method = RequestMethod.GET)
	public ServiceResponse validateToken(@RequestParam("token") String token) {
		final ServiceResponse response = new ServiceResponse();
		try {
			userService.validateToken(token);			
			response.setSuccess("Token validated");
		} catch (Exception e) {
			response.setFailure(e);
		}
		return response;
	}
	
	@CrossOrigin
	@RequestMapping(value = "/register", method = RequestMethod.POST)
	public ServiceResponse registerUser(@RequestBody RegisterUserRequest request) {
		final ServiceResponse response = new ServiceResponse();
		try {
			userService.registerUser(request.getUser());
			response.setSuccess("User registered successfully");
		} catch(Exception e) {
			response.setFailure(e);
		}
		return response;
	}
	
	@CrossOrigin
	@RequestMapping(value = "/login/validate", method = RequestMethod.POST)
	public ValidateUserResponse validateCredentials(@RequestBody ValidateUserRequest request) {
		final ValidateUserResponse response = new ValidateUserResponse();
		try {		
			response.setUser(userService.validateLogIn(request.getUserName(), request.getPassword()));
			response.setSuccess("User logged in");
		} catch(Exception e) {
			response.setFailure(e);
		}
		return response;
	}
	
	@CrossOrigin
	@RequestMapping(value = "/recover", method = RequestMethod.GET)
	public ServiceResponse recoverCredentials(@RequestParam("email") String email) {
		final ServiceResponse response = new ServiceResponse();
		try {		
			userService.recoverCredentials(email);
			response.setSuccess("Credentials to recover email sent...");
		} catch(Exception e) {
			response.setFailure(e);
		}
		return response;
	}
}
