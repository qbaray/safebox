package com.safebox.controllers.user;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.safebox.controllers.app.MainPageController;
import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.jpa.User;

@Named
@ViewScoped
public class ChangePasswordForm extends EditDialogForm<User, MainPageController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String password1;
	
	private String password2;

	/**
	 * @return the password1
	 */
	public String getPassword1() {
		return password1;
	}

	/**
	 * @param password1 the password1 to set
	 */
	public void setPassword1(String password1) {
		this.password1 = password1;
	}

	/**
	 * @return the password2
	 */
	public String getPassword2() {
		return password2;
	}

	/**
	 * @param password2 the password2 to set
	 */
	public void setPassword2(String password2) {
		this.password2 = password2;
	}

	@Override
	public User getEditModelObj() {
		return this.editModelObj;
	}		
}
