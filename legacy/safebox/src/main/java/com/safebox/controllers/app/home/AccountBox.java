package com.safebox.controllers.app.home;

import com.safeboxJpa.safeboxJpa.model.jpa.Account;

public class AccountBox{
	
	public AccountBox(Account account, String color){
		this.account = account;
		this.color = color;
	}

	private Account account;
	
	private String color;

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
	
	
}
