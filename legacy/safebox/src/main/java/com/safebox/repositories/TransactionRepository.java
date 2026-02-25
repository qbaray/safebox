package com.safebox.repositories;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Fetch;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.joda.time.DateTime;

import com.safebox.controllers.app.transaction.SearchFilter;
import com.safebox.repositories.comm.AbstractService;
import com.safebox.session.AppSession;
import com.safeboxJpa.safeboxJpa.model.enums.TransferInOut;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountType;
import com.safeboxJpa.safeboxJpa.model.jpa.Transaction;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

@Stateless
public class TransactionRepository extends AbstractService<Transaction, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private AccountRepository accountService;
	
	@Inject
	private BillPayHistoryRepository billPayHistoryService;	
	
	@Inject
	private AppSession appSession;
		
	/**
	 * Find all transactions for the date ranged passed in which have reported to 
	 * the planning corresponding to the date range
	 * @param accounts
	 * @param fromDate
	 * @param toDate
	 * @return
	 */
	public List<Transaction> findTransWithPlanning(List<Account> accounts, Date fromDate, Date toDate){
		TypedQuery<Transaction> query = entityManager.createNamedQuery(Transaction.QUERY_FIND_TRANS_WITH_PLANNING, Transaction.class);

		query.setParameter(Transaction.PARM_ACCOUNTS, accounts);
		query.setParameter(Transaction.PARM_FROM_DATE, new DateTime(fromDate).toLocalDate().toDate());
		query.setParameter(Transaction.PARM_TO_DATE, new DateTime(toDate).plusDays(1).toLocalDate().toDate());
		query.setParameter(Transaction.PARM_USER, sessionProducer.getUser());
		
		return getResultList(query);
	}
	
	/**
	 * Retrieve list of last transaction of each day
	 * @param accounts
	 * @param fromDate
	 * @param toDate
	 * @return
	 * @throws Exception
	 */
	public List<Transaction> getLastBalancexDay(List<Account> accounts, Date fromDate, Date toDate) throws Exception{
		TypedQuery<Transaction> query = entityManager.createNamedQuery(Transaction.QUERY_FIND_LAST_EACH_DAY, Transaction.class);

		query.setParameter(Transaction.PARM_ACCOUNTS, accounts);
		query.setParameter(Transaction.PARM_FROM_DATE, new DateTime(fromDate).toLocalDate().toDate());
		query.setParameter(Transaction.PARM_TO_DATE, new DateTime(toDate).plusDays(1).toLocalDate().toDate());
		query.setParameter(Transaction.PARM_USER, sessionProducer.getUser());
		
		return getResultList(query);
	}
		
	/**
	 * Get list of transactions for a specific day
	 * @param transDate
	 * @return
	 * @throws Exception
	 */
	public List<Transaction> findTransactionsForDate(Date transDate) throws Exception{
		TypedQuery<Transaction> query = entityManager.createNamedQuery(Transaction.QUERY_FIND_TRANSACTIONS_FOR_DATE, Transaction.class);
		query.setParameter(Transaction.PARM_USER, sessionProducer.getUser());
		query.setParameter(Transaction.PARM_TRANSACTION_DATE, new DateTime(transDate).toLocalDate().toDate());
		
		return getResultList(query);
	}
		
	/**
	 * Get list of transactions upto the specified date
	 * @param transDate
	 * @return
	 * @throws Exception
	 */
	public List<Transaction> findTransactionsForDateLessThan(Date transDate) throws Exception{
		TypedQuery<Transaction> query = entityManager.createNamedQuery(Transaction.QUERY_FIND_TRANSACTIONS_FOR_DATE_LESS_THAN, Transaction.class);
		query.setParameter(Transaction.PARM_USER, sessionProducer.getUser());
		query.setParameter(Transaction.PARM_TRANSACTION_DATE, new DateTime(transDate).toLocalDate().toDate());
		
		return getResultList(query);
	}
	
	/**
	 * Find transactions for the specified account between the specified dates range
	 * @param account
	 * @param fromDate
	 * @param toDate
	 * @return
	 * @throws Exception
	 */
	public List<Transaction> findTransactionsByAccountDateRange(Account account, Date fromDate, Date toDate) throws Exception{
		TypedQuery<Transaction> query = entityManager.createNamedQuery(Transaction.QUERY_FIND_TRANSACTIONS_BY_ACCOUNT_IN_DATE_RANGE, Transaction.class);
		query.setParameter(Transaction.PARM_USER, sessionProducer.getUser());
		query.setParameter(Transaction.PARM_ACCOUNT, account);
		query.setParameter(Transaction.PARM_FROM_DATE, new DateTime(fromDate).toLocalDate().toDate());
		query.setParameter(Transaction.PARM_TO_DATE, new DateTime(toDate).plusDays(1).toLocalDate().toDate());
		
		return getResultList(query);
	}
	
	/**
	 * Saves a transaction
	 * @param transaction
	 * @throws Exception 
	 */
	@Override
	public void save(Transaction transaction) throws Exception{		
		Date clientTime = appSession.getClientDateTime().toDate();		
		transaction.setTransactionDate(clientTime);
		
		double floorBalDif = 0d;
		double roundAmt=transaction.getAmount().doubleValue();
		
		if(transaction.getAmount().doubleValue()<0 && transaction.getAccount().isRoundUp() && !transaction.isVoided()){
			
			roundAmt = (int)(transaction.getAmount().doubleValue() * (-1));
	        floorBalDif = (transaction.getAmount().doubleValue() * (-1)) - roundAmt;
	        if(floorBalDif>0){
	            roundAmt++;
	            floorBalDif = roundAmt - (transaction.getAmount().doubleValue() * (-1));
	        }
	        roundAmt = roundAmt * (-1);	  	        	         	       	     
		}
		
		double balance = transaction.getAccount().getRealBalance(). doubleValue() + transaction.getAmount().doubleValue();
		transaction.setRealBalance(new BigDecimal(balance));
		transaction.setRoundedAmount(new BigDecimal(roundAmt));
		double floorb = transaction.getAccount().getFloorBalance().doubleValue();
		floorb = floorb + floorBalDif;
		transaction.setTransFloorBalance(new BigDecimal(floorb));
				
		Account updatedAccount = (Account) transaction.getAccount().createCopy();
		updatedAccount.setFloorBalance(new BigDecimal(floorb));
		updatedAccount.setRealBalance(new BigDecimal(balance));
		accountService.update(updatedAccount);						
						
		super.save(transaction);				
	}		
	
	/**
	 * Void a transaction
	 * @param transaction
	 * @throws Exception
	 */
	public void voidTransaction(Transaction transaction) throws Exception{		
		if(billPayHistoryService.isPayBillHistory(transaction)){
			throw new Exception("Bill payments cannot be voided");
		}
		
		if(transaction.getTransferInOut()!=null && transaction.getTransferInOut().equals(TransferInOut.IN)){			
			throw new Exception("This Transfered Transaction cannot be voided. Do void from account " + transaction.getTransferAccount().getName());
		}
		
		String reason = transaction.getReason()!=null?transaction.getReason():"";	
		transaction.setVoided(true);
		transaction.setReason(reason + "(VOIDED)");
		update(transaction);
		
		Transaction voidedTrans = (Transaction) transaction.createCopy();
		voidedTrans.resetId();
		voidedTrans.setAmount(voidedTrans.getAmount().negate());
		voidedTrans.setViodTransactionId(transaction.getId());
		save(voidedTrans);
		
		if(transaction.getTransferInOut()!=null && transaction.getTransferInOut().equals(TransferInOut.OUT)){
			Transaction outTransf = (Transaction) voidedTrans.createCopy();
			outTransf.resetId();
			outTransf.setAccount(transaction.getTransferAccount());
			outTransf.setAmount(voidedTrans.getAmount().negate());
			outTransf.setViodTransactionId(transaction.getId());
			outTransf.setReason("(VOIDED)");
			save(outTransf);
		}
	}
		
	/**
	 * Find transactions based con selected filter options
	 * @param searchFilter
	 * @return
	 */
	public List<Transaction> findTransactionsFromFilter(SearchFilter searchFilter){
		CriteriaBuilder cb = entityManager.getCriteriaBuilder();
		CriteriaQuery<Transaction> qry = cb.createQuery(Transaction.class);
		Root<Transaction> root = qry.from(Transaction.class);
		
		qry.select(root);
		
		Fetch<Transaction, TransactionDescription> fAccount = root.fetch("account", JoinType.INNER);
		Fetch<Account, AccountType> fAccountType = fAccount.fetch("accountType", JoinType.INNER);
		fAccountType.fetch("user", JoinType.INNER);
		
		Fetch<Transaction, TransactionDescription> fDescription = root.fetch("transactionDescription", JoinType.INNER);
		Fetch<TransactionDescription, TransactionCategory> fCategory = fDescription.fetch("category", JoinType.INNER);
		fCategory.fetch("user", JoinType.INNER);
		
		
		List<Predicate> predClauses = new ArrayList<>();
		
		if(searchFilter.getFilterAccounts().size()==1){
			predClauses.add(cb.equal(root.get("account"), searchFilter.getFilterAccounts().get(0)));
		}else{
			predClauses.add(root.get("account").in(searchFilter.getFilterAccounts()));
		}
		
		if(searchFilter.getFromDate()!=null){
			predClauses.add(cb.greaterThanOrEqualTo(root.<Date>get("transactionDate"), searchFilter.getFromDate()));			
		}				
		
		if(searchFilter.getToDate()!=null){
			DateTime toDate = new DateTime(searchFilter.getToDate());
			DateTime newToDate = toDate.plusHours(23).plusMinutes(59).plusSeconds(59);
			predClauses.add(cb.lessThanOrEqualTo(root.<Date>get("transactionDate"), newToDate.toDate()));
		}
		
		if(searchFilter.getFromAmount()!=null){
			predClauses.add(cb.greaterThanOrEqualTo(root.<BigDecimal>get("amount"), searchFilter.getFromAmount()));
		}
		
		if(searchFilter.getToAmount()!=null){
			predClauses.add(cb.lessThanOrEqualTo(root.<BigDecimal>get("amount"), searchFilter.getToAmount()));
		}
		
		if(searchFilter.getDescriptions().getSelectedValues() !=null && !searchFilter.getDescriptions().getSelectedValues().isEmpty()){
			predClauses.add(root.get("transactionDescription").in(searchFilter.getDescriptions().getSelectedValues()));
		}
		
		if(searchFilter.getReason()!=null && !searchFilter.getReason().isEmpty()){
			predClauses.add(cb.like(root.<String>get("reason"), "%" + searchFilter.getReason() + "%"));
		}
		
		qry.where(predClauses.toArray(new Predicate[]{}));
		
		qry.orderBy(cb.desc(root.get("transactionDate")));
		
		TypedQuery<Transaction> query = entityManager.createQuery(qry);
		
		List<Transaction> l = getResultList(query); 
		
		return l;
	}
}
