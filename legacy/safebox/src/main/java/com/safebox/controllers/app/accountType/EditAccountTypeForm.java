package com.safebox.controllers.app.accountType;

import java.util.List;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountType;

@Named
@ViewScoped
public class EditAccountTypeForm extends EditDialogForm<AccountType, AccountTypeController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;		
	
	private String accountType;	
	
	/**
	 * List (Yes/No)
	 */
	private OptionSelection<String, String> hasLimitOption;

	/**
	 * List of active categories
	 */
	private List<CategorySelect> listCategoriesActive;
	
	/**
	 * @return the accountType
	 */
	public String getAccountType() {
		return accountType;
	}

	/**
	 * @param accountType the accountType to set
	 */
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	/**
	 * @return the hasLimitOption
	 */
	public OptionSelection<String, String> getHasLimitOption() {
		return hasLimitOption;
	}

	/**
	 * @param hasLimitOption the hasLimitOption to set
	 */
	public void setHasLimitOption(OptionSelection<String, String> hasLimitOption) {
		this.hasLimitOption = hasLimitOption;
	}
	
	public List<CategorySelect> getListCategoriesActive() {
		return listCategoriesActive;
	}

	public void setListCategoriesActive(List<CategorySelect> listCategoriesActive) {
		this.listCategoriesActive = listCategoriesActive;
	}

	@Override
	public AccountType getEditModelObj() {
		return this.editModelObj;
	}
}
