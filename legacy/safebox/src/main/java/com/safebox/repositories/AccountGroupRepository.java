package com.safebox.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.TypedQuery;

import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountGroup;

@Stateless
public class AccountGroupRepository extends AbstractService<AccountGroup, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Get list of all current account groups
	 * @return
	 */
	public List<AccountGroup> findAllCurrent(){
		TypedQuery<AccountGroup> query = entityManager.createNamedQuery(AccountGroup.QUERY_FIND_ALL_CURRENT, AccountGroup.class);
		
		query.setParameter(AccountGroup.PARAM_USER, sessionProducer.getUser());
		
		return query.getResultList();
	}
	
	/**
	 * Get list of all deleted account groups
	 * @return
	 */
	public List<AccountGroup> findAllDeleted(){
		TypedQuery<AccountGroup> query = entityManager.createNamedQuery(AccountGroup.QUERY_FIND_ALL_DELETED, AccountGroup.class);
		
		query.setParameter(AccountGroup.PARAM_USER, sessionProducer.getUser());
		
		return query.getResultList();
	}

}
