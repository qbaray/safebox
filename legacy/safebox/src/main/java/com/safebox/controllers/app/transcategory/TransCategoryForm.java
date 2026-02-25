package com.safebox.controllers.app.transcategory;

import java.util.List;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.common.standard.OptionSelection;
import com.safebox.conf.ui.StatusOption;
import com.safebox.controllers.common.PageForm;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;

@Named
@ViewScoped
public class TransCategoryForm extends PageForm {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * List of Categories
	 */
	private List<TransactionCategory> listTransCategories;
	
	/**
	 * Filtered List
	 */
	private List<TransactionCategory> filteredTransCategories;
	
	/**
	 * Selected Category
	 */
	private TransactionCategory selectedCategory;
	
	/**
	 * List of options (Current, Deleted)
	 */
	private OptionSelection<StatusOption, String> selectOptions;
	
	/**
	 * Flag to determine whether Add button will be enabled.
	 * If Deleted is selected, Add button will be disabled
	 */
	private boolean addEnabled;

	/**
	 * @return the listTransCategories
	 */
	public List<TransactionCategory> getListTransCategories() {
		return listTransCategories;
	}

	/**
	 * @param listTransCategories the listTransCategories to set
	 */
	public void setListTransCategories(List<TransactionCategory> listTransCategories) {
		this.listTransCategories = listTransCategories;
	}

	/**
	 * @return the selectedCategory
	 */
	public TransactionCategory getSelectedCategory() {
		return selectedCategory;
	}

	/**
	 * @param selectedCategory the selectedCategory to set
	 */
	public void setSelectedCategory(TransactionCategory selectedCategory) {
		this.selectedCategory = selectedCategory;
	}	

	public OptionSelection<StatusOption, String> getSelectOptions() {
		return selectOptions;
	}

	public void setSelectOptions(OptionSelection<StatusOption, String> selectOptions) {
		this.selectOptions = selectOptions;
	}

	/**
	 * @return the filteredTransCategories
	 */
	public List<TransactionCategory> getFilteredTransCategories() {
		return filteredTransCategories;
	}

	/**
	 * @param filteredTransCategories the filteredTransCategories to set
	 */
	public void setFilteredTransCategories(
			List<TransactionCategory> filteredTransCategories) {
		this.filteredTransCategories = filteredTransCategories;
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
