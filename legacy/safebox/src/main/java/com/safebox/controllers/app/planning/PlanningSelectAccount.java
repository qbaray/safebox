package com.safebox.controllers.app.planning;

import com.safeboxJpa.safeboxJpa.model.jpa.Account;

/**
 * Value object to handle selected accounts
 * to retrieve information from in Planning
 * @author Ray
 *
 */
public class PlanningSelectAccount {

	public PlanningSelectAccount(Account account, boolean selected){
		this.account = account;
		this.selected = selected;
	}
	
	/**
	 * The Account
	 */
	private Account account;
	
	/**
	 * Flag to determine whether this account has been selected
	 */
	private boolean selected;

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}	
}
