package com.safebox.controllers.user;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

@Named
@ViewScoped
public class LoginForm extends UserForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Message to display when pattern entered is invalid
	 */
	private String invalidPatterMessage;
	
	private String onLoadDisplayMessage;
	
	/**
	 * @return the invalidPatterMessage
	 */
	public String getInvalidPatterMessage() {
		return invalidPatterMessage;
	}

	/**
	 * @param invalidPatterMessage the invalidPatterMessage to set
	 */
	public void setInvalidPatterMessage(String invalidPatterMessage) {
		this.invalidPatterMessage = invalidPatterMessage;
	}

	public String getOnLoadDisplayMessage() {
		return onLoadDisplayMessage;
	}

	public void setOnLoadDisplayMessage(String onLoadDisplayMessage) {
		this.onLoadDisplayMessage = onLoadDisplayMessage;
	}				
}
