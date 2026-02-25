package com.safebox.controllers.app.transaction;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import org.apache.commons.lang3.StringUtils;
import org.primefaces.context.RequestContext;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogController;
import com.safebox.exception.AppException;
import com.safebox.repositories.AccountRepository;
import com.safebox.repositories.CategoryAccountTypeRepository;
import com.safebox.repositories.PlanningRepository;
import com.safebox.repositories.TransactionDescriptionRepository;
import com.safebox.repositories.TransactionRepository;
import com.safeboxJpa.safeboxJpa.model.enums.TransferInOut;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.CategoryAccountType;
import com.safeboxJpa.safeboxJpa.model.jpa.Transaction;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

@Named
@RequestScoped
public class TransactionInOutController extends EditDialogController<Transaction, TransactionController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private TransactionInOutForm transactionInOutForm;
		
	@Inject
	private AccountRepository accountService;
	
	@Inject
	private TransactionDescriptionRepository transactionDescriptionService;
	
	@Inject
	private TransactionRepository transactionService;
	
	@Inject
	private PlanningRepository planningService;
	
	@Inject
	private CategoryAccountTypeRepository categoryAccountTypeService;
	
	@Override
	public void save() throws Exception {
				
		if(transactionInOutForm.getAmount()==null) {
			throw new AppException("Amount value is required");
		}
		
		if(!TxnType.isAdjustCreditBalance(transactionInOutForm.getTypeTxn()) && transactionInOutForm.getAmount().doubleValue()<=0){
			throw new AppException("Invalid amount value. (Amount should not be a negative value even for debited transactions)");
		}
		
		Transaction transaction = createModel();
		String reason="";
		reason = transaction.getReason();
		
		if(TxnType.isTxnOut(transactionInOutForm.getTypeTxn())) {
			transaction.setAmount(transaction.getAmount().negate());
			if(transactionInOutForm.getTransferAccounts().getSelectedValue() !=null){					
				transaction.setReason((StringUtils.isNotBlank(transaction.getReason()) ? transaction.getReason() : "") + " (Transfer to " + transactionInOutForm.getTransferAccounts().getSelectedValue().getName() + ")");
				transaction.setTransferInOut(TransferInOut.OUT);
				transaction.setTransferAccount(transactionInOutForm.getTransferAccounts().getSelectedValue());
			}
		}
		
		if(TxnType.isAdjustCreditBalance(transactionInOutForm.getTypeTxn())) {
			transaction.setReason((StringUtils.isNotBlank(transaction.getReason()) ? transaction.getReason() + " - " : "") + "Credit Balance Adjustment");
			final BigDecimal amt = transaction.getAmount();
			final BigDecimal adjustedBalance = transaction.getAccount().getCreditBalance().subtract(amt);
			transaction.setAmount(adjustedBalance);
			transaction.setTransferInOut(adjustedBalance.doubleValue() < 0d ? TransferInOut.OUT : TransferInOut.IN);
			final TransactionDescription transactionDescription = 
					transactionDescriptionService.findById(TransactionDescription.CREDIT_BALANCE_ADJUSTMENT_ID + transaction.getAccount().getAccountType().getUser().getId());
			transaction.setTransactionDescription(transactionDescription);
		}
		
		transactionService.save(transaction);
		
		if(transactionInOutForm.getTransferAccounts().getSelectedValue()!=null){	
			Transaction transTrans = transaction.createCopy();
			transTrans.resetId();
			transTrans.setReason(reason + " (Transfer from " + transTrans.getAccount().getName() + ")");
			transTrans.setAmount(transTrans.getAmount().negate());
			transTrans.setAccount(transactionInOutForm.getTransferAccounts().getSelectedValue());			
			transTrans.setTransferInOut(TransferInOut.IN);
			transTrans.setTransferAccount(transaction.getAccount());
			transTrans.setReportPlanning(transactionInOutForm.isTransferAccountInOpenPlanning());				
			transactionService.save(transTrans);
		}
	
		transactionInOutForm.getParentController().refresh();		
		RequestContext.getCurrentInstance().addCallbackParam("addOk", true);	
	}	

	/**
	 * Initialize required lists and components
	 * @throws Exception 
	 */
	@Override
	public void initializeForm(TransactionController parentController, Transaction editModel) throws Exception {
		
		transactionInOutForm.setDisableTransfAccount(true);
		
		transactionInOutForm.setParentController(parentController);
		transactionInOutForm.setEditModelObj(editModel);
		transactionInOutForm.setCategories(new OptionSelection<TransactionCategory, String>());
		transactionInOutForm.setDescriptions(new OptionSelection<TransactionDescription, String>());
		
		
		transactionInOutForm.setTransferAccounts(new OptionSelection<Account, String>());
		transactionInOutForm.getDescriptions().setOptions(null);		
		transactionInOutForm.getTransferAccounts().setSelectedValue(null);
		transactionInOutForm.setAmount(null);
		transactionInOutForm.getDescriptions().setSelectedValue(null);
		transactionInOutForm.setReason(null);				
		
		if(transactionInOutForm.getCurrentTransactionAccount() == null) {
			throw new AppException("No Accounts listed");
		}
		
		List<CategoryAccountType> listCategsAccTypes = 
				categoryAccountTypeService.findAllForType(transactionInOutForm.getCurrentTransactionAccount().getAccountType(), TxnType.isTxnIn(transactionInOutForm.getTypeTxn()));
		List<TransactionCategory> listCategs = new ArrayList<>();
		for(CategoryAccountType categoryAccountType: listCategsAccTypes){
			listCategs.add(categoryAccountType.getCategory());
		}
		transactionInOutForm.getCategories().addList(listCategs, "category");
		transactionInOutForm.getCategories().setSelectedValue(null);
		transactionInOutForm.getTransferAccounts().addList(accountService.findAllCurrentExclude(transactionInOutForm.getCurrentTransactionAccount()), "name");
		
		populateEditField();
	}

	@Override
	public void populateEditField() {
		
	}

	@Override
	public Transaction createModel(){	
		Transaction transaction = Transaction.createTransaction(transactionInOutForm.getAmount(), 
																transactionInOutForm.getDescriptions().getSelectedValue(), 
																transactionInOutForm.getCurrentTransactionAccount(), 
																transactionInOutForm.getReason(),
																transactionInOutForm.isSelectedAccountInOpenPlanning());
		return transaction;
	}
	
	public String getListDescFirstItem(){
		return (transactionInOutForm.getDescriptions().isEmpty()?null:"Select...");
	}
	
	public void onCategoryChange() throws Exception{
		if(transactionInOutForm.getCategories().getSelectedValue() !=null){
			transactionInOutForm.getDescriptions().addList(TxnType.isTxnIn(transactionInOutForm.getTypeTxn()) ? 
					transactionDescriptionService.findAllInBothCurrent(transactionInOutForm.getCategories().getSelectedValue()):
				transactionDescriptionService.findAllOutBothCurrent(transactionInOutForm.getCategories().getSelectedValue()), "description");
			transactionInOutForm.getDescriptions().setSelectedValue(null);
			transactionInOutForm.setDisableTransfAccount(!transactionInOutForm.getCategories().getSelectedValue().isReqTransAccount());
		}else{
			transactionInOutForm.setDisableTransfAccount(true);
			transactionInOutForm.getDescriptions().setOptions(null);
		}
	}	
	
	/**
	 * Check whether the selected transfer account belongs to an open planning
	 * @throws Exception 
	 */
	public void checkTransferAccountInOpenPlan() throws Exception{
		if(transactionInOutForm.getTransferAccounts().getSelectedValue()!=null){
			transactionInOutForm.setTransferAccountInOpenPlanning(planningService.isAccountInOpenPlanning(transactionInOutForm.getTransferAccounts().getSelectedValue()));
		}else{
			transactionInOutForm.setTransferAccountInOpenPlanning(false);
		}
	}
}
