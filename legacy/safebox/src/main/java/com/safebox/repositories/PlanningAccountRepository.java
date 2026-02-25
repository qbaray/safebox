package com.safebox.repositories;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import com.safebox.repositories.comm.AbstractService;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningAccount;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningSetup;

@Stateless
public class PlanningAccountRepository extends AbstractService<PlanningAccount, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Find all accounts associated to the passed in planning
	 * @param planning
	 * @return
	 */
	public List<PlanningAccount> findAllForPlanning(PlanningSetup planning){
		TypedQuery<PlanningAccount> query = entityManager.createNamedQuery(PlanningAccount.QUERY_FIND_FOR_PLANNING, PlanningAccount.class);
		query.setParameter(PlanningAccount.PARAM_PLANNING, planning);
		return getResultList(query);	
	}
		
	/**
	 * Delete all Planning Accounts for the passed in Planning 
	 * @return
	 */
	public int deleteAllForPlanning(PlanningSetup planning){
		Query query = entityManager.createNativeQuery("DELETE FROM " + PlanningAccount.TABLE + " WHERE planning_id = ?");		
		query.setParameter(1, planning.getId());		
		int i = query.executeUpdate();
		
		return i;
	}
}
