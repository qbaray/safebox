package com.safeboxJpa.safeboxJpa.model.jpa;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.PostLoad;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.common.audit.annotations.AuditableField;
import com.common.audit.annotations.Mapped;
import com.safeboxJpa.safeboxJpa.model.enums.BillFrequency;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;
import com.safeboxJpa.safeboxJpa.model.jpa.interfaces.Deleteable;

@Entity
@Table(name=Billing.TABLE)
@NamedQueries({@NamedQuery(name=Billing.QUERY_FIND_ALL_CURRENT, query="SELECT b FROM Billing b "
		+ "LEFT JOIN b.defaultPayAccount dflta "
		+ "WHERE b.user = :user AND (b.deleted = 'N' OR b.deleted IS NULL) "
		+ "ORDER BY b.nextDueDate DESC"),
	@NamedQuery(name=Billing.QUERY_FIND_ALL_DELETED, query="SELECT b FROM Billing b "
			+ "LEFT JOIN b.defaultPayAccount dflta "
			+ "WHERE b.user = :user AND b.deleted = 'Y' ORDER BY b.nextDueDate DESC"),
	@NamedQuery(name=Billing.QUERY_FIND_ALL_CURRENT_TO_DATE, query="SELECT b FROM Billing b "
			+ "LEFT JOIN b.defaultPayAccount dflta "
			+ "WHERE b.user = :user AND (b.deleted = 'N' OR b.deleted IS NULL) "
			+ "AND b.nextDueDate <= :dueDate ORDER BY b.nextDueDate DESC"),
	@NamedQuery(name=Billing.QUERY_FIND_AUTO_CURRENT_TO_DATE, query="SELECT b FROM Billing b "
			+ "LEFT JOIN b.defaultPayAccount dflta "
			+ "WHERE b.user = :user AND (b.deleted = 'N' OR b.deleted IS NULL) "
			+ "AND b.automatic = 'Y' "
			+ "AND b.nextDueDate <= :dueDate ORDER BY b.nextDueDate DESC")})
public class Billing extends AbstractModel<Billing> implements Deleteable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="bill_setup";
	
	public static final String QUERY_FIND_ALL_CURRENT = "Billing.queryFindAllCurrent";
	public static final String QUERY_FIND_ALL_DELETED = "Billing.queryFindAllDeleted";
	public static final String QUERY_FIND_ALL_CURRENT_TO_DATE = "Billing.queryFindAllCurrentToDate";
	public static final String QUERY_FIND_AUTO_CURRENT_TO_DATE = "Billing.queryFindAutoCurrentToDate";
	
	public static final String PARAM_USER = "user";
	public static final String PARAM_DUE_DATE = "dueDate";

	@Column(name = "bill_desc", nullable=false, length=60)	
	@AuditableField(columnAlias="Description")
	private String description;
	
	@Column(name = "amount")	
	@AuditableField(columnAlias="Ammount")
	private BigDecimal amount;
	
	@Temporal(TemporalType.DATE)
	@Column(name = "next_due_date")	
	private Date nextDueDate;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "frequency")
	@AuditableField(columnAlias="Frequency")
	private BillFrequency frequency;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	@Column(name = "day1", precision=11, scale=0)
	@AuditableField(columnAlias="Day 1")
	private Integer day1;
	
	@Column(name = "day2", precision=11, scale=0)
	@AuditableField(columnAlias="Day 2")
	private Integer day2;
	
	@Column(name = "balance")	
	private BigDecimal balance;
	
	@ManyToOne
	@JoinColumn(name = "linked_to_account")
	@AuditableField(columnAlias="Linked to Account", 					
	joinColumn="name")
	private Account linkedToAccount;
	
	@Column(name = "is_deleted", length=1, columnDefinition="CHAR")
	@AuditableField(columnAlias="Deleted", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String deleted;
	
	@ManyToOne
	@JoinColumn(name = "dflt_pay_account")
	@AuditableField(columnAlias="Default Pay Account", 					
					joinColumn="name")
	private Account defaultPayAccount;

	@Temporal(TemporalType.DATE)
	@Column(name = "terminate_date")	
	private Date terminateDate;
	
	@Column(name = "terminate_total_payments")
	private Integer terminateTotalPayments;
	
	@Column(name = "terminate_current_payments")
	private Integer terminateCurrentPayments;
	
	@Column(name = "is_automatic", length=1, columnDefinition="CHAR")
	@AuditableField(columnAlias="Automatic", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String automatic;
	
	@Column(name = "is_credit_cycle_closing", length=1, columnDefinition="CHAR")	
	private String creditCycleClosing;
	
	@Column(name = "monthly_flat_fee")	
	@AuditableField(columnAlias="Monthly Flat Fee")
	private BigDecimal monthlyFlatFee;
	
	@Column(name = "monthly_apr")	
	@AuditableField(columnAlias="Monthly APR")
	private BigDecimal monthlyAPR;
	
	//@OneToMany(targetEntity=BillDetail.class, mappedBy="bill",fetch=FetchType.LAZY)
	@Transient
	private transient List<BillDetail> listDetails;	
	
	//@OneToMany(targetEntity=BillPayHistory.class, mappedBy="bill",fetch=FetchType.LAZY)
	@Transient
	private transient List<BillPayHistory> listBillHistory;	
	
	@Transient
	private transient BigDecimal total;
	
	@Transient
	private transient Account applyBillPayToAccount;
	
	@Transient
	private transient BigDecimal amountPaid;
	
	@Transient
	private transient BigDecimal otherFees;
	
	@Transient
	private transient String transConfNumber;
	
	@Transient
	private transient String transNotes;
	
	@PostLoad
	public void afterLoad(){
		BigDecimal bal = this.balance!=null?this.balance:BigDecimal.ZERO;
		this.total = this.amount.add(bal);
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
	 * @return the frequency
	 */
	public BillFrequency getFrequency() {
		return frequency;
	}

	/**
	 * @param frequency the frequency to set
	 */
	public void setFrequency(BillFrequency frequency) {
		this.frequency = frequency;
	}

	/**
	 * @return the user
	 */
	public User getUser() {
		return user;
	}

	/**
	 * @param user the user to set
	 */
	public void setUser(User user) {
		this.user = user;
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
	 * @return the linkedToAccount
	 */
	public Account getLinkedToAccount() {
		return linkedToAccount;
	}

	/**
	 * @param linkedToAccount the linkedToAccount to set
	 */
	public void setLinkedToAccount(Account linkedToAccount) {
		this.linkedToAccount = linkedToAccount;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return deleted!=null && deleted.equals("Y");
	}

	/**
	 * @param deleted the deleted to set
	 */
	public void setDeleted(boolean isDeleted) {
		this.deleted = isDeleted?"Y":"N";
	}

	
	/**
	 * @return the applyBillPayToAccount
	 */
	public Account getApplyBillPayToAccount() {
		return applyBillPayToAccount;
	}

	/**
	 * @param applyBillPayToAccount the applyBillPayToAccount to set
	 */
	public void setApplyBillPayToAccount(Account applyBillPayToAccount) {
		this.applyBillPayToAccount = applyBillPayToAccount;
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
	 * @return the otherFees
	 */
	public BigDecimal getOtherFees() {
		return otherFees;
	}

	/**
	 * @param otherFees the otherFees to set
	 */
	public void setOtherFees(BigDecimal otherFees) {
		this.otherFees = otherFees;
	}

	/**
	 * @return the transConfNumber
	 */
	public String getTransConfNumber() {
		return transConfNumber;
	}

	/**
	 * @param transConfNumber the transConfNumber to set
	 */
	public void setTransConfNumber(String transConfNumber) {
		this.transConfNumber = transConfNumber;
	}

	/**
	 * @return the transNotes
	 */
	public String getTransNotes() {
		return transNotes;
	}

	/**
	 * @param transNotes the transNotes to set
	 */
	public void setTransNotes(String transNotes) {
		this.transNotes = transNotes;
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

	/**
	 * @return the listDetails
	 */
	public List<BillDetail> getListDetails() {
		return listDetails;
	}

	/**
	 * @param listDetails the listDetails to set
	 */
	public void setListDetails(List<BillDetail> listDetails) {
		this.listDetails = listDetails;
	}

	/**
	 * @return the listBillHistory
	 */
	public List<BillPayHistory> getListBillHistory() {
		return listBillHistory;
	}

	/**
	 * @param listBillHistory the listBillHistory to set
	 */
	public void setListBillHistory(List<BillPayHistory> listBillHistory) {
		this.listBillHistory = listBillHistory;
	}

	public Account getDefaultPayAccount() {
		return defaultPayAccount;
	}

	public void setDefaultPayAccount(Account defaultPayAccount) {
		this.defaultPayAccount = defaultPayAccount;
	}

	public Date getTerminateDate() {
		return terminateDate;
	}

	public void setTerminateDate(Date terminateDate) {
		this.terminateDate = terminateDate;
	}

	public Integer getTerminateTotalPayments() {
		return terminateTotalPayments;
	}

	public void setTerminateTotalPayments(Integer terminateTotalPayments) {
		this.terminateTotalPayments = terminateTotalPayments;
	}

	public Integer getTerminateCurrentPayments() {
		return terminateCurrentPayments;
	}

	public void setTerminateCurrentPayments(Integer terminateCurrentPayments) {
		this.terminateCurrentPayments = terminateCurrentPayments;
	}

	public boolean isAutomatic() {
		return automatic!=null && automatic.equals("Y");
	}

	public void setAutomatic(boolean isAutomatic) {
		this.automatic = isAutomatic?"Y":"N";
	}

	public boolean isCreditCycleClosing() {
		return creditCycleClosing!=null && creditCycleClosing.equals("Y");
	}

	public void setCreditCycleClosing(boolean isCreditCycleClosing) {
		this.creditCycleClosing = isCreditCycleClosing?"Y":"N";
	}

	public BigDecimal getMonthlyFlatFee() {
		return monthlyFlatFee;
	}

	public void setMonthlyFlatFee(BigDecimal monthlyFlatFee) {
		this.monthlyFlatFee = monthlyFlatFee;
	}

	public BigDecimal getMonthlyAPR() {
		return monthlyAPR;
	}

	public void setMonthlyAPR(BigDecimal monthlyAPR) {
		this.monthlyAPR = monthlyAPR;
	}		
}
