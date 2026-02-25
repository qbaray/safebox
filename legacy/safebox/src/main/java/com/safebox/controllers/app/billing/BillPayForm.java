package com.safebox.controllers.app.billing;

import javax.inject.Named;

import org.omnifaces.cdi.ViewScoped;

import com.common.standard.OptionSelection;
import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.jpa.Account;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

@Named
@ViewScoped
public class BillPayForm extends EditDialogForm<Billing, BillController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Bill to pay
	 */
	private Billing billToPay;
	
	/**
	 * List of accounts to select from
	 */
	private OptionSelection<Account, String> listPayFromAccounts;	
	
	/**
	 * Flag to determine whether the selected account belongs to the open planning
	 */
	private boolean selectedAccountInPlanning;

	/**
	 * @return the billToPay
	 */
	public Billing getBillToPay() {
		return billToPay;
	}

	/**
	 * @param billToPay the billToPay to set
	 */
	public void setBillToPay(Billing billToPay) {
		this.billToPay = billToPay;
	}

	public OptionSelection<Account, String> getListPayFromAccounts() {
		return listPayFromAccounts;
	}

	public void setListPayFromAccounts(OptionSelection<Account, String> listPayFromAccounts) {
		this.listPayFromAccounts = listPayFromAccounts;
	}

	public boolean isSelectedAccountInPlanning() {
		return selectedAccountInPlanning;
	}

	public void setSelectedAccountInPlanning(boolean selectedAccountInPlanning) {
		this.selectedAccountInPlanning = selectedAccountInPlanning;
	}

	@Override
	public Billing getEditModelObj() {
		return this.editModelObj;
	}	
}
