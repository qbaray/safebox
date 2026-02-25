package com.safebox.controllers.user;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.common.standard.OptionSelection;
import com.safebox.controllers.app.MainPageController;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.controllers.common.PageController;
import com.safebox.repositories.AccountRepository;
import com.safebox.repositories.UserRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.User;

@Named
@RequestScoped
public class UserSettingController extends EditDialogController<User, MainPageController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private UserSettingForm userSettingForm;
	
	@Inject
	private AccountRepository accountService;
	
	@Inject
	private UserRepository userService;

	@Inject
	private MessageService messageService; 
	
	@Override
	public void save() throws Exception {
		userSettingForm.getEditModelObj().setDefaultTransAccount(userSettingForm.getDefaultTransaccounts().getSelectedValue());
		userService.update(userSettingForm.getEditModelObj());
		messageService.displayApplicationInfoMessage("User Settings have successfully been updated");			
		userSettingForm.setXhtmlPath(null);
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
	}
	
	public void cancel(){
		userSettingForm.setXhtmlPath(null);		
	}

	@Override
	public void initializeForm(MainPageController parentController,
			User editModel) throws Exception {
		userSettingForm.setParentController(parentController);
		userSettingForm.setEditModelObj(editModel);
		userSettingForm.setDefaultTransaccounts(new OptionSelection<Account, String>());
		populateEditField();
	}

	@Override
	public void populateEditField() throws Exception {
		userSettingForm.getDefaultTransaccounts().addList(accountService.findAllNotDeleted(), "name");
		userSettingForm.getDefaultTransaccounts().setSelectedValue(userSettingForm.getEditModelObj().getDefaultTransAccount());
	}

	@Override
	public User createModel() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

}
