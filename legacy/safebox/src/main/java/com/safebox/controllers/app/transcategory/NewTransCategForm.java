package com.safebox.controllers.app.transcategory;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.enums.InOut;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;

@Named
@ViewScoped
public class NewTransCategForm extends EditDialogForm<TransactionCategory, TransCategoryController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Name of Category
	 */
	private String categoryName;
	
	/**
	 * List (Both/In/Out)
	 */
	private OptionSelection<InOut, String> listInOut;

	/**
	 * Flag to determine whether a category requires to select Transfer To Account
	 */
	private boolean reqTransfAccount;
	
	/**
	 * @return the categoryName
	 */
	public String getCategoryName() {
		return categoryName;
	}

	/**
	 * @param categoryName the categoryName to set
	 */
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	/**
	 * @return the listInOut
	 */
	public OptionSelection<InOut, String> getListInOut() {
		return listInOut;
	}

	/**
	 * @param listInOut the listInOut to set
	 */
	public void setListInOut(OptionSelection<InOut, String> listInOut) {
		this.listInOut = listInOut;
	}

	@Override
	public TransactionCategory getEditModelObj() {
		return this.editModelObj;
	}

	public boolean isReqTransfAccount() {
		return reqTransfAccount;
	}

	public void setReqTransfAccount(boolean reqTransfAccount) {
		this.reqTransfAccount = reqTransfAccount;
	}			
}
