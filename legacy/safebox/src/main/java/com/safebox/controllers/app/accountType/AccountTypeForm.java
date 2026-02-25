package com.safebox.controllers.app.accountType;

import java.util.List;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.PageForm;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountType;

@Named
@ViewScoped
public class AccountTypeForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * List of Account Types
	 */
	private List<AccountType> listAccountTypes;
	
	/**
	 * List of Filtered Account Types
	 */
	private List<AccountType> filteredAccountTypes;
	
	/**
	 * Selected Account Type
	 */
	private AccountType selectedAccountType;
	
	/**
	 * List of Status Options (Current, Deleted)
	 */
	private OptionSelection<String, String> statusOptions;
	
	/**
	 * Flag to determine whether Add button will be enabled.
	 * If Deleted is selected, Add button will be disabled
	 */
	private boolean addEnabled;

	/**
	 * @return the listAccountTypes
	 */
	public List<AccountType> getListAccountTypes() {
		return listAccountTypes;
	}

	/**
	 * @param listAccountTypes the listAccountTypes to set
	 */
	public void setListAccountTypes(List<AccountType> listAccountTypes) {
		this.listAccountTypes = listAccountTypes;
	}

	/**
	 * @return the filteredAccountTypes
	 */
	public List<AccountType> getFilteredAccountTypes() {
		return filteredAccountTypes;
	}

	/**
	 * @param filteredAccountTypes the filteredAccountTypes to set
	 */
	public void setFilteredAccountTypes(List<AccountType> filteredAccountTypes) {
		this.filteredAccountTypes = filteredAccountTypes;
	}

	/**
	 * @return the selectedAccountType
	 */
	public AccountType getSelectedAccountType() {
		return selectedAccountType;
	}

	/**
	 * @param selectedAccountType the selectedAccountType to set
	 */
	public void setSelectedAccountType(AccountType selectedAccountType) {
		this.selectedAccountType = selectedAccountType;
	}

	/**
	 * @return the statusOptions
	 */
	public OptionSelection<String, String> getStatusOptions() {
		return statusOptions;
	}

	/**
	 * @param statusOptions the statusOptions to set
	 */
	public void setStatusOptions(OptionSelection<String, String> statusOptions) {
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
}
