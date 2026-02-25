package com.safebox.controllers.app.account;

import java.math.BigDecimal;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.primefaces.context.RequestContext;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.controllers.common.PageController;
import com.safebox.exception.DlgException;
import com.safebox.repositories.AccountGroupRepository;
import com.safebox.repositories.AccountRepository;
import com.safebox.repositories.AccountTypeRepository;
import com.safebox.services.MessageService;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountGroup;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountType;

@Named
@RequestScoped
public class EditAccountController extends EditDialogController<Account, AccountController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private EditAccountForm editAccountForm;	
	
	@Inject
	private AccountRepository accountService;	
	
	@Inject
	private AccountTypeRepository accountTypeService;
	
	@Inject
	private AccountGroupRepository accountGroupService;
	
	@Inject
	private MessageService messageService;

	@Override
	public void save() throws Exception {
		Account newAccount = createModel();				
		
		if(editAccountForm.getEditModelObj()==null){
			accountService.save(newAccount);
		}else{
			newAccount.setDeleted(((Account)editAccountForm.getEditModelObj()).isDeleted());
			newAccount.setId(editAccountForm.getEditModelObj().getId());
			accountService.update(newAccount);
		}
						
		editAccountForm.getParentController().refresh();
		messageService.displayApplicationInfoMessage(editAccountForm.getEditModelObj()==null?"Account added successfully":"Account updated successfully");					
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);
	}

	@Override
	public void initializeForm(AccountController parentController, Account editModel) throws Exception {
		
		editAccountForm.setParentController(parentController);
		editAccountForm.setEditModelObj(editModel);	
		editAccountForm.setAccountTypes(new OptionSelection<AccountType, String>());
		editAccountForm.setGroups(new OptionSelection<AccountGroup, String>());
		
		editAccountForm.getAccountTypes().addList(accountTypeService.findAllNotDeleted(), "type");
		editAccountForm.getGroups().addList(accountGroupService.findAllCurrent(), "groupName");
		
		populateEditField();
		
	}

	@Override
	public void populateEditField() {
		if(editAccountForm.getEditModelObj()!=null){
			editAccountForm.setAccountName(((Account)editAccountForm.getEditModelObj()).getName());
			editAccountForm.getAccountTypes().setSelectedValue(((Account)editAccountForm.getEditModelObj()).getAccountType());
			editAccountForm.setRoundUp(((Account)editAccountForm.getEditModelObj()).isRoundUp());
			editAccountForm.setFloorBalance(((Account)editAccountForm.getEditModelObj()).getFloorBalance());
			editAccountForm.setAccountLimit(((Account)editAccountForm.getEditModelObj()).getAccountLimit());	
			editAccountForm.getGroups().setSelectedValue(((Account)editAccountForm.getEditModelObj()).getAccountGroup());	
			editAccountForm.setHideHome(((Account)editAccountForm.getEditModelObj()).isHideFromHome());
		}else{
			editAccountForm.setAccountName("");				
			editAccountForm.setRoundUp(false);
			editAccountForm.setFloorBalance(new BigDecimal(0));
			editAccountForm.setAccountLimit(new BigDecimal(0));
			if(editAccountForm.getAccountTypes().isEmpty()){
				editAccountForm.getAccountTypes().setSelectedValue(null);
			}else{
				editAccountForm.getAccountTypes().setSelectedValue(editAccountForm.getAccountTypes().getKeyAt(0));
			}
			editAccountForm.getGroups().setSelectedValue(null);
			editAccountForm.setHideHome(false);
		}
	}

	@Override
	public Account createModel() {
		Account account = (editAccountForm.getEditModelObj()!=null?editAccountForm.getEditModelObj().createCopy():new Account());
		
		account.setName(editAccountForm.getAccountName());
		account.setAccountType(editAccountForm.getAccountTypes().getSelectedValue());	
		account.setRoundUp(editAccountForm.isRoundUp());
		account.setFloorBalance(editAccountForm.getFloorBalance());
		account.setAccountLimit(editAccountForm.getAccountLimit());
		account.setAccountGroup(editAccountForm.getGroups().getSelectedValue());
		account.setHideFromHome(editAccountForm.isHideHome());		
		
		return account;
	}

}
