package com.safebox.services;

import java.io.Serializable;

import javax.faces.application.FacesMessage;
import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

@Named
@ViewScoped
public class MessageForm implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private FacesMessage message;

	public FacesMessage getMessage() {
		return message;
	}

	public void setMessage(FacesMessage message) {
		this.message = message;
	}	
	
}

