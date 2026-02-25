package com.safebox.controllers.user;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.service.UtilService;
import com.safebox.producers.SessionProducer;
import com.safebox.repositories.UserRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.User;

@Named
@RequestScoped
public class RegisterController extends UserController{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Inject
	protected UserRepository userService;		
	
	@Inject
	protected RegisterForm registerForm;	
	
	@Inject
	protected SessionProducer sessionProducer;	
	
	@Inject
	private UtilService utilService;	
	
	@Inject
	private LoginForm loginForm;
	
	public void initController(){
		if(sessionProducer.getUser()!=null){
			sessionProducer.getUser().setLoggedIn(false);
		}
	}
	
	public void cancelRegister(){
		try{
			utilService.redirectToURL("../login/userpass.xhtml");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void doRegister() throws Exception{
		User user = new User();
		user.setFirstName(registerForm.getFirstName());
		user.setLastName(registerForm.getLastName());
		user.setEmail(registerForm.getEmail());
		user.setUserName(registerForm.getUserName());
		user.setPassword(registerForm.getPassword());	
		userService.addUser(user, registerForm.getPassword2());		
		loginForm.setOnLoadDisplayMessage("User registered successfully. Go back to Login and enter your new credentials.");			
	}
}
