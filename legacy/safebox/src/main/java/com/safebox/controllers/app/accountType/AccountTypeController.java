package com.safebox.controllers.app.accountType;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.standard.OptionSelection;
import com.safebox.controllers.app.MainPageForm;
import com.safebox.controllers.app.audit.AuditController;
import com.safebox.controllers.common.PageController;
import com.safebox.repositories.AccountTypeRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountType;

@Named
@RequestScoped
public class AccountTypeController extends PageController {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private AccountTypeForm accountTypeForm;	
	
	@Inject
	private AccountTypeRepository accountTypeService;
	
	@Inject
	private MainPageForm mainPageForm;
	
	@Inject
	private EditAccountTypeController editAccountTypeController;
	
	@Inject
	private AuditController auditController;

	@Override
	public void initializeForm() throws Exception {
		if(accountTypeForm.isInitialized()){
			return;
		}		
		
		accountTypeForm.setStatusOptions(new OptionSelection<String, String>());
		accountTypeForm.getStatusOptions().addOption("CURRENT", "Active");
		accountTypeForm.getStatusOptions().addOption("DELETED", "Inactive");
		accountTypeForm.getStatusOptions().setSelectedValue("CURRENT");
		
		refresh();
		
		accountTypeForm.setInitialized(true);
	}
	
	@Override
	public void refresh() throws Exception {
		if(accountTypeForm.getStatusOptions().getSelectedValue().equals("CURRENT")){
			accountTypeForm.setAddEnabled(true);
			accountTypeForm.setListAccountTypes(accountTypeService.findAllNotDeleted());
		}else if(accountTypeForm.getStatusOptions().getSelectedValue().equals("DELETED")){
			accountTypeForm.setAddEnabled(false);
			accountTypeForm.setListAccountTypes(accountTypeService.findAllDeleted());
		}else{
			accountTypeForm.setAddEnabled(false);
			throw new Exception("Invalid Status Option");
		}
		
		accountTypeForm.setFilteredAccountTypes(accountTypeForm.getListAccountTypes());
	}
	
	public void onNew() throws Exception{
		prepareEditDialog("New Account Type");
		editAccountTypeController.initializeForm(this,  null);
		mainPageForm.getPageDialog().setWidth("40%");
		mainPageForm.getPageDialog().open();
	}
	
	public void onEdit(int rowIndex) throws Exception{
		prepareEditDialog("Edit Account Type");
		editAccountTypeController.initializeForm(this,  accountTypeForm.getFilteredAccountTypes().get(rowIndex));
		mainPageForm.getPageDialog().setWidth("40%");
		mainPageForm.getPageDialog().open();
	}
	
	public void openAudit(int rowIndex) throws Exception{		
		auditController.initializeForm(accountTypeForm.getFilteredAccountTypes().get(rowIndex).getId(), AccountType.class);
		auditController.open();
	}
	
	public void onDelete(int rowIndex) throws Exception{
		accountTypeService.markDeleted(accountTypeForm.getFilteredAccountTypes().get(rowIndex));			
		refresh();
	}
	
	public void onRecover(int rowIndex) throws Exception{
		accountTypeService.recover(accountTypeForm.getFilteredAccountTypes().get(rowIndex));		
		refresh();
	}
	
	private void prepareEditDialog(String header){
		mainPageForm.getPageDialog().reset();
		mainPageForm.getPageDialog().setHeader(header);
		mainPageForm.getPageDialog().setModal(true);
		mainPageForm.getPageDialog().setResizable(false);	
		mainPageForm.getPageDialog().setSrc("../../pages/app/accounttype/editaccounttype.xhtml");
	}	

}
