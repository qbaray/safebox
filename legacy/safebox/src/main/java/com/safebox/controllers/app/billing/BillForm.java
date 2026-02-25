package com.safebox.controllers.app.billing;

import java.util.Date;
import java.util.List;

import org.omnifaces.cdi.ViewScoped;
import javax.inject.Named;

import com.common.standard.OptionSelection;
import com.safebox.conf.ui.BillToDate;
import com.safebox.conf.ui.StatusOption;
import com.safebox.controllers.common.PageForm;
import com.safeboxJpa.safeboxJpa.model.jpa.Billing;

@Named
@ViewScoped
public class BillForm extends PageForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Client Date/Time
	 */
	private Date clientDate;
	
	/**
	 * List of Bills to display
	 */
	private List<Billing> listBills;
	
	/**
	 * List of filtered biils
	 */
	private List<Billing> filteredBills;
	
	/**
	 * Selected Bill in data table
	 */
	private Billing selectedBill;
	
	/**
	 * List of Status Options (Current, Deleted)
	 */
	private OptionSelection<StatusOption, String> statusOptions;
	
	/**
	 * Flag to determine whether Add button will be enabled.
	 * If Deleted is selected, Add button will be disabled
	 */
	private boolean addEnabled;
	
	/**
	 * Cell forecolors
	 */
	final private String[] cellColorTemplate = {"#000000", "#e02c0c"};
	
	/**
	 * Flag to determine whether display all bills or only up to specified date
	 */
	private BillToDate displayBillToDate;
	
	/**
	 * Date up to which display bills
	 */
	private Date toDate;

	/**
	 * @return the listBills
	 */
	public List<Billing> getListBills() {
		return listBills;
	}

	/**
	 * @param listBills the listBills to set
	 */
	public void setListBills(List<Billing> listBills) {
		this.listBills = listBills;
	}

	/**
	 * @return the filteredBills
	 */
	public List<Billing> getFilteredBills() {
		return filteredBills;
	}

	/**
	 * @param filteredBills the filteredBills to set
	 */
	public void setFilteredBills(List<Billing> filteredBills) {
		this.filteredBills = filteredBills;
	}

	/**
	 * @return the selectedBill
	 */
	public Billing getSelectedBill() {
		return selectedBill;
	}

	/**
	 * @param selectedBill the selectedBill to set
	 */
	public void setSelectedBill(Billing selectedBill) {
		this.selectedBill = selectedBill;
	}

	/**
	 * @return the statusOptions
	 */
	public OptionSelection<StatusOption, String> getStatusOptions() {
		return statusOptions;
	}

	/**
	 * @param statusOptions the statusOptions to set
	 */
	public void setStatusOptions(OptionSelection<StatusOption, String> statusOptions) {
		this.statusOptions = statusOptions;
	}

	/**
	 * @return the addEnabled
	 */
	public boolean isAddEnabled() {
		return addEnabled;
	}

	/**
	 * @param addEnabled the addEnabled to set
	 */
	public void setAddEnabled(boolean addEnabled) {
		this.addEnabled = addEnabled;
	}

	/**
	 * @return the cellColorTemplate
	 */
	public String[] getCellColorTemplate() {
		return cellColorTemplate;
	}	

	/**
	 * @return the displayBillToDate
	 */
	public BillToDate getDisplayBillToDate() {
		return displayBillToDate;
	}

	/**
	 * @param displayBillToDate the displayBillToDate to set
	 */
	public void setDisplayBillToDate(BillToDate displayBillToDate) {
		this.displayBillToDate = displayBillToDate;
	}

	/**
	 * @return the toDate
	 */
	public Date getToDate() {
		return toDate;
	}

	/**
	 * @param toDate the toDate to set
	 */
	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public Date getClientDate() {
		return clientDate;
	}

	public void setClientDate(Date clientDate) {
		this.clientDate = clientDate;
	}		
}
