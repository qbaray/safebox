package com.safebox.controllers.app.billing.autopay;

import java.util.List;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.safebox.controllers.app.billing.BillController;
import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

/**
 * Form class for Run Automatic Payments functionality
 * @author Ray
 *
 */
@Named
@ViewScoped
public class RunAutoPayForm extends EditDialogForm<Billing, BillController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * List of bills set for auto payment
	 */
	private List<AutoPayBill> autoPayBills;
	
	/**
	 * Flag to determine whether the payment selected account is in an active planning
	 */
	private boolean accountsInPlanning;

	@Override
	public Billing getEditModelObj() {
		return this.editModelObj;
	}

	public List<AutoPayBill> getAutoPayBills() {
		return autoPayBills;
	}

	public void setAutoPayBills(List<AutoPayBill> autoPayBills) {
		this.autoPayBills = autoPayBills;
	}

	public boolean isAccountsInPlanning() {
		return accountsInPlanning;
	}

	public void setAccountsInPlanning(boolean accountsInPlanning) {
		this.accountsInPlanning = accountsInPlanning;
	}	
}
