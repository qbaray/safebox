package com.safeboxJpa.safeboxJpa.model.jpa;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.PostLoad;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Entity
@Table(name=BillPayHistory.TABLE)
@NamedQueries({@NamedQuery(name=BillPayHistory.QUERY_FIND_BY_BILL, query="SELECT h FROM BillPayHistory h  WHERE h.bill = :bill ORDER BY h.datePaid DESC")})
public class BillPayHistory extends AbstractModel<BillPayHistory>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="bill_pay_history";	
	
	public static final String QUERY_FIND_BY_BILL = "BillPayHistory.queryFindByBill";
	
	public static final String PARAM_BILL = "bill"; 
	
	@ManyToOne
	@JoinColumn(name = "bill_id")
	private Billing bill;
	
	@ManyToOne
	@JoinColumn(name = "account_id")
	private Account account;
	
	@Column(name="bill_desc", length=60)
	private String billDescription;
	
	@Column(name = "amount_paid")	
	private BigDecimal amountPaid;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "date_paid")
	private Date datePaid;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "due_date")
	private Date dueDate;
	
	@Column(name = "balance")	
	private BigDecimal historyBalance;
	
	@Column(name = "other_fees")	
	private BigDecimal  historyOtherFees;
	
	@Column(name = "conf_number")
	private String confNumber;
	
	@Transient
	private transient BigDecimal total;
	
	@PostLoad
	public void afterLoad(){
		BigDecimal fees = historyOtherFees!=null?historyOtherFees:BigDecimal.ZERO;
		total = amountPaid.add(fees);
	}

	/**
	 * @return the bill
	 */
	public Billing getBill() {
		return bill;
	}

	/**
	 * @param bill the bill to set
	 */
	public void setBill(Billing bill) {
		this.bill = bill;
	}

	/**
	 * @return the billDescription
	 */
	public String getBillDescription() {
		return billDescription;
	}

	/**
	 * @param billDescription the billDescription to set
	 */
	public void setBillDescription(String billDescription) {
		this.billDescription = billDescription;
	}

	/**
	 * @return the amountPaid
	 */
	public BigDecimal getAmountPaid() {
		return amountPaid;
	}

	/**
	 * @param amountPaid the amountPaid to set
	 */
	public void setAmountPaid(BigDecimal amountPaid) {
		this.amountPaid = amountPaid;
	}

	/**
	 * @return the datePaid
	 */
	public Date getDatePaid() {
		return datePaid;
	}

	/**
	 * @param datePaid the datePaid to set
	 */
	public void setDatePaid(Date datePaid) {
		this.datePaid = datePaid;
	}

	/**
	 * @return the dueDate
	 */
	public Date getDueDate() {
		return dueDate;
	}

	/**
	 * @param dueDate the dueDate to set
	 */
	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}	

	/**
	 * @return the historyBalance
	 */
	public BigDecimal getHistoryBalance() {
		return historyBalance;
	}

	/**
	 * @param historyBalance the historyBalance to set
	 */
	public void setHistoryBalance(BigDecimal historyBalance) {
		this.historyBalance = historyBalance;
	}

	/**
	 * @return the historyOtherFees
	 */
	public BigDecimal getHistoryOtherFees() {
		return historyOtherFees;
	}

	/**
	 * @param historyOtherFees the historyOtherFees to set
	 */
	public void setHistoryOtherFees(BigDecimal historyOtherFees) {
		this.historyOtherFees = historyOtherFees;
	}	

	/**
	 * @return the account
	 */
	public Account getAccount() {
		return account;
	}

	/**
	 * @param account the account to set
	 */
	public void setAccount(Account account) {
		this.account = account;
	}

	/**
	 * @return the confNumber
	 */
	public String getConfNumber() {
		return confNumber;
	}

	/**
	 * @param confNumber the confNumber to set
	 */
	public void setConfNumber(String confNumber) {
		this.confNumber = confNumber;
	}

	/**
	 * @return the total
	 */
	public BigDecimal getTotal() {
		return total;
	}

	/**
	 * @param total the total to set
	 */
	public void setTotal(BigDecimal total) {
		this.total = total;
	}		
}
