package com.safebox.controllers.user;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.safebox.producers.SessionProducer;


@Named
@ViewScoped
public class RegisterForm extends UserForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	protected SessionProducer sessionProducer;
	
	public void initController(){
		sessionProducer.getUser().setLoggedIn(false);
	}
}
