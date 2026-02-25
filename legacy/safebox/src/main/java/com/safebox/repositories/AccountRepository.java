package com.safebox.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.TypedQuery;

import com.common.audit.enums.AuditTransactionType;
import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.AuditMaster;

@Stateless
public class AccountRepository extends AbstractService<Account, String>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	
	/**
	 * Returns all not deleted accounts
	 * @return
	 * @throws Exception
	 */
	public List<Account> getListAccounts() throws Exception{
		return findAllNotDeleted();									
	}
	
	/**
	 * Get All Not Deleted Accounts
	 * @return
	 * @throws Exception
	 */
	public List<Account> findAllNotDeleted() throws Exception{
		TypedQuery<Account> query = entityManager.createNamedQuery(Account.QUERY_FIND_ALL_CURRENT, Account.class);
		query.setParameter(Account.PARAM_USER, sessionProducer.getUser());
		return getResultList(query);		
	}
	
	/**
	 * Get all accounts
	 * @return
	 * @throws Exception
	 */
	public List<Account> findAll() throws Exception{
		TypedQuery<Account> query = entityManager.createNamedQuery(Account.QUERY_FIND_ALL, Account.class);
		query.setParameter(Account.PARAM_USER, sessionProducer.getUser());
		return getResultList(query);		
	}
	
	/**
	 * Get all current accounts except the one passed in
	 * @param excludedAccount
	 * @return
	 * @throws Exception
	 */
	public List<Account> findAllCurrentExclude(Account excludedAccount) throws Exception{
		TypedQuery<Account> query = entityManager.createNamedQuery(Account.QUERY_FIND_ALL_CURRENT_EXCLUDE, Account.class);
		query.setParameter(Account.PARAM_USER, sessionProducer.getUser());
		query.setParameter(Account.PARAM_ACCOUNT, excludedAccount);
		return getResultList(query);	
	}
	
	/**
	 * Get All Deleted Accounts
	 * @return
	 * @throws Exception
	 */
	public List<Account> findAllDeleted() throws Exception{
		TypedQuery<Account> query = entityManager.createNamedQuery(Account.QUERY_FIND_ALL_DELETED, Account.class);
		query.setParameter(Account.PARAM_USER, sessionProducer.getUser());
		return getResultList(query);	
	}		
	
	/**
	 * Updates an Account
	 * @throws Exception 
	 */
	public void update(Account account) throws Exception{
		super.update(account);	
		checkFloorBalanceForAudit(account);
	}
	
	/**
	 * Check whether to audit floor balance updates
	 * @throws Exception 
	 */
	private void checkFloorBalanceForAudit(Account account) throws Exception{
		if(!account.getFloorBalance().equals(account.getOriginalCopy().getFloorBalance())){
			AuditMaster audit = new AuditMaster();
			audit.setFieldId(account.getId());
			audit.setModifiedBy(sessionProducer.getUser().getFullName());
			audit.setTableName(Account.TABLE);
			audit.setFieldName("Floor Balance");
			audit.setOldValue(account.getOriginalCopy().getFloorBalance().toString());
			audit.setNewValue(account.getFloorBalance().toString());
			audit.setTransactionType(AuditTransactionType.U);
			audit.setId(generateEntityId(AuditMaster.class));
			entityManager.persist(audit);	
			entityManager.flush();
		}
	}
}
