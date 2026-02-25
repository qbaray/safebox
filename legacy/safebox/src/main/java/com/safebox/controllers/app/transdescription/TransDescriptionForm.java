package com.safebox.controllers.app.transdescription;

import java.util.List;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.common.standard.OptionSelection;
import com.safebox.conf.ui.StatusOption;
import com.safebox.controllers.common.PageForm;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

@Named
@ViewScoped
public class TransDescriptionForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * List of Categories
	 */
	private OptionSelection<TransactionCategory, String> categories;

	/**
	 * List of descriptions
	 */
	private List<TransactionDescription> listDescriptions;
	
	/**
	 * Filtered Description
	 */
	private List<TransactionDescription> filterdDescriptions;
	
	/**
	 * Selected description in data table
	 */
	private TransactionDescription selectedDescription;
	
	/**
	 * Selection of Current or Deleted
	 */
	private OptionSelection<StatusOption, String> statusSelection;
	
	/**
	 * Flag to determine whether Add button will be enabled.
	 * If Deleted is selected, Add button will be disabled
	 */
	private boolean addEnabled;

	/**
	 * @return the listDescriptions
	 */
	public List<TransactionDescription> getListDescriptions() {
		return listDescriptions;
	}

	/**
	 * @param listDescriptions the listDescriptions to set
	 */
	public void setListDescriptions(List<TransactionDescription> listDescriptions) {
		this.listDescriptions = listDescriptions;
	}

	/**
	 * @return the filterdDescriptions
	 */
	public List<TransactionDescription> getFilterdDescriptions() {
		return filterdDescriptions;
	}

	/**
	 * @param filterdDescriptions the filterdDescriptions to set
	 */
	public void setFilterdDescriptions(
			List<TransactionDescription> filterdDescriptions) {
		this.filterdDescriptions = filterdDescriptions;
	}

	/**
	 * @return the selectedDescription
	 */
	public TransactionDescription getSelectedDescription() {
		return selectedDescription;
	}

	/**
	 * @param selectedDescription the selectedDescription to set
	 */
	public void setSelectedDescription(TransactionDescription selectedDescription) {
		this.selectedDescription = selectedDescription;
	}	
	
	public OptionSelection<StatusOption, String> getStatusSelection() {
		return statusSelection;
	}

	public void setStatusSelection(OptionSelection<StatusOption, String> statusSelection) {
		this.statusSelection = statusSelection;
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
	
	public OptionSelection<TransactionCategory, String> getCategories() {
		return categories;
	}

	public void setCategories(OptionSelection<TransactionCategory, String> categories) {
		this.categories = categories;
	}	
}
