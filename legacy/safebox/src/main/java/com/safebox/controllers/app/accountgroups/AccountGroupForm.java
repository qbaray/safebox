package com.safebox.controllers.app.accountgroups;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.common.standard.OptionSelection;
import com.safebox.conf.ui.StatusOption;
import com.safebox.controllers.common.PageForm;

@Named
@ViewScoped
public class AccountGroupForm extends PageForm {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * List of options (Current, Deleted)
	 */
	private OptionSelection<StatusOption, String> selectOptions;

	/**
	 * Flag to determine whether Add button will be enabled.
	 * If Deleted is selected, Add button will be disabled
	 */
	private boolean addEnabled;
	
	public OptionSelection<StatusOption, String> getSelectOptions() {
		return selectOptions;
	}

	public void setSelectOptions(OptionSelection<StatusOption, String> selectOptions) {
		this.selectOptions = selectOptions;
	}

	public boolean isAddEnabled() {
		return addEnabled;
	}

	public void setAddEnabled(boolean addEnabled) {
		this.addEnabled = addEnabled;
	}
	
	

}
