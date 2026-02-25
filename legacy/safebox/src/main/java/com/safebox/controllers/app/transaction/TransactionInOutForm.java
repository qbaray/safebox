package com.safebox.controllers.app.transaction;

import java.math.BigDecimal;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.Transaction;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

@Named
@ViewScoped
public class TransactionInOutForm extends EditDialogForm<Transaction, TransactionController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Flag to determine whether this is an In transaction or an Out transaction
	 */
	private TxnType typeTxn;
	
	/**
	 * Amount on this transaction
	 */
	private BigDecimal amount;
	
	private BigDecimal amount2;
	
	/**
	 * List of categories
	 */
	private OptionSelection<TransactionCategory, String> categories;	
	
	/**
	 * Flat to determine whether to enable or disable Transfer To Account List
	 */
	private boolean disableTransfAccount;
		
	/**
	 * List of descriptions 
	 */
	private OptionSelection<TransactionDescription, String> descriptions;
		
	/**
	 * Reason provided
	 */
	private String reason;
	
	/**
	 * List of accounts if this is a transfer transaction
	 */
	private OptionSelection<Account, String> transferAccounts;	
	
	/**
	 * Account this transaction will be applied to
	 */
	private Account currentTransactionAccount;

	/**
	 * Flag to determine whether the selected account
	 * belongs to an open planning. Just to display a warning message
	 */
	private boolean selectedAccountInOpenPlanning;
	
	/**
	 * Flag to determine whether the selected transfer account
	 * belongs to an open planning
	 */
	private boolean transferAccountInOpenPlanning;		

	public TxnType getTypeTxn() {
		return typeTxn;
	}

	public void setTypeTxn(TxnType typeTxn) {
		this.typeTxn = typeTxn;
	}

	/**
	 * @return the amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @param amount the amount to set
	 */
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}	

	public OptionSelection<TransactionCategory, String> getCategories() {
		return categories;
	}

	public void setCategories(OptionSelection<TransactionCategory, String> categories) {
		this.categories = categories;
	}

	public OptionSelection<TransactionDescription, String> getDescriptions() {
		return descriptions;
	}

	public void setDescriptions(OptionSelection<TransactionDescription, String> descriptions) {
		this.descriptions = descriptions;
	}

	/**
	 * @return the reason
	 */
	public String getReason() {
		return reason;
	}

	/**
	 * @param reason the reason to set
	 */
	public void setReason(String reason) {
		this.reason = reason;
	}	

	public OptionSelection<Account, String> getTransferAccounts() {
		return transferAccounts;
	}

	public void setTransferAccounts(OptionSelection<Account, String> transferAccounts) {
		this.transferAccounts = transferAccounts;
	}

	/**
	 * @return the currentTransactionAccount
	 */
	public Account getCurrentTransactionAccount() {
		return currentTransactionAccount;
	}

	/**
	 * @param currentTransactionAccount the currentTransactionAccount to set
	 */
	public void setCurrentTransactionAccount(Account currentTransactionAccount) {
		this.currentTransactionAccount = currentTransactionAccount;
	}

	public BigDecimal getAmount2() {
		return amount2;
	}

	public void setAmount2(BigDecimal amount2) {
		this.amount2 = amount2;
	}

	public boolean isSelectedAccountInOpenPlanning() {
		return selectedAccountInOpenPlanning;
	}

	public void setSelectedAccountInOpenPlanning(boolean selectedAccountInOpenPlanning) {
		this.selectedAccountInOpenPlanning = selectedAccountInOpenPlanning;
	}

	public boolean isTransferAccountInOpenPlanning() {
		return transferAccountInOpenPlanning;
	}

	public void setTransferAccountInOpenPlanning(boolean transferAccountInOpenPlanning) {
		this.transferAccountInOpenPlanning = transferAccountInOpenPlanning;
	}

	@Override
	public Transaction getEditModelObj() {
		return this.editModelObj;
	}

	public boolean isDisableTransfAccount() {
		return disableTransfAccount;
	}

	public void setDisableTransfAccount(boolean disableTransfAccount) {
		this.disableTransfAccount = disableTransfAccount;
	}
	
	public boolean isTransIn() {
		return TxnType.isTxnIn(typeTxn);
	}
}
