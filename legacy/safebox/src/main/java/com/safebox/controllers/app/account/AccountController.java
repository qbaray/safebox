package com.safebox.controllers.app.account;

import java.io.IOException;
import java.math.BigDecimal;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.common.service.UtilService;
import com.common.standard.OptionSelection;
import com.safebox.conf.ui.StatusOption;
import com.safebox.controllers.app.MainPageForm;
import com.safebox.controllers.app.audit.AuditController;
import com.safebox.controllers.common.PageController;
import com.safebox.exception.AppException;
import com.safebox.producers.SessionProducer;
import com.safebox.repositories.AccountRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;

@Named
@RequestScoped
public class AccountController extends PageController {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private AccountForm accountForm;
	
	@Inject
	private AccountRepository accountService; 
	
	@Inject
	private MainPageForm mainPageForm;
	
	@Inject
	private EditAccountController editAccountController;
	
	@Inject
	private AuditController auditController;	

	@Inject
	private SessionProducer sessionProducer;
	
	@Inject
	private UtilService utilService;	
	
	@Override
	public void initializeForm() throws Exception {
		if(accountForm.isInitialized()){
			return;
		}
		
		accountForm.setStatusOptions(new OptionSelection<StatusOption, String>());
		accountForm.getStatusOptions().addOption(StatusOption.CURRENT, StatusOption.CURRENT.getValue());
		accountForm.getStatusOptions().addOption(StatusOption.DELETED, StatusOption.DELETED.getValue());
		accountForm.getStatusOptions().setSelectedValue(StatusOption.CURRENT);
		
		refresh();
		
		accountForm.setInitialized(true);
	}
	
	@Override
	public void refresh() throws Exception {
		if(accountForm.getStatusOptions().getSelectedValue().toString().equals(StatusOption.CURRENT.toString())){
			accountForm.setAddEnabled(true);
			accountForm.setListAccounts(accountService.findAllNotDeleted());
		}else if(accountForm.getStatusOptions().getSelectedValue().toString().equals(StatusOption.DELETED.toString())){
			accountForm.setAddEnabled(false);
			accountForm.setListAccounts(accountService.findAllDeleted());
		}else{
			accountForm.setAddEnabled(false);
			throw new AppException("Invalid Status Option");
		}
		
		accountForm.setFilteredAccounts(accountForm.getListAccounts());
	}
	
	public String resolveFieldColor(int rowIndex){
		String color = accountForm.getAccountColorTemplate()[0];
		
		if(rowIndex < accountForm.getFilteredAccounts().size()){
			if(accountForm.getFilteredAccounts().get(rowIndex).getRealBalance().doubleValue()<0){
				color = accountForm.getAccountColorTemplate()[2];
			}else{
				if(accountForm.getFilteredAccounts().get(rowIndex).getRealBalance().doubleValue()<accountForm.getFilteredAccounts().get(rowIndex).getFloorBalance().doubleValue()){
					color = accountForm.getAccountColorTemplate()[1];
				}
			}
		}
		
		return color;
	}
	
	public void onNew() throws Exception{
		prepareEditDialog("New Account");
		editAccountController.initializeForm(this,  null);
		mainPageForm.getPageDialog().open();
	}
	
	public void onEdit(int rowIndex) throws Exception{
		prepareEditDialog("Edit Account");
		editAccountController.initializeForm(this,  accountForm.getFilteredAccounts().get(rowIndex));
		mainPageForm.getPageDialog().open();
	}
	
	public void openAudit(int rowIndex) throws Exception{		
		auditController.initializeForm(accountForm.getFilteredAccounts().get(rowIndex).getId(), Account.class);
		auditController.open();
	}
	
	public void onDelete(int rowIndex) throws Exception{
		accountService.markDeleted(accountForm.getFilteredAccounts().get(rowIndex));	
		refresh();
	}
	
	public void onRecover(int rowIndex) throws Exception{
		accountService.recover(accountForm.getFilteredAccounts().get(rowIndex));		
		refresh();
	}
	
	private void prepareEditDialog(String header){
		mainPageForm.getPageDialog().reset();
		mainPageForm.getPageDialog().setWidth("40%");
		mainPageForm.getPageDialog().setHeader(header);
		mainPageForm.getPageDialog().setModal(true);
		mainPageForm.getPageDialog().setResizable(false);	
		mainPageForm.getPageDialog().setSrc("../../pages/app/account/editaccount.xhtml");
	}	

	public String resolveUsedPercValue(BigDecimal value){
		return (value!=null?value.intValue() + "%":"");
	}
	
	public void goAccountTransactions(final String accountId) throws IOException {		
		sessionProducer.getUser().addParam("accountId", accountId);		
		utilService.redirectToURL("/safebox/pages/app/transactions/transactions.xhtml");
	}	
}
