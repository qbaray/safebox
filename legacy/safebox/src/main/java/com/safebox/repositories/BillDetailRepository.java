package com.safebox.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.TypedQuery;

import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.BillDetail;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

@Stateless
public class BillDetailRepository extends AbstractService<BillDetail, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Get List of details for the passed Bill
	 * @param billId
	 * @return
	 * @throws Exception
	 */
	public List<BillDetail> getBillDetails(Billing bill) throws Exception{
		TypedQuery<BillDetail> query = entityManager.createNamedQuery(BillDetail.QUERY_FIND_BY_BILL, BillDetail.class);
		query.setParameter(BillDetail.PARAM_BILL, bill);
		
		return getResultList(query);
	}
}
