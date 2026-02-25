package com.safebox.controllers.app.transaction;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.common.standard.OptionSelection;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

/**
 * Value Object for Advanced Filter
 * @author rdiaz
 *
 */
public class SearchFilter {

	/**
	 * From Amount
	 */
	private BigDecimal fromAmount;
	
	/**
	 * To Amount
	 */
	private BigDecimal toAmount;
	
	/**
	 * From Date in filter date range
	 */
	private Date fromDate;
	
	/**
	 * To Date in filter date range
	 */
	private Date toDate;
	
	/**
	 * List of categories
	 */
	private OptionSelection<TransactionCategory, String> categories;
	
	/**
	 * List of descriptions 
	 */
	private OptionSelection<TransactionDescription, String> descriptions;	
	
	/**
	 * Reason
	 */
	private String reason;
	
	/**
	 * Flag to handle display deleted accounts
	 */
	private boolean displayDeleted;
	
	/**
	 * Flag to handle allow multiple selection in accounts list
	 */
	private boolean allowMultiSelection;
	
	/**
	 * List of Accounts to search for
	 */
	private List<Account> filterAccounts;

	public BigDecimal getFromAmount() {
		return fromAmount;
	}

	public void setFromAmount(BigDecimal fromAmount) {
		this.fromAmount = fromAmount;
	}

	public BigDecimal getToAmount() {
		return toAmount;
	}

	public void setToAmount(BigDecimal toAmount) {
		this.toAmount = toAmount;
	}

	public OptionSelection<TransactionCategory, String> getCategories() {
		return categories;
	}

	public void setCategories(
			OptionSelection<TransactionCategory, String> categories) {
		this.categories = categories;
	}

	public OptionSelection<TransactionDescription, String> getDescriptions() {
		return descriptions;
	}

	public void setDescriptions(
			OptionSelection<TransactionDescription, String> descriptions) {
		this.descriptions = descriptions;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public List<Account> getFilterAccounts() {
		return filterAccounts;
	}

	public void setFilterAccounts(List<Account> filterAccounts) {
		this.filterAccounts = filterAccounts;
	}

	public boolean isDisplayDeleted() {
		return displayDeleted;
	}

	public void setDisplayDeleted(boolean displayDeleted) {
		this.displayDeleted = displayDeleted;
	}

	public boolean isAllowMultiSelection() {
		return allowMultiSelection;
	}

	public void setAllowMultiSelection(boolean allowMultiSelection) {
		this.allowMultiSelection = allowMultiSelection;
	}			
}
