package com.safebox.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.TypedQuery;

import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.BillPayHistory;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;
import com.safeboxJpa.safeboxJpa.model.jpa.Transaction;

@Stateless
public class BillPayHistoryRepository extends AbstractService<BillPayHistory, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Get bill pay history for the passed Bill Id
	 * @param billId
	 * @return
	 * @throws Exception 
	 */
	public List<BillPayHistory> getBillPayHistory(Billing bill) throws Exception{
		TypedQuery<BillPayHistory> query = entityManager.createNamedQuery(BillPayHistory.QUERY_FIND_BY_BILL, BillPayHistory.class);		
		query.setParameter(BillPayHistory.PARAM_BILL, bill);		
		
		return getResultList(query);
	}			
	
	/**
	 * Determine whether the passed transaction is a bill payment
	 * @param transaction
	 * @return
	 * @throws Exception
	 */
	public boolean isPayBillHistory(Transaction transaction) throws Exception{
		BillPayHistory billHst = findById(transaction.getId());
		
		return billHst!=null;
	}
}
