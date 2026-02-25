package com.safeboxJpa.safeboxJpa.model.jpa;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.safeboxJpa.safeboxJpa.model.jpa.comm.AbstractModel;

@Entity
@Table(name=PlanningAccount.TABLE)
@NamedQueries({@NamedQuery(name=PlanningAccount.QUERY_FIND_FOR_PLANNING, 
							query="SELECT p FROM PlanningAccount p "
								+ "WHERE p.planning = :planning")})
public class PlanningAccount extends AbstractModel<PlanningAccount>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String TABLE="planning_accounts";
	
	public static final String QUERY_FIND_FOR_PLANNING = "PlanningAccount.queryFindForPlanning";
	
	public static final String PARAM_PLANNING = "planning";
	
	@ManyToOne
	@JoinColumn(name = "planning_id")
	private PlanningSetup planning;

	@ManyToOne
	@JoinColumn(name = "account_id")
	private Account account;

	/**
	 * Create an instance of PlanningAccount
	 * @return
	 */
	public static PlanningAccount createInstance(PlanningSetup planning, Account account){
		PlanningAccount planningAccount = new PlanningAccount();
		
		planningAccount.setPlanning(planning);
		planningAccount.setAccount(account);
		
		return planningAccount;
	}
	
	/**
	 * Determine whether a list passed in contains the account
	 * @param listPlanningAccouns
	 * @param account
	 * @return
	 */
	public static boolean listContainsAccount(List<PlanningAccount> listPlanningAccouns, Account account){
		if(listPlanningAccouns!=null && account!=null){
			for(PlanningAccount planningAccount: listPlanningAccouns){
				if(planningAccount.getAccount().equals(account)){
					return true;
				}
			}
		}
		
		return false;
	}
	
	public PlanningSetup getPlanning() {
		return planning;
	}

	public void setPlanning(PlanningSetup planning) {
		this.planning = planning;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}	
}
