package com.safebox.controllers.app.account;

import java.math.BigDecimal;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountGroup;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountType;

@Named
@ViewScoped
public class EditAccountForm extends EditDialogForm<Account, AccountController> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Name of the account
	 */
	private String accountName;	
	
	/**
	 * Flag which determines whether transactions on this account should be ronded up
	 */
	private boolean roundUp;
	
	/**
	 * Flag to determine whether hide this account from home screen
	 */
	private boolean hideHome;
	
	/**
	 * Floor balance on this account
	 */
	private BigDecimal floorBalance;
	
	/**
	 * Limit amount on this account, if account type supports limit
	 */
	private BigDecimal accountLimit;
	
	/**
	 * List of Account Types
	 */
	private OptionSelection<AccountType, String> accountTypes;
	
	/**
	 * List of Account Groups this account might be associated to
	 */
	private OptionSelection<AccountGroup, String> groups;		

	/**
	 * @return the accountName
	 */
	public String getAccountName() {
		return accountName;
	}

	/**
	 * @param accountName the accountName to set
	 */
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	/**
	 * @return the roundUp
	 */
	public boolean isRoundUp() {
		return roundUp;
	}

	/**
	 * @param roundUp the roundUp to set
	 */
	public void setRoundUp(boolean roundUp) {
		this.roundUp = roundUp;
	}

	/**
	 * @return the floorBalance
	 */
	public BigDecimal getFloorBalance() {
		return floorBalance;
	}

	/**
	 * @param floorBalance the floorBalance to set
	 */
	public void setFloorBalance(BigDecimal floorBalance) {
		this.floorBalance = floorBalance;
	}

	/**
	 * @return the accountLimit
	 */
	public BigDecimal getAccountLimit() {
		return accountLimit;
	}

	/**
	 * @param accountLimit the accountLimit to set
	 */
	public void setAccountLimit(BigDecimal accountLimit) {
		this.accountLimit = accountLimit;
	}	

	public OptionSelection<AccountType, String> getAccountTypes() {
		return accountTypes;
	}

	public void setAccountTypes(OptionSelection<AccountType, String> accountTypes) {
		this.accountTypes = accountTypes;
	}

	public OptionSelection<AccountGroup, String> getGroups() {
		return groups;
	}

	public void setGroups(OptionSelection<AccountGroup, String> groups) {
		this.groups = groups;
	}

	public boolean isHideHome() {
		return hideHome;
	}

	public void setHideHome(boolean hideHome) {
		this.hideHome = hideHome;
	}

	@Override
	public Account getEditModelObj() {
		return this.editModelObj;
	}			
}
