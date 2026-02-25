package com.safebox.controllers.app.passcode;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.safebox.controllers.common.PageForm;

@Named
@ViewScoped
public class SetupPasscodeForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String passCode;

	public String getPassCode() {
		return passCode;
	}

	public void setPassCode(String passCode) {
		this.passCode = passCode;
	}		
}
