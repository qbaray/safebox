package com.safebox.repositories;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;

import org.joda.time.DateTime;

import com.common.audit.enums.AuditTransactionType;
import com.common.service.DateTimeService;
import com.safebox.repositories.comm.AbstractService;
import com.safebox.session.AppSession;
import com.safeboxJpa.safeboxJpa.model.enums.BillFrequency;
import com.safeboxJpa.safeboxJpa.model.enums.InOut;
import com.safeboxJpa.safeboxJpa.model.jpa.AuditMaster;
import com.safeboxJpa.safeboxJpa.model.jpa.BillPayHistory;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;
import com.safeboxJpa.safeboxJpa.model.jpa.Transaction;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

@Stateless
public class BillRepository extends AbstractService<Billing, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private TransactionCategoryRepository transactionCategoryService;	
	
	@Inject
	private TransactionDescriptionRepository transactionDescriptionService;
	
	@Inject
	private BillPayHistoryRepository billPayHistoryService;
	
	@Inject
	private TransactionRepository transactionService;
	
	@Inject
	private DateTimeService dateTimeService;
	
	@Inject
	private AppSession appSession;
		
	/**
	 * Get all not deleted records
	 * @return
	 * @throws Exception 
	 */
	public List<Billing> findAllNotDeleted() throws Exception{
		TypedQuery<Billing> query = entityManager.createNamedQuery(Billing.QUERY_FIND_ALL_CURRENT, Billing.class);
		query.setParameter(Billing.PARAM_USER, sessionProducer.getUser());
		
		return getResultList(query);
	}
	
	/**
	 * Get all deleted records
	 * @return
	 * @throws Exception 
	 */
	public List<Billing> findAllDeleted() throws Exception{
		TypedQuery<Billing> query = entityManager.createNamedQuery(Billing.QUERY_FIND_ALL_DELETED, Billing.class);
		query.setParameter(Billing.PARAM_USER, sessionProducer.getUser());
		
		return getResultList(query);
	}
	
	/**
	 * Get all not deleted records to a specified date
	 * @return
	 * @throws Exception 
	 */
	public List<Billing> findAllNotDeletedToDate(Date toDate) throws Exception{
		TypedQuery<Billing> query = entityManager.createNamedQuery(Billing.QUERY_FIND_ALL_CURRENT_TO_DATE, Billing.class);
		query.setParameter(Billing.PARAM_USER, sessionProducer.getUser());
		query.setParameter(Billing.PARAM_DUE_DATE, new DateTime(toDate).toLocalDate().toDate());
		
		return getResultList(query);
	}
	
	/**
	 * Get all automatic payments up to the passed in Date
	 * @return
	 * @throws Exception 
	 */
	public List<Billing> findAutoPaymentsToDate(Date toDate) throws Exception{
		TypedQuery<Billing> query = entityManager.createNamedQuery(Billing.QUERY_FIND_AUTO_CURRENT_TO_DATE, Billing.class);
		query.setParameter(Billing.PARAM_USER, sessionProducer.getUser());
		query.setParameter(Billing.PARAM_DUE_DATE, new DateTime(toDate).toLocalDate().toDate());
		
		return getResultList(query);
	}
	
	/**
	 * Save Bill
	 * @param bill
	 * @throws Exception 
	 */	
	@Override
	public void save(Billing bill) throws Exception{
		super.save(bill);
		/*Save Transaction Description*/
		saveTransactionDescForBill(bill);
		
	}
	
	private void saveTransactionDescForBill(Billing bill) throws Exception{
		TransactionCategory categ = transactionCategoryService.findByBaseCategory("BILL");
		if(categ==null){
			throw new Exception("Category BILL not found for this user");
		}
		
		TransactionDescription transDesc = new TransactionDescription();
		transDesc.setBill(bill);
		transDesc.setCategory(categ);
		transDesc.setDescription(bill.getDescription());
		transDesc.setSystem(true);		
		transDesc.setInOut(InOut.OUT);
		transDesc.setDeleted(bill.isDeleted());
		
		transactionDescriptionService.save(transDesc);		
	}
	
	/**
	 * Update bill when a payment is in progress
	 * @throws Exception 
	 */
	private void updateWhenPay(Billing bill) throws Exception{
		super.update(bill);
	}
	
	/**
	 * Update a Bill
	 * @param oldBill
	 * @param newBill
	 * @throws Exception 
	 */
	public void update(Billing newBill) throws Exception{
		super.update(newBill);
		checkForDueDateChange(newBill);
		/*Update Transaction Description*/
		if(!newBill.getOriginalCopy().getDescription().equals(newBill.getDescription())){
			TransactionDescription transDesc = transactionDescriptionService.findByBill(newBill);
			if(transDesc==null){
				saveTransactionDescForBill(newBill);
			}else{
				transDesc.setDescription(newBill.getDescription());
				transDesc.setDeleted(newBill.isDeleted());
				transactionDescriptionService.update(transDesc);						
			}
		}
	}
	
	/**
	 * Check for Due Date Change for audit
	 * @param bill
	 * @throws Exception 
	 */
	private void checkForDueDateChange(Billing bill) throws Exception{
		if(bill.getNextDueDate().compareTo(bill.getOriginalCopy().getNextDueDate())!=0){
			AuditMaster audit = new AuditMaster();
			audit.setFieldId(bill.getId());
			audit.setModifiedBy(sessionProducer.getUser().getFullName());
			audit.setTableName(Billing.TABLE);
			audit.setFieldName("Next Due Date");
			audit.setOldValue(new SimpleDateFormat("MM/dd/yyyy").format(bill.getOriginalCopy().getNextDueDate()));
			audit.setNewValue(new SimpleDateFormat("MM/dd/yyyy").format(bill.getNextDueDate()));
			audit.setTransactionType(AuditTransactionType.U);
			audit.setId(generateEntityId(AuditMaster.class));
			entityManager.persist(audit);	
			entityManager.flush();
		}
	}
	
	@Override
	public void markDeleted(Billing element) throws Exception{	
		super.markDeleted(element);
		TransactionDescription transDesc = transactionDescriptionService.findByBill(element);
		if(transDesc==null){
			saveTransactionDescForBill(element);
		}else{
			transDesc.setDescription(element.getDescription());
			transDesc.setDeleted(element.isDeleted());
			transactionDescriptionService.update(transDesc);						
		}
	}
	
	@Override
	public void recover(Billing element) throws Exception{	
		super.recover(element);
		TransactionDescription transDesc = transactionDescriptionService.findByBill(element);
		if(transDesc==null){
			saveTransactionDescForBill(element);
		}else{
			transDesc.setDescription(element.getDescription());
			transDesc.setDeleted(element.isDeleted());
			transactionDescriptionService.update(transDesc);						
		}		
	}
	
	/**
	 * Transaction the bill
	 * @return message (contains a message to display after bill has been paid.
	 * Message may vary depending on whether the bill was paid in full or there is still a remaining balance to pay
	 * @param bill
	 * @throws Exception 
	 */
	public String payBill(Billing bill) throws Exception{
		String message = null;
		
		Transaction transaction = new Transaction();
		transaction.setReportPlanning(false);
		transaction.setAccount(bill.getApplyBillPayToAccount());
		BigDecimal amount = new BigDecimal(bill.getAmountPaid().doubleValue() + 
				(bill.getOtherFees()!=null?bill.getOtherFees().doubleValue():0));
		transaction.setAmount(new BigDecimal(amount.doubleValue() * (-1)));
		
		TransactionDescription transactionDescription = 
				transactionDescriptionService.findByBill(bill);
		if(transactionDescription==null){
			throw new Exception("Transaction Description " + bill.getDescription() + " not found");
		}
		
		transaction.setTransactionDescription(transactionDescription);
		transaction.setReason("Payment");		
		transaction.setConfNumber(bill.getTransConfNumber());
		transaction.setTransNotes(bill.getTransNotes());
		transactionService.save(transaction);								
		
		BillPayHistory billPayHistory = new BillPayHistory();
		billPayHistory.setBill(bill);
		billPayHistory.setBillDescription(bill.getDescription());
		billPayHistory.setAmountPaid(bill.getAmountPaid());
		billPayHistory.setDatePaid(appSession.getClientDateTime().toDate());
		billPayHistory.setDueDate(bill.getNextDueDate());
		billPayHistory.setHistoryBalance(bill.getBalance());
		billPayHistory.setHistoryOtherFees(bill.getOtherFees());		
		billPayHistory.setAccount(bill.getApplyBillPayToAccount());
		billPayHistory.setConfNumber(bill.getTransConfNumber());
		billPayHistory.setId(transaction.getId());
		
		billPayHistoryService.save(billPayHistory);
		
		if(bill.getLinkedToAccount()!=null){
			Transaction linkTransaction = transaction.createCopy();
			linkTransaction.setAccount(bill.getLinkedToAccount());
			linkTransaction.setAmount(linkTransaction.getAmount().negate().subtract(bill.getOtherFees()!=null?bill.getOtherFees():BigDecimal.ZERO));
			linkTransaction.resetId();			
			transactionService.save(linkTransaction);
		}
				
		DateTime billDueDate = calculateNextDueDate(bill);

		bill.setBalance(new BigDecimal(bill.getAmount().doubleValue() + bill.getBalance().doubleValue() - bill.getAmountPaid().doubleValue()));
		
		if(bill.getBalance().doubleValue() <0){
			bill.setBalance(new BigDecimal(0));
		}
		
		message = bill.getBalance().doubleValue()>0?"Bill has been paid. There is still a balance remaining":"Bill has been paid in full";
		
		if(!bill.getFrequency().equals(BillFrequency.ONETIME)){
			bill.setNextDueDate(billDueDate.toDate());
			if(bill.getTerminateTotalPayments()!=null){
				bill.setTerminateCurrentPayments((bill.getTerminateCurrentPayments()!=null?bill.getTerminateCurrentPayments():0) + 1);
			}			
			
			if(determineWhetherPaymentsTerminate(bill, false)){
				markDeleted(bill);
			}else{
				updateWhenPay(bill);
			}			
		}else{
			markDeleted(bill);
		}
		
		return message;
	}

	/**
	 * Determine whether this payment will be the last one 
	 * on this bill
	 * @param bill
	 * @return
	 * @throws Exception 
	 */
	public boolean determineWhetherPaymentsTerminate(Billing bill, boolean simulateTeminate) throws Exception{
		boolean terminateBill = false;
		if(bill.getTerminateTotalPayments() != null){
			if(bill.getTerminateTotalPayments() - 
					((bill.getTerminateCurrentPayments()!=null?bill.getTerminateCurrentPayments():0) + 
					(simulateTeminate?1:0)) <=0){
				terminateBill = true;
			}
		}else{
			if(bill.getTerminateDate()!=null){
				Date nextDueDate;
				if(simulateTeminate){
					nextDueDate = calculateNextDueDate(bill).toDate();
				}else{
					nextDueDate = bill.getNextDueDate();
				}
				if(nextDueDate.compareTo(bill.getTerminateDate())>0){
					terminateBill = true;
				}
			}
		}
		
		return terminateBill;
	}
	
	/**
	 * Calculate Next Due Date
	 * @return
	 */
	public DateTime calculateNextDueDate(Billing bill) throws Exception{
		DateTime billDueDate = new DateTime(bill.getNextDueDate());
		if(bill.getFrequency().equals(BillFrequency.TWICE_MONTH)){			
			if(billDueDate.getDayOfMonth()==bill.getDay1()){
				if(!dateTimeService.isDateValid(billDueDate.getYear(), billDueDate.getMonthOfYear(), bill.getDay2())){
					throw new Exception("Date " + billDueDate.getMonthOfYear() + "/" + bill.getDay2() + "/" + billDueDate.getYear()
					+ " falls into the range of Due Dates for this bill, but it is not a valid date. Please adjust Day 2"
					+ " to make a valid date");
				}
				billDueDate = dateTimeService.createDate(billDueDate.getMonthOfYear(), bill.getDay2(),billDueDate.getYear());				
			}else if(billDueDate.getDayOfMonth()==bill.getDay2()){
				billDueDate = billDueDate.plusMonths(1);
				if(!dateTimeService.isDateValid(billDueDate.getYear(), billDueDate.getMonthOfYear(), bill.getDay1())){
					throw new Exception("Date " + billDueDate.getMonthOfYear() + "/" + bill.getDay1() + "/" + billDueDate.getYear()
					+ " falls into the range of Due Dates for this bill, but it is not a valid date. Please adjust Day 1"
					+ " to make a valid date");
				}
				billDueDate = dateTimeService.createDate(billDueDate.getMonthOfYear(), bill.getDay1(),billDueDate.getYear());				
			}else{
				throw new Exception("An error has occurred. Bill due date does not match Day 1 nor Day 2");
			}						
		}else if(bill.getFrequency().equals(BillFrequency.MONTHLY)){			
			billDueDate = billDueDate.plusMonths(1);			
		}else if(bill.getFrequency().equals(BillFrequency.QUATERLY)){
			billDueDate = billDueDate.plusMonths(3);			
		}else if(bill.getFrequency().equals(BillFrequency.WEEKLY)){
			billDueDate = billDueDate.plusDays(7);		
		}else if(bill.getFrequency().equals(BillFrequency.BIWEEKLY)){
			billDueDate = billDueDate.plusDays(14);		
		}else if(bill.getFrequency().equals(BillFrequency.YEARLY)){
			billDueDate = billDueDate.plusYears(1);		
		}
		
		return billDueDate;
	}
}
