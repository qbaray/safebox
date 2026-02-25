package com.safebox.controllers.app.transdescription;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.enums.InOut;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

@Named
@ViewScoped
public class EditTransDescForm extends EditDialogForm<TransactionDescription, TransDescriptionController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Category for this description
	 */
	private TransactionCategory transCategory;
	
	/**
	 * List of Categories
	 */
	private OptionSelection<TransactionCategory, String> categories;
	
	/**
	 * List (Both/In/Out)
	 */
	private OptionSelection<InOut, String> listInOut;
	
	/**
	 * Description
	 */
	private String description;

	/**
	 * @return the transCategory
	 */
	public TransactionCategory getTransCategory() {
		return transCategory;
	}

	/**
	 * @param transCategory the transCategory to set
	 */
	public void setTransCategory(TransactionCategory transCategory) {
		this.transCategory = transCategory;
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

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	public OptionSelection<TransactionCategory, String> getCategories() {
		return categories;
	}

	public void setCategories(OptionSelection<TransactionCategory, String> categories) {
		this.categories = categories;
	}

	@Override
	public TransactionDescription getEditModelObj() {
		return this.editModelObj;
	}
}
