package com.safebox.controllers.user;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.OptionSelection;
import com.safebox.controllers.app.MainPageController;
import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.User;

@Named
@ViewScoped
public class UserSettingForm extends EditDialogForm<User, MainPageController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Path to XHTML GUI file
	 */
	private String xhtmlPath;
	
	/**
	 * List of accounts to choose from in order to set a default transaction account
	 */
	private OptionSelection<Account, String> defaultTransaccounts;

	public OptionSelection<Account, String> getDefaultTransaccounts() {
		return defaultTransaccounts;
	}

	public void setDefaultTransaccounts(
			OptionSelection<Account, String> defaultTransaccounts) {
		this.defaultTransaccounts = defaultTransaccounts;
	}

	public String getXhtmlPath() {
		return xhtmlPath;
	}

	public void setXhtmlPath(String xhtmlPath) {
		this.xhtmlPath = xhtmlPath;
	}

	@Override
	public User getEditModelObj() {
		return this.editModelObj;
	}		
	
	
}
