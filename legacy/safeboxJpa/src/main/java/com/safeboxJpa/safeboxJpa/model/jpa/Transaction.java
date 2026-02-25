package com.safeboxJpa.safeboxJpa.model.jpa;

import java.math.BigDecimal;
import java.util.Date;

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
import com.safeboxJpa.safeboxJpa.model.enums.TransferInOut;
import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Entity
@Table(name=Transaction.TABLE)
@NamedQueries({@NamedQuery(name=Transaction.QUERY_FIND_TRANSACTIONS_FOR_DATE, query="SELECT t FROM Transaction t JOIN FETCH t.account a "
		+ "JOIN FETCH a.accountType p WHERE p.user = :user AND t.transactionDate = :transDate ORDER BY t.transactionDate DESC"),
@NamedQuery(name=Transaction.QUERY_FIND_TRANSACTIONS_FOR_DATE_LESS_THAN, query="SELECT t FROM Transaction t "
				+ "JOIN FETCH t.account a JOIN FETCH a.accountType p "
				+ "WHERE p.user = :user AND t.transactionDate < :transDate ORDER BY t.transactionDate DESC"),
@NamedQuery(name=Transaction.QUERY_FIND_TRANSACTIONS_BY_ACCOUNT_IN_DATE_RANGE, query="SELECT t FROM Transaction t "
						+ "JOIN FETCH t.account a JOIN FETCH a.accountType p "
						+ "WHERE a= :account AND p.user = :user AND "
						+ "t.transactionDate >= :fromDate AND t.transactionDate < :toDate "
						+ "ORDER BY t.transactionDate DESC"),
@NamedQuery(name=Transaction.QUERY_FIND_LAST_EACH_DAY, query="SELECT t FROM Transaction t JOIN FETCH t.account a JOIN FETCH a.accountType p "
		+ "WHERE a IN :accounts AND t.transactionDate >= :fromDate AND t.transactionDate < :toDate "
		+ "AND p.user = :user ORDER BY t.transactionDate"),
@NamedQuery(name=Transaction.QUERY_FIND_TRANS_WITH_PLANNING, query="SELECT t FROM Transaction t "
		+ "JOIN FETCH t.account a JOIN FETCH a.accountType p "
		+ "WHERE a IN :accounts AND p.user = :user AND "
		+ "t.transactionDate >= :fromDate AND t.transactionDate < :toDate "
		+ "AND t.reportPlanning = 'Y' "
		+ "ORDER BY t.transactionDate DESC")})
public class Transaction extends AbstractModel<Transaction>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="balance";
	
	public static final String QUERY_FIND_TRANSACTIONS_FOR_DATE = "Transaction.queryFindTransactionsForaDate";
	public static final String QUERY_FIND_TRANSACTIONS_FOR_DATE_LESS_THAN = "Transaction.queryFindTransactionsForaDateLessThan";
	public static final String QUERY_FIND_TRANSACTIONS_BY_ACCOUNT_IN_DATE_RANGE = "Transaction.queryFindTransactionsByAccountInDateRange";
	public static final String QUERY_FIND_LAST_EACH_DAY = "Transaction.queryFindLastEachDay";
	public static final String QUERY_FIND_TRANS_WITH_PLANNING = "Transaction.queryFindTransWithPlanning";
	
	public static final String PARM_USER = "user";
	public static final String PARM_TRANSACTION_DATE = "transDate";
	public static final String PARM_FROM_DATE = "fromDate";
	public static final String PARM_TO_DATE = "toDate";
	public static final String PARM_ACCOUNT = "account";
	public static final String PARM_ACCOUNTS = "accounts";
	
	public static Transaction createTransaction(BigDecimal amount, 
												TransactionDescription transactionDescription, 
												Account account, 
												String reason,
												boolean isReportPlanning){
		Transaction transaction = new Transaction();
		
		transaction.setAmount(amount);
		transaction.setTransactionDescription(transactionDescription);
		transaction.setAccount(account);
		transaction.setReason(reason);
		transaction.setReportPlanning(isReportPlanning);
		
		return transaction;
	}
	
	@Column(name = "amount")	
	private BigDecimal amount;
	
	@ManyToOne
	@JoinColumn(name = "description")
	private TransactionDescription transactionDescription;
	
	@ManyToOne
	@JoinColumn(name = "account_id")
	private Account account;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "transaction_date")
	private Date transactionDate;
	
	@Column(name = "balance")	
	private BigDecimal realBalance;
	
	@Column(name = "floor_balance")
	private BigDecimal transFloorBalance;
	
	@Column(name = "rounded_amount")
	private BigDecimal roundedAmount;
	
	@Column(name = "conf_number", length=80)	
	@AuditableField(columnAlias="Conf. Number")
	private String confNumber;
	
	@Column(name = "trans_notes", length=299)	
	@AuditableField(columnAlias="Notes")
	private String transNotes;
	
	@Column(name = "voided", length=1, columnDefinition="CHAR")	
	@AuditableField(columnAlias="Voided", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String voided;

	@Column(name = "void_trans_id", length=30)	
	private String viodTransactionId;
	
	@Column(name = "reason", length=199)	
	private String reason;	
	
	@Enumerated(EnumType.STRING)
	@Column(name = "transfer_in_out", length=3)
	private TransferInOut transferInOut;
	
	@ManyToOne
	@JoinColumn(name = "transfer_account_id")
	private Account transferAccount;
	
	@Column(name = "report_planning", length=1, columnDefinition="CHAR")	
	@AuditableField(columnAlias="Report Planning", 					
	mappedValues={@Mapped(key = "true", value = "Yes"), 
		   @Mapped(key = "false", value = "No")})
	private String reportPlanning;
	
	@Transient
	private transient BigDecimal availableBalance;
	
	@PostLoad
	public void afterLoad(){
		if(transFloorBalance==null){
			transFloorBalance = BigDecimal.ZERO;
		}
		
		availableBalance = realBalance.subtract(transFloorBalance);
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
	 * @return the transactionDescription
	 */
	public TransactionDescription getTransactionDescription() {
		return transactionDescription;
	}

	/**
	 * @param transactionDescription the transactionDescription to set
	 */
	public void setTransactionDescription(
			TransactionDescription transactionDescription) {
		this.transactionDescription = transactionDescription;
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
	 * @return the transactionDate
	 */
	public Date getTransactionDate() {
		return transactionDate;
	}

	/**
	 * @param transactionDate the transactionDate to set
	 */
	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}	

	/**
	 * @return the realBalance
	 */
	public BigDecimal getRealBalance() {
		return realBalance;
	}

	/**
	 * @param realBalance the realBalance to set
	 */
	public void setRealBalance(BigDecimal realBalance) {
		this.realBalance = realBalance;
	}	

	/**
	 * @return the transFloorBalance
	 */
	public BigDecimal getTransFloorBalance() {
		return transFloorBalance;
	}

	/**
	 * @param transFloorBalance the transFloorBalance to set
	 */
	public void setTransFloorBalance(BigDecimal transFloorBalance) {
		this.transFloorBalance = transFloorBalance;
	}

	/**
	 * @return the roundedAmount
	 */
	public BigDecimal getRoundedAmount() {
		return roundedAmount;
	}

	/**
	 * @param roundedAmount the roundedAmount to set
	 */
	public void setRoundedAmount(BigDecimal roundedAmount) {
		this.roundedAmount = roundedAmount;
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
	 * @return the voided
	 */
	public boolean isVoided() {
		return voided!=null && voided.equals("Y");
	}

	/**
	 * @param voided the voided to set
	 */
	public void setVoided(boolean isVoided) {
		this.voided = isVoided?"Y":"N";
	}

	/**
	 * @return the viodTransactionId
	 */
	public String getViodTransactionId() {
		return viodTransactionId;
	}

	/**
	 * @param viodTransactionId the viodTransactionId to set
	 */
	public void setViodTransactionId(String viodTransactionId) {
		this.viodTransactionId = viodTransactionId;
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

	/**
	 * @return the availableBalance
	 */
	public BigDecimal getAvailableBalance() {
		return availableBalance;
	}

	/**
	 * @param availableBalance the availableBalance to set
	 */
	public void setAvailableBalance(BigDecimal availableBalance) {
		this.availableBalance = availableBalance;
	}

	public TransferInOut getTransferInOut() {
		return transferInOut;
	}

	public void setTransferInOut(TransferInOut transferInOut) {
		this.transferInOut = transferInOut;
	}

	public Account getTransferAccount() {
		return transferAccount;
	}

	public void setTransferAccount(Account transferAccount) {
		this.transferAccount = transferAccount;
	}

	public boolean isReportPlanning() {
		return reportPlanning!=null && reportPlanning.equals("Y");
	}

	public void setReportPlanning(boolean isReportPlanning) {
		this.reportPlanning = isReportPlanning?"Y":"N";
	}	
}
