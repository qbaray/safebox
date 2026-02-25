package com.safebox.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;

import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionDescription;

@Stateless
public class TransactionDescriptionRepository extends AbstractService<TransactionDescription, String>{

	@Inject
	private TransactionCategoryRepository transactionCategoryRepository;
	
	public void persistDescCategoryOnUserRegistration(final TransactionDescription transactionDescription) throws Exception {
		transactionCategoryRepository.save(transactionDescription.getCategory());
		save(transactionDescription);
	}
	
	/**
	 * Get all descriptions which are type In and Both, not deleted
	 * @param category
	 * @return
	 * @throws Exception
	 */
	public List<TransactionDescription> findAllInBothCurrent(TransactionCategory category) throws Exception{
		TypedQuery<TransactionDescription> query = entityManager.createNamedQuery(TransactionDescription.QUERY_FIND_ALL_CURRENT_IN_BOTH, TransactionDescription.class);
		query.setParameter(TransactionDescription.PARAM_CATEGORY, category);
		
		return getResultList(query);
	}
	
	/**
	 * Get all descriptions which are type Out and Both, not deleted
	 * @param category
	 * @return
	 * @throws Exception
	 */
	public List<TransactionDescription> findAllOutBothCurrent(TransactionCategory category) throws Exception{
		TypedQuery<TransactionDescription> query = entityManager.createNamedQuery(TransactionDescription.QUERY_FIND_ALL_CURRENT_OUT_BOTH, TransactionDescription.class);
		query.setParameter(TransactionDescription.PARAM_CATEGORY, category);
		
		return getResultList(query);
	}
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Get all Not Deleted descriptions
	 * @return
	 * @throws Exception
	 */
	public List<TransactionDescription> findAllNotDeleted(TransactionCategory category) throws Exception{
		TypedQuery<TransactionDescription> query = entityManager.createNamedQuery(TransactionDescription.QUERY_FIND_ALL_CURRENT, TransactionDescription.class);
		query.setParameter(TransactionDescription.PARAM_CATEGORY, category);
		
		return getResultList(query);
	}
	
	/**
	 * Get all Deleted descriptions
	 * @return
	 * @throws Exception
	 */
	public List<TransactionDescription> findAllDeleted(TransactionCategory category) throws Exception{
		TypedQuery<TransactionDescription> query = entityManager.createNamedQuery(TransactionDescription.QUERY_FIND_ALL_DELETED, TransactionDescription.class);
		query.setParameter(TransactionDescription.PARAM_CATEGORY, category);
		
		return getResultList(query);
	}
	
	/**
	 * Find Transaction Description by Bill Id and User
	 * @param billId
	 * @return
	 * @throws Exception
	 */
	public TransactionDescription findByBill(Billing bill) throws Exception{
		TypedQuery<TransactionDescription> query = entityManager.createNamedQuery(TransactionDescription.QUERY_FIND_ALL_BY_BILL, TransactionDescription.class);
		query.setParameter(TransactionDescription.PARAM_USER, sessionProducer.getUser());
		query.setParameter(TransactionDescription.PARAM_BILL, bill);
		
		return getSingleResult(query);
	}
	
	public List<TransactionDescription> findAllWithinCategories(List<TransactionCategory> listCategories){
		TypedQuery<TransactionDescription> query = entityManager.createNamedQuery(TransactionDescription.QUERY_FIND_ALL_WITHIN_CATEGORIES, TransactionDescription.class);
		query.setParameter(TransactionDescription.PARAM_CATEGORIES, listCategories);
		
		return getResultList(query);
	}
}
