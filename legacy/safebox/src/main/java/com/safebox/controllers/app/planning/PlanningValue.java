package com.safebox.controllers.app.planning;

import java.math.BigDecimal;
import java.util.Date;

/**
 * Value object containing necessary info
 * to process planning
 * @author Ray
 *
 */
public class PlanningValue {

	public PlanningValue(Date date, BigDecimal availableAmount, BigDecimal spentAmount, BigDecimal deposit, int transactionInTime){
		this.date = date;
		this.availableAmount = availableAmount;
		this.spentAmount = spentAmount;
		this.balance = BigDecimal.ZERO;
		this.transactionInTime = transactionInTime;
		this.deposit = deposit;
	}
	
	/**
	 * Date
	 */
	private Date date;
	
	/**
	 * Indicates if transaction belongs to the past (<0), today (=0), or future (>0)
	 */
	private int transactionInTime;
	
	/**
	 * Amount available for that date
	 */
	private BigDecimal availableAmount;
	
	/**
	 * Amount spent
	 */
	private BigDecimal spentAmount;
	
	/**
	 * Amount deposited in that planning day
	 */
	private BigDecimal deposit;
	
	/**
	 * Balance per day
	 */
	private BigDecimal balance;

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public BigDecimal getAvailableAmount() {
		return availableAmount;
	}

	public void setAvailableAmount(BigDecimal availableAmount) {
		this.availableAmount = availableAmount;
	}

	public BigDecimal getSpentAmount() {
		return spentAmount;
	}

	public void setSpentAmount(BigDecimal spentAmount) {
		this.spentAmount = spentAmount;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public int getTransactionInTime() {
		return transactionInTime;
	}

	public void setTransactionInTime(int transactionInTime) {
		this.transactionInTime = transactionInTime;
	}

	public BigDecimal getDeposit() {
		return deposit;
	}

	public void setDeposit(BigDecimal deposit) {
		this.deposit = deposit;
	}
		
}
