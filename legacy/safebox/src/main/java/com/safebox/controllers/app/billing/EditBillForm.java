package com.safebox.controllers.app.billing;

import java.math.BigDecimal;
import java.util.Date;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.enums.BillFrequency;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

@Named
@ViewScoped
public class EditBillForm extends EditDialogForm<Billing, BillController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * List of Accounts this bill might be linked to
	 */
	private OptionSelection<Account, String> linkedToAccounts;	
	
	/**
	 * Bill description
	 */
	private String description;
	
	/**
	 * Amount
	 */
	private BigDecimal amount;
	
	/**
	 * Balance amount remaining to pay on this bill
	 */
	private BigDecimal balance;
	
	/**
	 * Next Due Date
	 */
	private Date nextDueDate;
	
	/**
	 * List of possible frequencies
	 */
	private OptionSelection<BillFrequency, String> billFrequency;	
	
	/**
	 * Day 1 of bi-weekly frequency
	 */
	private Integer day1;
	
	/**
	 * Day 2 of bi-weekly frequency
	 */
	private Integer day2;
	
	/**
	 * Default Account to apply this Bill payment to
	 */
	private OptionSelection<Account, String> defaultPayAccount;
	
	/**
	 * Selection options for Limit Bill Payments
	 */
	private OptionSelection<LimitBillPayment, String> limitBillPaymentOptions;	
	
	/**
	 * Flag determining whether Limit Bill Payments is selected or not
	 */
	private boolean limitBillPaymentsSelected;
	
	/**
	 * Amount of payments
	 * limiting this bill
	 */
	private Integer amountOfPayments;
	
	/**
	 * Current amount of payments made
	 * when Limit Bill Payments is selected
	 */
	private Integer currentPayments;
	
	/**
	 * Termination Date
	 * limiting this bill
	 */
	private Date terminationDate;

	/**
	 * Flag determining whether Amount
	 * Limit Payment is enabled
	 */
	private boolean amountOPaymentsEnabled;
	
	/**
	 * Flag determining whether Termination Date is enabled
	 */
	private boolean terminationDateEnabled;
	
	/**
	 * Flag determining whether Limit Bill
	 * Payment checkbox is enabled.
	 * TRUE if a Bill Payment Frequency is selected
	 * other than ONE TIME
	 */
	private boolean limitBillPaymentsEnabled;
	
	/**
	 * Flag to determine whether a bill is set for automatic payments
	 */
	private boolean automatic;
	
	public OptionSelection<Account, String> getLinkedToAccounts() {
		return linkedToAccounts;
	}

	public void setLinkedToAccounts(OptionSelection<Account, String> linkedToAccounts) {
		this.linkedToAccounts = linkedToAccounts;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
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

	/**
	 * @return the balance
	 */
	public BigDecimal getBalance() {
		return balance;
	}

	/**
	 * @param balance the balance to set
	 */
	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	/**
	 * @return the nextDueDate
	 */
	public Date getNextDueDate() {
		return nextDueDate;
	}

	/**
	 * @param nextDueDate the nextDueDate to set
	 */
	public void setNextDueDate(Date nextDueDate) {
		this.nextDueDate = nextDueDate;
	}	

	/**
	 * @return the billFrequency
	 */
	public OptionSelection<BillFrequency, String> getBillFrequency() {
		return billFrequency;
	}

	/**
	 * @param billFrequency the billFrequency to set
	 */
	public void setBillFrequency(OptionSelection<BillFrequency, String> billFrequency) {
		this.billFrequency = billFrequency;
	}	

	/**
	 * @return the day1
	 */
	public Integer getDay1() {
		return day1;
	}

	/**
	 * @param day1 the day1 to set
	 */
	public void setDay1(Integer day1) {
		this.day1 = day1;
	}

	/**
	 * @return the day2
	 */
	public Integer getDay2() {
		return day2;
	}

	/**
	 * @param day2 the day2 to set
	 */
	public void setDay2(Integer day2) {
		this.day2 = day2;
	}

	public OptionSelection<Account, String> getDefaultPayAccount() {
		return defaultPayAccount;
	}

	public void setDefaultPayAccount(OptionSelection<Account, String> defaultPayAccount) {
		this.defaultPayAccount = defaultPayAccount;
	}

	public OptionSelection<LimitBillPayment, String> getLimitBillPaymentOptions() {
		return limitBillPaymentOptions;
	}

	public void setLimitBillPaymentOptions(OptionSelection<LimitBillPayment, String> limitBillPaymentOptions) {
		this.limitBillPaymentOptions = limitBillPaymentOptions;
	}

	public boolean isLimitBillPaymentsSelected() {
		return limitBillPaymentsSelected;
	}

	public void setLimitBillPaymentsSelected(boolean limitBillPaymentsSelected) {
		this.limitBillPaymentsSelected = limitBillPaymentsSelected;
	}

	public Integer getAmountOfPayments() {
		return amountOfPayments;
	}

	public void setAmountOfPayments(Integer amountOfPayments) {
		this.amountOfPayments = amountOfPayments;
	}

	public Date getTerminationDate() {
		return terminationDate;
	}

	public void setTerminationDate(Date terminationDate) {
		this.terminationDate = terminationDate;
	}

	public boolean isAmountOPaymentsEnabled() {
		return amountOPaymentsEnabled;
	}

	public void setAmountOPaymentsEnabled(boolean amountOPaymentsEnabled) {
		this.amountOPaymentsEnabled = amountOPaymentsEnabled;
	}

	public boolean isTerminationDateEnabled() {
		return terminationDateEnabled;
	}

	public void setTerminationDateEnabled(boolean terminationDateEnabled) {
		this.terminationDateEnabled = terminationDateEnabled;
	}

	public boolean isLimitBillPaymentsEnabled() {
		return limitBillPaymentsEnabled;
	}

	public void setLimitBillPaymentsEnabled(boolean limitBillPaymentsEnabled) {
		this.limitBillPaymentsEnabled = limitBillPaymentsEnabled;
	}

	public Integer getCurrentPayments() {
		return currentPayments;
	}

	public void setCurrentPayments(Integer currentPayments) {
		this.currentPayments = currentPayments;
	}

	@Override
	public Billing getEditModelObj() {
		return this.editModelObj;
	}

	public boolean isAutomatic() {
		return automatic;
	}

	public void setAutomatic(boolean automatic) {
		this.automatic = automatic;
	}			
}
