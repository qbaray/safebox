package com.safebox.controllers.app.billing.autopay;

import java.util.List;

import com.common.standard.OptionSelection;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

/**
 * Bean class representing a bill set for auto payments
 * @author Ray
 *
 */
public class AutoPayBill {
	
	public AutoPayBill(Billing bill, List<Account> lisAccounts, Account selectedAccount) {
		this.bill = bill;
		this.listPayFromAccounts = new OptionSelection<>();
		this.listPayFromAccounts.addList(lisAccounts, "name");
		this.listPayFromAccounts.setSelectedValue(selectedAccount);
	}

	/**
	 * The bill
	 */
	private Billing bill;
	
	/**
	 * List of accounts to select from
	 */
	private OptionSelection<Account, String> listPayFromAccounts;

	public Billing getBill() {
		return bill;
	}

	public void setBill(Billing bill) {
		this.bill = bill;
	}

	public OptionSelection<Account, String> getListPayFromAccounts() {
		return listPayFromAccounts;
	}

	public void setListPayFromAccounts(OptionSelection<Account, String> listPayFromAccounts) {
		this.listPayFromAccounts = listPayFromAccounts;
	}
}
