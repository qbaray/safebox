package com.safebox.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.TypedQuery;

import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.TransactionCategory;

/**
 * Transaction Categories Service
 * @author Ray
 *
 */
@Stateless
public class TransactionCategoryRepository extends AbstractService<TransactionCategory, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;		
	
	/**
	 * Get all not deleted categories
	 * @return
	 * @throws Exception
	 */
	public List<TransactionCategory> findAllNotDeleted() throws Exception{
		TypedQuery<TransactionCategory> query = entityManager.createNamedQuery(TransactionCategory.QUERY_FIND_ALL_CURRENT, TransactionCategory.class);
		query.setParameter(TransactionCategory.PARAM_USER, sessionProducer.getUser());
		
		return getResultList(query);
	}

	/**
	 * Get All deleted categories
	 * @return
	 * @throws Exception
	 */	
	public List<TransactionCategory> findAllDeleted() throws Exception{
		TypedQuery<TransactionCategory> query = entityManager.createNamedQuery(TransactionCategory.QUERY_FIND_ALL_DELETED, TransactionCategory.class);
		query.setParameter(TransactionCategory.PARAM_USER, sessionProducer.getUser());
		
		return getResultList(query);
	}
	
	/**
	 * Get all categories with type IN, not deleted
	 * @return
	 * @throws Exception
	 */
	public List<TransactionCategory> findAllInAndBothCurrent() throws Exception{
		TypedQuery<TransactionCategory> query = entityManager.createNamedQuery(TransactionCategory.QUERY_FIND_ALL_CURRENT_IN_BOTH, TransactionCategory.class);
		query.setParameter(TransactionCategory.PARAM_USER, sessionProducer.getUser());
		
		return getResultList(query);
	}
	
	/**
	 * Get all categories with type OUT, not deleted
	 * @return
	 * @throws Exception
	 */
	public List<TransactionCategory> findAllOutAndBothCurrent() throws Exception{
		TypedQuery<TransactionCategory> query = entityManager.createNamedQuery(TransactionCategory.QUERY_FIND_ALL_CURRENT_OUT_BOTH, TransactionCategory.class);
		query.setParameter(TransactionCategory.PARAM_USER, sessionProducer.getUser());
		
		return getResultList(query);
	}			
	
	/**
	 * Find category for the current user and the specificed base category
	 * @param baseCategoryId
	 * @return
	 * @throws Exception 
	 */
	public TransactionCategory findByBaseCategory(String baseCategoryId) throws Exception{
		TypedQuery<TransactionCategory> query = entityManager.createNamedQuery(TransactionCategory.QUERY_FIND_ALL_BY_BASE_CATEGORY, TransactionCategory.class);
		query.setParameter(TransactionCategory.PARAM_USER, sessionProducer.getUser());
		query.setParameter(TransactionCategory.PARAM_BASE_ID, baseCategoryId);
		
		return getSingleResult(query);
	}
}
