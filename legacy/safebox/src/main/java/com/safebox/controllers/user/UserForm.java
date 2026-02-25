package com.safebox.controllers.user;


import com.safebox.controllers.person.PersonForm;

public class UserForm extends PersonForm{
	
	/**
	 * 
	 */
	protected static final long serialVersionUID = 1L;

	/**
	 * Holds user's name
	 */
	protected String userName;	
	
	/**
	 * Holds user's unencrypted password
	 */
	protected String password;	
	
	/**
	 * Holds matching password
	 */
	protected String password2;		
		

	/**
	 * @return the userName
	 */
	public String getUserName() {
		return userName;
	}


	/**
	 * @param userName the userName to set
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}


	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}


	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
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
}
