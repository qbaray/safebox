package com.safebox.controllers.app.planning;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;

import com.safebox.repositories.TransactionRepository;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningAccount;
import com.safeboxJpa.safeboxJpa.model.jpa.Transaction;

@Named
@RequestScoped
public class PlanningSecurity implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Inject
	private TransactionRepository transactionRepository;
	
	@Inject
	private PlanningForm planningForm;
	
	/**
	 * Determine whether Edit button should be disabled
	 * @return
	 */
	public boolean isEditDisabled(){
		
		List<Account> listAccounts = new ArrayList<>();
		
		for(PlanningAccount planAcc: planningForm.getListPlannings().getSelectedValue().getListAccounts()){
			listAccounts.add(planAcc.getAccount());
		}
		
		List<Transaction> lTrans = transactionRepository.findTransWithPlanning(listAccounts, 
				planningForm.getListPlannings().getSelectedValue().getFromDate(), 
				planningForm.getListPlannings().getSelectedValue().getToDate());
		
		return (lTrans!=null && !lTrans.isEmpty());
	}
}
