package com.safebox.controllers.app.account;

import java.util.List;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.common.standard.OptionSelection;
import com.safebox.conf.ui.StatusOption;
import com.safebox.controllers.common.PageForm;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;

@Named
@ViewScoped
public class AccountForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * List of Accounts
	 */
	private List<Account> listAccounts;
	
	/**
	 * List of Filtered Accounts
	 */
	private List<Account> filteredAccounts;
	
	/**
	 * Account selected in data table
	 */
	private Account selectedAccount;
	
	/**
	 * List of Status Options (Current, Deleted)
	 */
	private OptionSelection<StatusOption, String> statusOptions;
	
	/**
	 * Flag to determine whether Add button will be enabled.
	 * If Deleted is selected, Add button will be disabled
	 */
	private boolean addEnabled;
	
	
	/**
	 * Account color
	 */
	final private String[] accountColorTemplate = {"#000000", "#e68c13", "#e02c0c"};
		
	/**
	 * @return the listAccounts
	 */
	public List<Account> getListAccounts() {
		return listAccounts;
	}

	/**
	 * @param listAccounts the listAccounts to set
	 */
	public void setListAccounts(List<Account> listAccounts) {
		this.listAccounts = listAccounts;
	}

	/**
	 * @return the filteredAccounts
	 */
	public List<Account> getFilteredAccounts() {
		return filteredAccounts;
	}

	/**
	 * @param filteredAccounts the filteredAccounts to set
	 */
	public void setFilteredAccounts(List<Account> filteredAccounts) {
		this.filteredAccounts = filteredAccounts;
	}

	/**
	 * @return the selectedAccount
	 */
	public Account getSelectedAccount() {
		return selectedAccount;
	}

	/**
	 * @param selectedAccount the selectedAccount to set
	 */
	public void setSelectedAccount(Account selectedAccount) {
		this.selectedAccount = selectedAccount;
	}

	/**
	 * @return the statusOptions
	 */
	public OptionSelection<StatusOption, String> getStatusOptions() {
		return statusOptions;
	}

	/**
	 * @param statusOptions the statusOptions to set
	 */
	public void setStatusOptions(OptionSelection<StatusOption, String> statusOptions) {
		this.statusOptions = statusOptions;
	}

	/**
	 * @return the addEnabled
	 */
	public boolean isAddEnabled() {
		return addEnabled;
	}

	/**
	 * @param addEnabled the addEnabled to set
	 */
	public void setAddEnabled(boolean addEnabled) {
		this.addEnabled = addEnabled;
	}	

	/**
	 * @return the accountColorTemplate
	 */
	public String[] getAccountColorTemplate() {
		return accountColorTemplate;
	}
}
