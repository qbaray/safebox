package com.safebox.controllers.app.planning;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.jpa.PlanningSetup;

@Named
@ViewScoped
public class EditPlanningForm extends EditDialogForm<PlanningSetup, PlanningController> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String name;
	
	private BigDecimal amount;
	
	private Date fromDate;
	
	private Date toDate;
	
	/**
	 * List of accounts to select from
	 */
	private List<PlanningSelectAccount> listSelectedAccountsNotDeleted;
	
	private List<PlanningSelectAccount> listSelectedAccountsDeleted;


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public List<PlanningSelectAccount> getListSelectedAccountsNotDeleted() {
		return listSelectedAccountsNotDeleted;
	}

	public void setListSelectedAccountsNotDeleted(List<PlanningSelectAccount> listSelectedAccountsNotDeleted) {
		this.listSelectedAccountsNotDeleted = listSelectedAccountsNotDeleted;
	}

	public List<PlanningSelectAccount> getListSelectedAccountsDeleted() {
		return listSelectedAccountsDeleted;
	}

	public void setListSelectedAccountsDeleted(List<PlanningSelectAccount> listSelectedAccountsDeleted) {
		this.listSelectedAccountsDeleted = listSelectedAccountsDeleted;
	}

	@Override
	public PlanningSetup getEditModelObj() {
		return this.editModelObj;
	}	
}
