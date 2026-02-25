package com.safebox.controllers.app.transaction;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.PageForm;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;

@Named
@ViewScoped
public class TransactionForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;			

	private OptionSelection<Account, String> accountOptions;						
	
	private SearchFilter searchFilter;
	
	/**
	 * Flag to determine whether to set the selected account
	 * in the multi-selection list if this is the first time
	 * multi selection is used in a search
	 */
	private boolean setSelectedAccountInMultiOption;

	public OptionSelection<Account, String> getAccountOptions() {
		return accountOptions;
	}

	public void setAccountOptions(OptionSelection<Account, String> accountOptions) {
		this.accountOptions = accountOptions;		
	}

	public SearchFilter getSearchFilter() {
		return searchFilter;
	}

	public void setSearchFilter(SearchFilter searchFilter) {
		this.searchFilter = searchFilter;
	}

	public boolean isSetSelectedAccountInMultiOption() {
		return setSelectedAccountInMultiOption;
	}

	public void setSetSelectedAccountInMultiOption(boolean setSelectedAccountInMultiOption) {
		this.setSelectedAccountInMultiOption = setSelectedAccountInMultiOption;
	}			
}
