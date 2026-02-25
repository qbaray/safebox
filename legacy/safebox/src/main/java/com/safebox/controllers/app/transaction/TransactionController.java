package com.safebox.controllers.app.transaction;

import java.util.ArrayList;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.apache.commons.lang3.StringUtils;

import com.common.service.DateTimeService;
import com.common.standard.OptionSelection;
import com.safebox.conf.ui.FieldColor;
import com.safebox.controllers.app.MainPageForm;
import com.safebox.controllers.app.audit.AuditController;
import com.safebox.controllers.common.PageController;
import com.safebox.producers.SessionProducer;
import com.safebox.repositories.AccountRepository;
import com.safebox.repositories.PlanningRepository;
import com.safebox.repositories.TransactionCategoryRepository;
import com.safebox.repositories.TransactionDescriptionRepository;
import com.safebox.repositories.TransactionRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.Transaction;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

@Named
@RequestScoped
public class TransactionController extends PageController{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private TransactionForm transactionForm;	
	
	@Inject
	private AccountRepository accountService;
	
	@Inject
	private TransactionRepository transactionService;
	
	@Inject
	private MainPageForm mainPageForm;
	
	@Inject
	private EditFieldsController editFieldsController;
	
	@Inject
	private TransactionsDataTable transactionsDataTable;
	
	@Inject
	private TransactionInOutForm transactionInOutForm;
	
	@Inject
	private TransactionInOutController transactionInOutController;
	
	@Inject
	private AuditController auditController;
	
	@Inject
	private DateTimeService dateTimeService;
	
	@Inject
	private SessionProducer sessionProducer;
	
	@Inject
	private TransactionCategoryRepository transactionCategoryService;
	
	@Inject
	private TransactionDescriptionRepository transactionDescriptionService;
	
	@Inject
	private PlanningRepository planningService;
	
	@Inject
	private AccountRepository accountRepository;

	/**
	 * Populate list of accounts
	 * @throws Exception 
	 */
	public void populateListAccounts(final String defaultAccountId) throws Exception{
		if(transactionForm.getSearchFilter()==null || !transactionForm.getSearchFilter().isDisplayDeleted()){				
			transactionForm.getAccountOptions().addList(accountService.findAllNotDeleted(), "name");
		}else{
			transactionForm.getAccountOptions().addList(accountService.findAll(), "name");
		}
		
		if(StringUtils.isNotBlank(defaultAccountId)) {
			final Account account = accountRepository.findById(defaultAccountId);
			transactionForm.getAccountOptions().setSelectedValue(account);
		} else {
			if(sessionProducer.getUser().getDefaultTransAccount()!=null){
				transactionForm.getAccountOptions().setSelectedValue(sessionProducer.getUser().getDefaultTransAccount());
			}else{
				transactionForm.getAccountOptions().setSelectedElementAt(0);
			}	
		}		
	}
	
	@Override
	public void initializeForm() throws Exception {
		if(transactionForm.isInitialized()){
			return;
		}
		
		transactionForm.setAccountOptions(new OptionSelection<Account, String>());
		
		final String defaultAccountId = (String)sessionProducer.getUser().pullParam("accountId");
		
		populateListAccounts(defaultAccountId);
		
		/*Initialize Filter Fields*/			
		transactionForm.setSearchFilter(new  SearchFilter());
		transactionForm.getSearchFilter().setFromDate(dateTimeService.getFirstDateOfMonth().toDate());
		transactionForm.getSearchFilter().setToDate(dateTimeService.getLastDateOfMonth().toDate());
		transactionForm.getSearchFilter().setCategories(new OptionSelection<TransactionCategory, String>());
		transactionForm.getSearchFilter().setDescriptions(new OptionSelection<TransactionDescription, String>());			
		transactionForm.getSearchFilter().getCategories().addList(transactionCategoryService.findAllNotDeleted(), "category");
		
		refresh();
		
		transactionForm.setInitialized(true);
	}

	@Override
	public void refresh() {
		if(transactionForm.getAccountOptions().getSelectedValue()==null){
			transactionForm.getAccountOptions().setSelectedValue(transactionForm.getAccountOptions().getKeyAt(0));
		}
		
		if(transactionForm.getSearchFilter().isAllowMultiSelection()){
			if(transactionForm.isSetSelectedAccountInMultiOption()){
				transactionForm.getAccountOptions().setSelectedValues(new ArrayList<Account>());
				transactionForm.getAccountOptions().getSelectedValues().add(transactionForm.getAccountOptions().getSelectedValue());
				transactionForm.setSetSelectedAccountInMultiOption(false);
			}
		}else{
			transactionForm.setSetSelectedAccountInMultiOption(true);
		}
		
		if(transactionForm.getAccountOptions().getSelectedValue()!=null){				
			if(transactionForm.getSearchFilter().isAllowMultiSelection()){
				transactionForm.getSearchFilter().setFilterAccounts(transactionForm.getAccountOptions().getSelectedValues());
			}else{
				transactionForm.getSearchFilter().setFilterAccounts(new ArrayList<Account>());
				transactionForm.getSearchFilter().getFilterAccounts().add(transactionForm.getAccountOptions().getSelectedValue());
			}
			transactionsDataTable.setValues(transactionService.findTransactionsFromFilter(transactionForm.getSearchFilter()));				
		}
	}
	
	public void onVoid(int rowIndex) throws Exception{
		transactionService.voidTransaction(transactionsDataTable.getFilteredValues().get(rowIndex));			
		refresh();
	}
	
	public void onAudit(int rowIndex) throws Exception{
		auditController.initializeForm(transactionsDataTable.getFilteredValues().get(rowIndex).getId(), Transaction.class);
		auditController.open();
	}
	
	public String resolveAmountFieldColor(int rowIndex){
		String color = FieldColor.DEFAULT.getValue();
		
		if(rowIndex < transactionsDataTable.getFilteredValues().size()){
			if(transactionsDataTable.getFilteredValues().get(rowIndex).getAmount().doubleValue()<0){
				color = FieldColor.RED.getValue();
			}
		}
		
		return color;
	}
	
	public String resolveRealBalanceFieldColor(int rowIndex){
		String color = FieldColor.DEFAULT.getValue();
		
		if(rowIndex < transactionsDataTable.getFilteredValues().size()){
			if(transactionsDataTable.getFilteredValues().get(rowIndex).getAccount().getRealBalance().doubleValue()<0){
				color = FieldColor.RED.getValue();
			}
		}
		
		return color;
	}
	
	public String resolveAvBalanceFieldColor(int rowIndex){
		String color = FieldColor.DEFAULT.getValue();
		
		if(rowIndex < transactionsDataTable.getFilteredValues().size()){
			if(transactionsDataTable.getFilteredValues().get(rowIndex).getAccount().getRealBalance().doubleValue()<0){
				color = FieldColor.RED.getValue();
			}else{
				if(transactionsDataTable.getFilteredValues().get(rowIndex).getAccount().getRealBalance().doubleValue()<transactionsDataTable.getFilteredValues().get(rowIndex).getAccount().getFloorBalance().doubleValue()){
					color = FieldColor.YELLOW.getValue();
				}
			}
		}
		
		return color;
	}
		
	public void onEditFields(int rowIndex){
		prepareEditDialog("Edit Fields");
		editFieldsController.initializeForm(this,  transactionsDataTable.getFilteredValues().get(rowIndex));
		mainPageForm.getPageDialog().open();
	}
	
	public void onTransIn() throws Exception{
		prepareEditDialog("Add Transaction In");
		mainPageForm.getPageDialog().setSrc("../../pages/app/transactions/add-trans.xhtml");
		transactionInOutForm.setSelectedAccountInOpenPlanning(planningService.isAccountInOpenPlanning(transactionForm.getAccountOptions().getSelectedValue()));
		transactionInOutForm.setTypeTxn(TxnType.TXN_IN);
		transactionInOutForm.setCurrentTransactionAccount(transactionForm.getAccountOptions().getSelectedValue());
		transactionInOutController.initializeForm(this, null);	
		mainPageForm.getPageDialog().setStyleClass("dlg-trans-in");
		mainPageForm.getPageDialog().setClosable(false);
		mainPageForm.getPageDialog().open();
	}
	
	public void onTransOut() throws Exception{
		prepareEditDialog("Add Transaction Out");
		mainPageForm.getPageDialog().setSrc("../../pages/app/transactions/add-trans.xhtml");
		transactionInOutForm.setSelectedAccountInOpenPlanning(planningService.isAccountInOpenPlanning(transactionForm.getAccountOptions().getSelectedValue()));
		transactionInOutForm.setTypeTxn(TxnType.TXN_OUT);
		transactionInOutForm.setCurrentTransactionAccount(transactionForm.getAccountOptions().getSelectedValue());
		transactionInOutController.initializeForm(this, null);
		mainPageForm.getPageDialog().setStyleClass("dlg-trans-out");
		mainPageForm.getPageDialog().setClosable(false);
		mainPageForm.getPageDialog().open();
	}
	
	public void onAdjustCreditBalance() throws Exception {
		prepareEditDialog("Adust Credit Balance");
		mainPageForm.getPageDialog().setSrc("../../pages/app/transactions/adjust-credit-balance.xhtml");
		transactionInOutForm.setSelectedAccountInOpenPlanning(planningService.isAccountInOpenPlanning(transactionForm.getAccountOptions().getSelectedValue()));
		transactionInOutForm.setTypeTxn(TxnType.ADJUST_CREDIT_BALANCE);
		transactionInOutForm.setCurrentTransactionAccount(transactionForm.getAccountOptions().getSelectedValue());
		transactionInOutController.initializeForm(this, null);
		mainPageForm.getPageDialog().setStyleClass("dlg-trans-in");
		mainPageForm.getPageDialog().setClosable(false);
		mainPageForm.getPageDialog().open();
	}
	
	private void prepareEditDialog(String header){
		mainPageForm.getPageDialog().reset();
		mainPageForm.getPageDialog().setWidth("40%");
		mainPageForm.getPageDialog().setHeader(header);
		mainPageForm.getPageDialog().setModal(true);
		mainPageForm.getPageDialog().setResizable(false);	
		mainPageForm.getPageDialog().setSrc("../../pages/app/transactions/edit-fields.xhtml");
	}
	
	/**
	 * Invoked when category selection changes in advanced filter
	 */
	public void onCategoryFilterChange(){
		transactionForm.getSearchFilter().getDescriptions().addList(
				transactionDescriptionService.findAllWithinCategories(
						transactionForm.getSearchFilter().getCategories().getSelectedValues()), 
							"description");
	}
}
