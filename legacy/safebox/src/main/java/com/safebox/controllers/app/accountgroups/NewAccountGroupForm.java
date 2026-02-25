package com.safebox.controllers.app.accountgroups;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountGroup;

@Named
@ViewScoped
public class NewAccountGroupForm extends EditDialogForm<AccountGroup, AccountGroupController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String groupName;

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	@Override
	public AccountGroup getEditModelObj() {
		return this.editModelObj;
	}
	
	

}
