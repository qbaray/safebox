package com.safebox.controllers.app.billing;

import java.util.List;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.safebox.controllers.common.EditDialogForm;
import com.safeboxJpa.safeboxJpa.model.jpa.BillDetail;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

@Named
@ViewScoped
public class BillDetailsForm extends EditDialogForm<BillDetail, BillController>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Details for this bill
	 */
	private List<BillDetail> listBillDetails;
	
	/**
	 * Details for this bill
	 */
	private List<BillDetail> originalBillDetails;
	
	private Billing theBill;

	/**
	 * @return the listBillDetails
	 */
	public List<BillDetail> getListBillDetails() {
		return listBillDetails;
	}

	/**
	 * @param listBillDetails the listBillDetails to set
	 */
	public void setListBillDetails(List<BillDetail> listBillDetails) {
		this.listBillDetails = listBillDetails;
	}

	/**
	 * @return the originalBillDetails
	 */
	public List<BillDetail> getOriginalBillDetails() {
		return originalBillDetails;
	}

	/**
	 * @param originalBillDetails the originalBillDetails to set
	 */
	public void setOriginalBillDetails(List<BillDetail> originalBillDetails) {
		this.originalBillDetails = originalBillDetails;
	}

	/**
	 * @return the theBill
	 */
	public Billing getTheBill() {
		return theBill;
	}

	/**
	 * @param theBill the theBill to set
	 */
	public void setTheBill(Billing theBill) {
		this.theBill = theBill;
	}

	@Override
	public BillDetail getEditModelObj() {
		return this.editModelObj;
	}			
}
