package com.safebox.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.AccountType;
import com.safeboxJpa.safeboxJpa.model.jpa.CategoryAccountType;

@Stateless
public class CategoryAccountTypeRepository extends AbstractService<CategoryAccountType, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Get all Categories associated to the passed in Account Type
	 * @param accountType
	 * @return
	 */
	public List<CategoryAccountType> findAllForType(AccountType accountType, boolean isTransIn){
		TypedQuery<CategoryAccountType> query = entityManager.createNamedQuery(
				(isTransIn?CategoryAccountType.QUERY_FIND_ALL_IN_BOTH_FOR_TYPE:CategoryAccountType.QUERY_FIND_ALL_OUT_BOTH_FOR_TYPE), 
				CategoryAccountType.class);
		query.setParameter(CategoryAccountType.PARAM_ACCOUNT_TYPE, accountType);
		return getResultList(query);	
	}
	
	public List<CategoryAccountType> findAllForType(AccountType accountType){
		TypedQuery<CategoryAccountType> query = entityManager.createNamedQuery(CategoryAccountType.QUERY_FIND_ALL_FOR_TYPE,CategoryAccountType.class);
		query.setParameter(CategoryAccountType.PARAM_ACCOUNT_TYPE, accountType);
		return getResultList(query);	
	}
	
	/**
	 * Clear all categories for the passed in Account Type
	 * @param accountType
	 * @return
	 */
	public int deleteAllForAccountTye(AccountType accountType){
		Query query = entityManager.createNativeQuery("DELETE FROM " + CategoryAccountType.TABLE + " WHERE acc_type_id = ?");		
		query.setParameter(1, accountType.getId());		
		int i = query.executeUpdate();
		
		return i;
	}

}
