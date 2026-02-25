package com.safebox.controllers.user;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.enterprise.context.RequestScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.service.UtilService;
import com.safebox.producers.SessionProducer;
import com.safebox.repositories.UserRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.User;

@Named
@RequestScoped
public class LoginController extends UserController{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
		
	@Inject
	protected LoginForm loginForm;
	
	@Inject
	protected UserRepository userService;	
	
	@Inject	
	protected SessionProducer sessionProducer;	
	
	@Inject
	private UtilService utilService;	
	
	public void initController(){
		if(loginForm.isInitialized()){
			return;
		}			
		
		loginForm.setInvalidPatterMessage("");
		loginForm.setInitialized(true);
	}
	
	public void goRegister(){
		try{
			utilService.redirectToURL("../register/register.xhtml");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void goResetPass(){
		try{
			utilService.redirectToURL("../recoverpassword/recoverpassword.xhtml");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void goPattern(){
		try{
			//utilService.saveCookie("loginModeCookie", LoginMode.PATTERN.getValue());
			utilService.redirectToURL("pattern.xhtml");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void goUserPass(){
		try{			
			//utilService.saveCookie("loginModeCookie", LoginMode.USERPASS.getValue());
			utilService.redirectToURL("userpass.xhtml");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void doLogin() throws Exception{
		userService.validateUser(loginForm.getUserName(), loginForm.getPassword());
		
		if(sessionProducer.getUser().getPatternLogin()!=null && !sessionProducer.getUser().getPatternLogin().isEmpty()){
			List<User> patternUsers = new ArrayList<>();
			patternUsers.add(sessionProducer.getUser());
			
			User user = userService.checkDeviceRegistered(patternUsers);
			
			if(user!=null){
				sessionProducer.setDeviceRegistered(true);
			}else{
				sessionProducer.setDeviceRegistered(false);
			}
		}else{
			sessionProducer.setDeviceRegistered(true);
		}
		utilService.redirectToURL("../app/home/home.xhtml");
	}
	
	public void patternLogin(){
		FacesContext context = FacesContext.getCurrentInstance();
        Map<String,String> params = context.getExternalContext().getRequestParameterMap();
        String pattern = params.get("userpattern");
        try{			
			userService.validateUserPattern(pattern);	
			sessionProducer.setDeviceRegistered(true);
			utilService.redirectToURL("../app/home/home.xhtml");
		}catch(Exception e){
			String msg = (e.getMessage()!=null && !e.getMessage().isEmpty()?e.getMessage():e.toString());
			loginForm.setInvalidPatterMessage(msg);
		}
	}	
}
