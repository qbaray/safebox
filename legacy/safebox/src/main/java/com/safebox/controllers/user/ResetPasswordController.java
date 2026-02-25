package com.safebox.controllers.user;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.service.UtilService;
import com.safebox.producers.SessionProducer;

@Named
@RequestScoped
public class ResetPasswordController extends UserController{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private UtilService utilService;
	
	public void cancelReset(){
		try{
			utilService.redirectToURL("../login/userpass.xhtml");
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	@Inject
	protected SessionProducer sessionProducer;
	
	public void initController(){
		sessionProducer.getUser().setLoggedIn(false);
	}

}
