package com.safebox.controllers.app.accountgroups;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.standard.OptionSelection;
import com.safebox.conf.ui.StatusOption;
import com.safebox.controllers.app.MainPageForm;
import com.safebox.controllers.common.PageController;
import com.safebox.repositories.AccountGroupRepository;
import com.safebox.services.MessageService;

@Named
@RequestScoped
public class AccountGroupController extends PageController {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private AccountGroupForm accountGroupForm;
	
	@Inject
	private AccountGroupRepository accountGroupService;
	
	@Inject
	private AccountGroupDataTable accountGroupDataTable;
	
	@Inject
	private MainPageForm mainPageForm;
	
	@Inject
	private NewAccountGroupController newAccountGroupController;
	
	@Inject
	private MessageService messageService;

	@Override
	public void refresh() {
		if(accountGroupForm.getSelectOptions().getSelectedValue().equals(StatusOption.CURRENT)){
			accountGroupDataTable.setValues(accountGroupService.findAllCurrent());
			accountGroupForm.setAddEnabled(true);
		}else if(accountGroupForm.getSelectOptions().getSelectedValue().equals(StatusOption.DELETED)){
			accountGroupForm.setAddEnabled(false);
			accountGroupDataTable.setValues(accountGroupService.findAllDeleted());
		}else{
			accountGroupForm.setAddEnabled(false);
			messageService.displayApplicationErrorMessage("Selection Option not valid");			
		}
	}

	@Override
	public void initializeForm() {
		if(accountGroupForm.isInitialized()){
			return;
		}
		
		accountGroupForm.setSelectOptions(new OptionSelection<StatusOption, String>());		
		accountGroupForm.getSelectOptions().addOption(StatusOption.CURRENT, StatusOption.CURRENT.getValue());
		accountGroupForm.getSelectOptions().addOption(StatusOption.DELETED, StatusOption.DELETED.getValue());
		accountGroupForm.getSelectOptions().setSelectedValue(StatusOption.CURRENT);
		
		refresh();
		
		accountGroupForm.setInitialized(true);
	}

	
	public void onNew(){
		prepareEditDialog("New Account Group");
		newAccountGroupController.initializeForm(this,  null);
		mainPageForm.getPageDialog().open();
	}
	
	public void onEdit(int rowIndex){
		prepareEditDialog("Edit Account Group");
		newAccountGroupController.initializeForm(this, accountGroupDataTable.getFilteredValues().get(rowIndex));
		mainPageForm.getPageDialog().open();
	}
	
	public void onDelete(int rowIndex) throws Exception{
		accountGroupService.markDeleted(accountGroupDataTable.getFilteredValues().get(rowIndex));		
		refresh();
	}
	
	public void onRecover(int rowIndex) throws Exception{
		accountGroupService.recover(accountGroupDataTable.getFilteredValues().get(rowIndex));		
		refresh();
	}
	
	public void openAudit(int rowIndex){
		
	}
	
	private void prepareEditDialog(String header){
		mainPageForm.getPageDialog().reset();
		mainPageForm.getPageDialog().setWidth("45%");
		mainPageForm.getPageDialog().setHeader(header);
		mainPageForm.getPageDialog().setModal(true);
		mainPageForm.getPageDialog().setResizable(false);	
		mainPageForm.getPageDialog().setSrc("../../pages/app/accountgroups/editaccountgroup.xhtml");
	}
}
