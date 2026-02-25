package com.safebox.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.TypedQuery;

import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountType;

@Stateless
public class AccountTypeRepository extends AbstractService<AccountType, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	@Inject
	private CategoryAccountTypeRepository categoryAccountTypeService;
	
	/**
	 * Return all not deleted records
	 * @return
	 * @throws Exception
	 */
	public List<AccountType> findAllNotDeleted() throws Exception{
		TypedQuery<AccountType> query = entityManager.createNamedQuery(AccountType.QUERY_FIND_ALL_CURRENT, AccountType.class);
		query.setParameter(AccountType.PARAM_USER, sessionProducer.getUser());
		return findRelatedCategories(getResultList(query));	
	}
	
	/**
	 * Find associated categories
	 * @param listAccountTypes
	 */
	private List<AccountType> findRelatedCategories(List<AccountType> listAccountTypes){
		for(AccountType accountType: listAccountTypes){
			accountType.setListCategories(categoryAccountTypeService.findAllForType(accountType));
		}
		
		return listAccountTypes;
	}
	
	/**
	 * Returns all records marked as deleted
	 * @return
	 * @throws Exception
	 */
	public List<AccountType> findAllDeleted() throws Exception{
		TypedQuery<AccountType> query = entityManager.createNamedQuery(AccountType.QUERY_FIND_ALL_DELETED, AccountType.class);
		query.setParameter(AccountType.PARAM_USER, sessionProducer.getUser());
		return findRelatedCategories(getResultList(query));	
	}	
}
